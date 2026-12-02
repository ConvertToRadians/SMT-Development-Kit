package io.github.converttoradians.sMT_Developer_Kit;

import io.github.converttoradians.worlds.*;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.*;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Painting;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.hanging.HangingBreakByEntityEvent;
import org.bukkit.event.player.*;
import org.bukkit.event.vehicle.VehicleCollisionEvent;
import org.bukkit.event.vehicle.VehicleEntityCollisionEvent;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.RenderType;

import java.io.File;
import java.net.http.HttpClient;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public final class SMT_Developer_Kit extends JavaPlugin implements Listener {

    private static List<SMTworld> worlds;
    private static List<PlayerData> playerDataList;

    //config files for storing data after a player leaves
    private static File towerAllJumpsFile;
    private static File towerClearsFile;
    private static File towerAttemptsFile;
    private static FileConfiguration towerAllJumpsConfig;
    private static FileConfiguration towerClearsConfig;
    private static FileConfiguration towerAttemptsConfig;

    //hotbar items
    private final ItemStack menu = Util.createGuiItem(Material.RECOVERY_COMPASS,
            Component.text("Menu (Right Click)"),
            Component.text("Open the game's menu"));
    private final ItemStack currentlyPlaying = Util.createGuiItem(Material.MUSIC_DISC_LAVA_CHICKEN,
            Component.text("Currently playing song (Right Click)"),
            Component.text("Show what song is currently playing"));
    private final static ItemStack allJumpCheckpoint = Util.createGuiItem(Material.EMERALD,
            Component.text("Place Checkpoint (Right Click) | Return to Checkpoint (Left Click)"),
            Component.text("Place a checkpoint in all-jump mode"),
            Component.text("You can return to your most recent checkpoint at any time"));
    private final static ItemStack removeCheckpoint = Util.createGuiItem(Material.BARRIER,
            Component.text("Remove Checkpoint (Right Click)"),
            Component.text("Remove the most recently placed all-jump checkpoint"));

    private Menu gui;

    private static final HttpClient httpClient = HttpClient.newHttpClient();

    //Runs when the server starts
    @Override
    public void onEnable() {

        //all worlds
        worlds = new ArrayList<>();

        worlds.add(new DevWorld(this));

        gui = new Menu();

        playerDataList = new ArrayList<>();

        //Runs continuously
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {

            @Override
            public void run() {
                continuousFunction();
            }
        }, 0, 1);

        // registers anything that may need listeners
        //EVENTHANDLERS WILL NOT WORK IF NOT REGISTERED
        this.getServer().getPluginManager().registerEvents(this, this);
        this.getServer().getPluginManager().registerEvents(gui, this);

        //Sets up config files
        towerAllJumpsFile = new File(getDataFolder(), "towerAllJumps.yml");
        towerAllJumpsConfig = YamlConfiguration.loadConfiguration(towerAllJumpsFile);
        towerClearsFile = new File(getDataFolder(), "towerClears.yml");
        towerClearsConfig = YamlConfiguration.loadConfiguration(towerClearsFile);
        towerAttemptsFile = new File(getDataFolder(), "towerAttempts.yml");
        towerAttemptsConfig = YamlConfiguration.loadConfiguration(towerAttemptsFile);

        //so like the plugin crashes the first time these files are created so
        //if you need a new file just restart twice
        if (!towerAllJumpsFile.exists()) {
            saveResource("towerAllJumps.yml", false);
        }
        if (!towerClearsFile.exists()) {
            saveResource("towerClears.yml", false);
        }
        if (!towerAttemptsFile.exists()) {
            saveResource("towerAttempts.yml", false);
        }

        //initializes scoreboard
        updateScores();


    }


    /**
     * Runs constantly. USE SPARINGLY.
     */
    private void continuousFunction() {
        for (PlayerData playerData : playerDataList) {

            //Runs for every online player. If for some reason the player isn't online, this catches that
            if (playerData.getPlayer() == null) {
                continue;
            }
            //Displays the player's run timer
            if (playerData.getStopwatch() != null) {
                playerData.getStopwatch().sendCurrentTime();
            }
            //Restarts the player's music if the track finishes
            if (playerData.getMusicPlayer().shouldRestart()) {
                playerData.getPlayer().playSound(playerData.getPlayer().getLocation(), playerData.getMusicPlayer().getResource(), SoundCategory.MUSIC, 1, 1);
                playerData.getMusicPlayer().setNewEndTime();
            }
            if (playerData.getAttempting() != null) {
                //Runs tick functions in the player's Tower
                playerData.getAttempting().otherTickEvents(playerData.getPlayer().getLocation(), playerData);
            } else {
                //Runs tick functions in the player's world
                playerData.getWorld().otherTickEvents(playerData.getPlayer().getLocation(), playerData);
            }
        }
    }

    //useful in other classes for writing to these files
    public static FileConfiguration getTowerClearsConfig() {
        return towerClearsConfig;
    }

    public static FileConfiguration getTowerAllJumpsConfig() {
        return towerAllJumpsConfig;
    }

    public static FileConfiguration getTowerAttemptsConfig() {
        return towerAttemptsConfig;
    }

    //All worlds
    public List<SMTworld> getWorlds() {
        return worlds;
    }

    public static HttpClient getHttpClient() {
        return httpClient;
    }

    //purges and reinitializes the scoreboard for all online players
    public static void updateScores() {

        Objects.requireNonNull(Bukkit.getServer().getScoreboardManager().getMainScoreboard().getObjective("towers")).unregister();
        Bukkit.getServer().getScoreboardManager().getMainScoreboard().registerNewObjective("towers", Criteria.DUMMY, Component.text("Towers"), RenderType.INTEGER);
        Objects.requireNonNull(Bukkit.getServer().getScoreboardManager().getMainScoreboard().getObjective("towers")).setDisplaySlot(DisplaySlot.SIDEBAR);

        for (PlayerData playerData : playerDataList) {

            Player p = playerData.getPlayer();
            List<String> completedTowers = towerClearsConfig.getStringList(p.getUniqueId().toString());
            Objects.requireNonNull(Bukkit.getServer().getScoreboardManager().getMainScoreboard().getObjective("towers")).getScore(p.getName()).setScore(completedTowers.size());

        }
    }

    //runs when the plugin shuts down
    @Override
    public void onDisable() {
        for (PlayerData playerData : playerDataList) {
            if (playerData.getPlayer() != null) {
                leaveTower(playerData.getPlayer());
            }
        }
        save();
    }

    //Saves data to config files
    //Must be called every time data is changed
    public static void save() {
        try {
            towerAllJumpsConfig.save(towerAllJumpsFile);
            towerClearsConfig.save(towerClearsFile);
            towerAttemptsConfig.save(towerAttemptsFile);
        } catch (Exception e) {
            System.out.println("Data not saved. Let people know ASAP.");
        }

    }

    //Runs when a player joins
    @EventHandler
    public void onJoin(PlayerJoinEvent e) {

        //wipes existing inventory
        e.getPlayer().getInventory().clear();

        //gives the player a compass for the menu and a record for currently playing
        e.getPlayer().give(menu);
        e.getPlayer().give(currentlyPlaying);

        //removes existing player data if it's there
        for (int i = playerDataList.size() - 1; i >= 0; i--) {
            if (e.getPlayer().equals(playerDataList.get(i).getPlayer())) {
                playerDataList.remove(i);
            }
        }
        //initializes a new PlayerData for the joined player
        playerDataList.add(new PlayerData(e.getPlayer().getUniqueId(), worlds.getFirst(), this));

        //Moves the player to World Select
        e.getPlayer().teleport(worlds.getFirst().getSpawn());

        updateScores();

    }

    /**
     * Checks if a player has moved into a tower's portal
     *
     * @param playerData  playerData of the moved player
     * @param newLocation location the player moved to
     */
    private void checkPortals(PlayerData playerData, Location newLocation) {
        for (Tower tower : playerData.getWorld().getTowers()) {
            if (Util.withinPrism(newLocation, tower.getPortalCorner1(), tower.getPortalCorner2())) {
                //Player is in portal, move them into the tower
                playerData.getPlayer().teleport(tower.getStartPosition());
                //if the tower in question is W1TR, moves the player to SoBE instead
                if (tower.getAcronym().equals("W1TR")) {
                    tower.setUp(playerData); //should increment attempts
                    tower.tearDown(playerData);
                    playerData.setAttempting(TowerRushManager.findTower("SoBE", playerData.getWorld().getTowers()));
                    playerData.getPlayer().teleport(playerData.getAttempting().getStartPosition());
                    playerData.setAttemptingTowerRush(true);
                } else {
                    playerData.setAttempting(tower);
                }
                //Initializes stopwatch, sets up the tower
                playerData.setStopwatch(new Stopwatch(playerData));
                playerData.getAttempting().handleMusicMoves(newLocation, playerData);
                playerData.getAttempting().setUp(playerData);
                break;
            }
        }
    }

    /**
     * Checks if a player has moved into a Tower's winpad
     *
     * @param tower       Tower being checked
     * @param newLocation Location that could be in the winpad
     * @param playerData  Player that moved
     */
    private void checkWinpad(Tower tower, Location newLocation, PlayerData playerData) {
        Location winpadCorner1 = new Location(tower.getWinpadPosition().getWorld(), tower.getWinpadPosition().getX() - 1, tower.getWinpadPosition().getY() - .3, tower.getWinpadPosition().getZ() - 1);
        Location winpadCorner2 = new Location(tower.getWinpadPosition().getWorld(), tower.getWinpadPosition().getX() + 1, tower.getWinpadPosition().getY() + 2.3, tower.getWinpadPosition().getZ() + 1);

        //Checks if in the winpad
        if (Util.withinPrism(newLocation, winpadCorner1, winpadCorner2)) {

            //Checks for tower rush
            if (playerData.isAttemptingTowerRush()) {
                //tearDown works for the tower the player is in, not the tower rush itself
                playerData.getAttempting().tearDown(playerData);
                if (!playerData.getAttempting().getAcronym().equals("W1TR")) {
                    //Still more tower rush
                    playerData.setAttempting(TowerRushManager.nextTower(playerData.getWorld().getTowers(), playerData));
                    playerData.getPlayer().teleport(playerData.getAttempting().getStartPosition());
                    playerData.getAttempting().setUp(playerData);
                } else {
                    //Tower rush done
                    playerData.getPlayer().teleport(playerData.getWorld().getTowerRushWinroom());
                    playerData.addVictory(this);
                    playerData.getStopwatch().declareWin();
                    playerData.setAttempting(null);
                }
            } else {
                //Not in tower rush, add victory as normal
                if(!playerData.getWorld().getName().equals("Dev World")) {
                    System.out.println(playerData.getWorld().getName());
                    playerData.addVictory(this);
                    playerData.getStopwatch().declareWin();
                }
                leaveTower(playerData.getPlayer());
            }

        }
    }

    //When a player moves into a world, move them to the world spawn
    @EventHandler
    public void onWorldEnter(PlayerChangedWorldEvent e) {
        for (PlayerData playerData : playerDataList) {
            if (e.getPlayer().equals(playerData.getPlayer())) {
                playerData.getPlayer().clearActivePotionEffects();
                for (SMTworld world : worlds) {
                    if (e.getPlayer().getWorld().equals(world.getServerWorld())) {
                        playerData.setWorld(world);
                        e.getPlayer().teleport(world.getSpawn());
                    }
                }
            }
        }
    }

    //When a player dies, restart their run if the setting is enabled.
    //Otherwise, kick them from the tower
    private void handleDeath(Player p) {
        PlayerData playerData = getPlayerDataFromPlayer(p);
        if (playerData.shouldRespawnOnDeath() && playerData.getAttempting() != null) {
            resetRun(p);
        } else {
            leaveTower(p);
        }
    }

    //Actual death event
    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        handleDeath(e.getPlayer());
    }

    //Respawn event
    @EventHandler
    public void onRespawn(PlayerRespawnEvent e) {

        //Nothing can happen on the tick the player respawns, need to wait one tick
        Bukkit.getScheduler().scheduleSyncDelayedTask(this, new Runnable() {

            @Override
            public void run() {
                handleDeath(e.getPlayer());
            }
        }, 1);

    }

    /**
     * Handles what happens when a player moves
     *
     * @param event the movement event
     */
    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        Location newLocation = event.getTo();
        PlayerData movedPlayer = null;
        for (PlayerData playerData : playerDataList) {
            if (event.getPlayer().equals(playerData.getPlayer())) {
                movedPlayer = playerData;
            }
        }

        //Player data is created upon a player joining
        //Players must join the game before they move
        //This just gets rid of warnings
        assert movedPlayer != null;

        Tower tower = movedPlayer.getAttempting();

        if (tower == null) {
            //Checks if the player has moved into a Tower's portal
            checkPortals(movedPlayer, newLocation);

            //Checks world-specific non-tower move events
            movedPlayer.getWorld().handleMusicMoves(newLocation, movedPlayer);
            movedPlayer.getWorld().otherMoveEvents(newLocation, movedPlayer);
        } else {
            //Checks if the player has moved into their Tower's winpad
            checkWinpad(tower, newLocation, movedPlayer);
            //Checks tower-specific move events
            tower.otherMoveEvents(newLocation, movedPlayer);
            tower.handleMusicMoves(newLocation, movedPlayer);
        }
    }

    //Wipes the current tower attempt for the player
    private static void clearCurrentRun(Player player) {
        for (PlayerData playerData : playerDataList) {
            if (player.equals(playerData.getPlayer())) {
                if (playerData.getAttempting() != null) {
                    //Tears down, wipes lingering terracotta-based settings
                    playerData.getAttempting().tearDown(playerData);
                    TerracottaHandler.clear(player);
                }
                //wipes general tower data
                playerData.setStopwatch(null);
                playerData.setAttempting(null);
                playerData.setAttemptingTowerRush(false);
                playerData.clearCheckpoints();
                disableAllJump(player);
            }

        }
    }

    //Event for when a player leaves
    @EventHandler
    public void onLeave(PlayerQuitEvent event) {
        //Destroys any existing stopwatches
        leaveTower(event.getPlayer());
        event.getPlayer().getInventory().clear();
        //wipes player data
        for (int i = 0; i < playerDataList.size(); i++) {
            if (event.getPlayer().equals(playerDataList.get(i).getPlayer())) {
                playerDataList.remove(i);
                break;
            }
        }
        updateScores();
    }

    //gets player data for a player
    public static PlayerData getPlayerDataFromPlayer(Player player) {
        for (PlayerData playerData : playerDataList) {
            if (player.equals(playerData.getPlayer())) {
                return playerData;
            }
        }
        //SHOULDN'T HAPPEN, just need to satisfy all branches
        return playerDataList.getFirst();
    }

    //Makes a player leave their tower and return to the world spawn
    public static void leaveTower(Player player) {
        clearCurrentRun(player);
        for (PlayerData playerData : playerDataList) {
            if (player.equals(playerData.getPlayer())) {
                player.teleport(playerData.getWorld().getSpawn());
                playerData.getPlayer().closeInventory();
                player.getInventory().remove(Material.SPYGLASS);
            }
        }
    }

    //Resets the current run, sending the player back to spawn
    //Doubles as leaving all jump mode
    public static void resetRun(Player player) {
        for (PlayerData playerData : playerDataList) {
            if (player.equals(playerData.getPlayer())) {
                if (playerData.getAttempting() == null) return;

                playerData.getAttempting().tearDown(playerData);
                playerData.getPlayer().teleport(playerData.getAttempting().getStartPosition());
                playerData.getStopwatch().reset();
                playerData.clearCheckpoints();
                disableAllJump(player);
                playerData.getAttempting().setUp(playerData);

                playerData.getPlayer().closeInventory();
            }
        }
    }

    //Gives the player a checkpoint and checkpoint remover for all jump mode
    public static void enableAllJump(Player player) {
        for (PlayerData playerData : playerDataList) {
            if (player.equals(playerData.getPlayer()) && playerData.getAttempting() != null) {
                playerData.setAllJumping(true);
                playerData.getAttempting().allJumpSetUp(playerData);
                player.give(allJumpCheckpoint);
                player.give(removeCheckpoint);
                playerData.getPlayer().closeInventory();
            }
        }
    }

    //Brings the player back to world select
    public static void returnToWorldSelect(Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        leaveTower(player);
        playerData.setWorld(worlds.getFirst());
        playerData.getPlayer().teleport(playerData.getWorld().getSpawn());

    }

    //Toggles whether timers should be displayed for a player
    public static void toggleTimers(Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        playerData.toggleTimers();
        String status = "§l " + (playerData.shouldDisplayTimers() ? "ON" : "OFF");
        player.sendMessage(Component.text("Display Timers is now set to").append(Component.text(status)));
    }

    //Toggles whether a player should receive a message for what song is playing
    public static void toggleNowPlaying(Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        playerData.toggleNowPlaying();
        String status = "§l " + (playerData.shouldGiveNowPlaying() ? "ON" : "OFF");
        player.sendMessage(Component.text("Show \"Now Playing\" message is now set to").append(Component.text(status)));
    }

    //Toggles whether a player should respawn in their tower upon death
    public static void toggleRespawnOnDeath(Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        playerData.toggleRespawnOnDeath();
        String status = "§l " + (playerData.shouldRespawnOnDeath() ? "ON" : "OFF");
        player.sendMessage(Component.text("Respawn On Death is now set to").append(Component.text(status)));
    }

    //Removes checkpoints, flips internal all-jump flag
    public static void disableAllJump(Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        if (!playerData.isAllJumping()) return;
        playerData.setAllJumping(false);
        Inventory inventory = playerData.getPlayer().getInventory();
        inventory.remove(allJumpCheckpoint.getType());
        inventory.remove(removeCheckpoint.getType());
    }

    //Lets the player know what song is playing
    private void showCurrentlyPlaying(Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        player.sendMessage(Component.text(playerData.getMusicPlayer().getCurrentlyPlaying()).color(NamedTextColor.LIGHT_PURPLE));
    }

    //Places all jump checkpoint
    private void placeCheckpoint(Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        playerData.setCheckpoint();
    }

    //Removes most recent all jump checkpoint
    private void removeRecentCheckpoint(Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        playerData.removeCheckpoint();
    }

    //Teleports player to most recent checkpoint
    private void returnToCheckpoint(Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        playerData.returnToCheckpoint();
    }

    //Runs pressure plate events in the player's world/tower
    private void pressurePlatePress(PlayerInteractEvent event, Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        if (playerData.getAttempting() != null) {
            playerData.getAttempting().handlePressurePlatePresses(event, playerData);
        } else {
            playerData.getWorld().handlePressurePlatePresses(event, playerData);
        }
    }

    //Runs button press events in the player's world/tower
    private void buttonPress(PlayerInteractEvent event, Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        if (playerData.getAttempting() != null) {
            playerData.getAttempting().handleButtonPresses(event, playerData);
        } else {
            playerData.getWorld().handleButtonPresses(event, playerData);
        }
    }

    //Runs button press events in the player's world/tower
    private void leverPress(PlayerInteractEvent event, Player player) {
        PlayerData playerData = getPlayerDataFromPlayer(player);
        if (playerData.getAttempting() != null) {
            playerData.getAttempting().handleLeverToggles(event, playerData);
        } else {
            playerData.getWorld().handleLeverToggles(event, playerData);
        }
    }

    //Doesn't let players damage entities
    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player && ((Player) event.getDamager()).getGameMode() == GameMode.ADVENTURE && event.getEntity().getType() != EntityType.BREEZE_WIND_CHARGE) {
            event.setCancelled(true);
        }
    }

    //Doesn't let players interact with item frames or paintings
    @EventHandler
    public void onPlayerEntityInteract(PlayerInteractEntityEvent event) {
        if (event.getRightClicked() instanceof ItemFrame || event.getRightClicked() instanceof Painting) {
            if (event.getPlayer().getGameMode() == GameMode.ADVENTURE) {
                event.setCancelled(true);
            }
        }
    }

    //Doesn't let players destroy hanging things (paintings)
    @EventHandler
    public void onPlayerHangingBreak(HangingBreakByEntityEvent event) {
        if (event.getRemover() instanceof Player && ((Player) event.getRemover()).getGameMode() == GameMode.ADVENTURE) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onVehicleCollision(VehicleEntityCollisionEvent event) {
        HashSet<Area> checkedAreas = new HashSet<>();

        for (Player player : Bukkit.getOnlinePlayers()) {
            PlayerData playerData = getPlayerDataFromPlayer(player);
            if (playerData.getAttempting() == null && !checkedAreas.contains(playerData.getWorld())) {
                checkedAreas.add(playerData.getWorld());
                playerData.getWorld().handleVehicleCollisions(event);
            }
            if (playerData.getAttempting() != null && !checkedAreas.contains(playerData.getAttempting())) {
                checkedAreas.add(playerData.getAttempting());
                playerData.getAttempting().handleVehicleCollisions(event);
            }
        }
    }

    @EventHandler
    public void onVehicleMove(VehicleMoveEvent event) {
        HashSet<Area> checkedAreas = new HashSet<>();

        for(Player player : Bukkit.getOnlinePlayers()) {
            PlayerData playerData = getPlayerDataFromPlayer(player);
            if(playerData.getAttempting() == null && !checkedAreas.contains(playerData.getWorld())) {
                checkedAreas.add(playerData.getWorld());
                playerData.getWorld().handleVehicleMoves(event);
            }
            if(playerData.getAttempting() != null && !checkedAreas.contains(playerData.getAttempting())) {
                checkedAreas.add(playerData.getAttempting());
                playerData.getAttempting().handleVehicleMoves(event);
            }
        }
    }


    /**
     * Event for when the player uses an item
     *
     * @param event interaction event
     */
    @EventHandler
    public void onInteract(PlayerInteractEvent event) {

        Player player = event.getPlayer();
        PlayerData playerData = getPlayerDataFromPlayer(player);
        Action action = event.getAction();


        //Handles pressure plates
        if (action.equals(Action.PHYSICAL)) {
            pressurePlatePress(event, player);
            return;
        }

        //Handles button presses first
        if (event.getClickedBlock() != null && event.getClickedBlock().getType().name().endsWith("_BUTTON")) {

            playerData.setInteractTimeStamp();

            //Handles weird case where button clicks are actually both hands
            if (action.equals(Action.RIGHT_CLICK_BLOCK)) {
                buttonPress(event, player);
            }
            return;
        }

        //Handles lever presses next
        if (event.getClickedBlock() != null && event.getClickedBlock().getType().name().equals("LEVER")) {

            playerData.setInteractTimeStamp();

            //Handles weird case where lever clicks are actually both hands
            if (action.equals(Action.RIGHT_CLICK_BLOCK)) {
                leverPress(event, player);
            }
            return;
        }

        //Handles shelves
        if (event.getClickedBlock() != null && event.getClickedBlock().getType().name().endsWith("_SHELF")) {

            //leave my shelves alone
            if (player.getGameMode().equals(GameMode.ADVENTURE)) {
                event.setCancelled(true);
            }
        }

        //Hotbar tools
        if ((action.equals(Action.RIGHT_CLICK_AIR) || action.equals(Action.RIGHT_CLICK_BLOCK)) && event.getHand() == EquipmentSlot.HAND) {

            //Opens the menu when the compass is right clicked
            if (player.getInventory().getItemInMainHand().isSimilar(menu)) {
                gui.openInventory(player);
                event.setCancelled(true);
            }
            //Shows currently playing song when the disc is right clicked
            if (player.getInventory().getItemInMainHand().isSimilar(currentlyPlaying)) {
                showCurrentlyPlaying(player);
                event.setCancelled(true);
            }
            //Attempts to place a checkpoint when the emerald is right clicked
            if (player.getInventory().getItemInMainHand().isSimilar(allJumpCheckpoint)) {
                placeCheckpoint(player);
                event.setCancelled(true);
            }
            //Attempts to remove a checkpoint when the barrier is right clicked
            if (player.getInventory().getItemInMainHand().isSimilar(removeCheckpoint)) {
                removeRecentCheckpoint(player);
                event.setCancelled(true);
            }
        }

        //Hotbar tools but left click
        if (action.equals(Action.LEFT_CLICK_AIR) || action.equals(Action.LEFT_CLICK_BLOCK)) {
            //i cannot even begin to explain why this is necessary
            if (System.currentTimeMillis() - playerData.getInteractTimeStamp() < 10) {
                event.setCancelled(true);
                return;
            }

            //Attempts to return to a checkpoint when the emerald is left clicked
            if (player.getInventory().getItemInMainHand().isSimilar(allJumpCheckpoint)) {
                returnToCheckpoint(player);
                event.setCancelled(true);
            }
        }
    }

    /**
     * Doesn't let things be dropped
     *
     * @param event Drop event
     */
    @EventHandler
    public void onDropItem(PlayerDropItemEvent event) {
        event.setCancelled(true);
    }
}



