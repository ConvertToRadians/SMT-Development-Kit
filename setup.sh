#!/bin/bash

#Runs the initial setup of the paper .jar
cd DevelopmentWorld
java -Xms4G -Xmx4G -jar paper-26.2-135.jar
cp ../setup_files/server.properties .
cp ../setup_files/eula.txt .
