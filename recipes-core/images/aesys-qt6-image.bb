SUMMARY = "Aesys image for production (Qt6+multimedia)"

# Start from base image...
require aesys-image.bb

# ...make it an Qt 6.x image
require qt6-image.inc

# Get rid of unuseful test packages
require testtools-remover.inc

# Aesys Qt 6.x images, by default, do not enable PXE boot
IMAGE_FEATURES:append = " aesys-disable-pxe "