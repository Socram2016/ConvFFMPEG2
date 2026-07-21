#!/bin/bash


mvn clean package 

java -jar target/ConvFFMPEG2-1.0-SNAPSHOT-jar-with-dependencies.jar


$SHELL