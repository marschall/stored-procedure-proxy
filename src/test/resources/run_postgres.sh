#!/bin/bash
# https://pythonspeed.com/articles/faster-db-tests/
docker run --name jdbc-postgres \
 -e 'POSTGRES_PASSWORD=Cent-Quick-Space-Bath-8' \
 -e POSTGRES_USER=$USER \
 -p 5432:5432 \
 -d postgres:19.0
