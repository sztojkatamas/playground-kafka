#!/bin/sh
set -e

JAVA_OPTS="-Xms256m -Xmx1G -XX:+UseG1GC"

exec java $JAVA_OPTS -jar Kafka-PP.jar
