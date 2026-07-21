#!/bin/bash



mvn clean package

java -jar -agentlib:jdwp=transport=dt_socket,server=y,suspend=y,address=*:5005 target/ConvFFMPEG2-1.0-SNAPSHOT-jar-with-dependencies.jar

$SHELL