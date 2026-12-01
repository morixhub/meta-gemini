#!/bin/bash

./build.sh aesys-2414-2g virtual/kernel -C patch && \
./build.sh aesys-2414-2g aesys-tc-image && \
./build.sh aesys-2409 virtual/kernel -C patch && \
./build.sh aesys-2409 aesys-udisplay-image && \
./build.sh aesys-2602 virtual/kernel -C patch && \
./build.sh aesys-2602 aesys-udisplay-image && \
./build.sh aesys-2522 virtual/kernel -C patch && \
./build.sh aesys-2522 aesys-udisplay-image

