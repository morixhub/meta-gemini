#!/bin/bash

CMDLINE="$@" ;

if [ ! -z "$CMDLINE" ]; then
	CMDLINE=" $CMDLINE ";
fi

rebuild_item () {
	./build.sh "aesys-$1" u-boot-imx -C patch && \
	./build.sh "aesys-$1" virtual/kernel -C patch && \
	./build.sh "aesys-$1" "$2"
}

rebuild () {
	if [ -z "$CMDLINE" ] || [[ "$CMDLINE" =~ " all " ]] || [[ "$CMDLINE" =~ " $1 " ]]; then
		if [[ ! "$CMDLINE" =~ " -$1" ]]; then
	        	rebuild_item "$1" "$2" ;
		        if [ $? -ne 0 ]; then
		                exit 1;
		        fi
		fi
	fi
}

rebuild 2414-2g aesys-tc-image
rebuild 2409 aesys-udisplay-image
rebuild 2602 aesys-udisplay-image
rebuild 2522 aesys-udisplay-image

