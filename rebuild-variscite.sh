#!/bin/bash

CMDLINE="$@" ;

if [ ! -z "$CMDLINE" ]; then
	CMDLINE=" $CMDLINE ";
fi

rebuild_item () {
	if [[ ! "$CMDLINE" =~ " -uboot" ]]; then
		./build.sh "aesys-$1" u-boot-variscite -C patch

		if [ $? -ne 0 ]; then
			exit 1 ;
		fi
	fi

	if [[ ! "$CMDLINE" =~ " -kernel" ]]; then
		./build.sh "aesys-$1" virtual/kernel -C patch

		if [ $? -ne 0 ]; then
			exit 2 ;
		fi
	fi
	if [[ ! "$CMDLINE" =~ " -target" ]]; then
		./build.sh "aesys-$1" "$2"

		if [ $? -ne 0 ]; then
			exit 3 ;
		fi
	fi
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

rebuild 2328 aesys-simple-image

