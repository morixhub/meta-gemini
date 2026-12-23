SUMMARY = "Aesys image for TC"

# Include basic features from the base image
require aesys-qt6-image.bb

# Get rid of unuseful test packages
require testtools-remover.inc

# Aesys TC images, by default, do not enable PXE boot
IMAGE_FEATURES:append = " aesys-disable-pxe "

