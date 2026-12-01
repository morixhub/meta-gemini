#!/bin/bash

# Check input
if [ -z "$1" ] || [ -z "$2" ]; then
	echo "Usage: ./build.sh <platform> <recipe> [<options>]" ;
	echo ;
	exit ;
fi

# Log
echo "Building recipe $2 for platform $1..."

# Execute command
if [ ! -z "$NOCVE" ]; then
	echo -e "BBMULTICONFIG = \"$1\"\nIMAGE_CLASSES:remove = \"sbom-cve-check\"" > /tmp/conf_override.conf && bitbake -R /tmp/conf_override.conf "${@:3}" mc:$1:$2
else
	echo "BBMULTICONFIG = \"$1\"" > /tmp/conf_override.conf && bitbake -R /tmp/conf_override.conf "${@:3}" mc:$1:$2
fi
