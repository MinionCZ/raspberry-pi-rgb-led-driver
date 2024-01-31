#!/bin/bash

echo "Starting driver"
export PORT=8080
export HOST=0.0.0.0
sudo -E chrt -f 1 java -jar /home/rpi/MamSemestral-all.jar
