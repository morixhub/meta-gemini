SUMMARY = "Aesys image (simple)"

# Include basic features from the hwtest image
require aesys-image.bb

# Add development IP address
DEVELOPMENT_IP_FEATURE = "aesys-development-ip"
DEVELOPMENT_IP_FEATURE:aesys-2328 = ""
IMAGE_FEATURES:append = " ${DEVELOPMENT_IP_FEATURE} "

# Simple images, by default, do not enable root overlay
IMAGE_FEATURES:append = " aesys-disable-overlayroot "

# Simple images, by default, do not enable PXE boot
IMAGE_FEATURES:append = " aesys-disable-pxe "