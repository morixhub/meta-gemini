SUMMARY = "Aesys image for production (Qt6+multimedia)"

# Include basic features from the base image
require aesys-image.bb

# Add Qt 5.x compatibility packages
IMAGE_INSTALL += " \
    qt5compat \
"

# Add additional Qt packages
IMAGE_INSTALL += " \
    qtmqtt \
    qtmultimedia \
    qtserialport \
    qtserialbus \
    qtwebsockets \
"

# Add QtWebEngine
IMAGE_QT_WEB = " qtwebengine qtwebview "
IMAGE_QT_WEB:aesys-2328 = ""
IMAGE_INSTALL += " ${IMAGE_QT_WEB} "

# THE REMAINING PART OF THIS RECIPE IS TAKEN DIRECTLY FROM imx-image-full RECIPE FROM NXP
# (sources/meta-imx/meta-imx-sdk/dynamic-layers/qt6-layer/recipes-fsl/images/imx-image-full.bb)

require recipes-fsl/images/imx-image-multimedia.bb

inherit populate_sdk_qt6

CONFLICT_DISTRO_FEATURES = "directfb"

IMAGE_INSTALL += " \
    packagegroup-qt6-imx \
    tzdata \
    ${IMAGE_INSTALL_PKCS11TOOL} \
"

IMAGE_INSTALL += " \
    libdrm-tests \
"

IMAGE_INSTALL_PKCS11TOOL = ""
IMAGE_INSTALL_PKCS11TOOL:mx8-nxp-bsp = "opensc pkcs11-provider"
IMAGE_INSTALL_PKCS11TOOL:mx9-nxp-bsp = "opensc pkcs11-provider"

# Remove splash
IMAGE_FEATURES:remove = "splash"

# Avoid installing v2x, docker and g2d_samples
CORE_IMAGE_EXTRA_INSTALL:remove = "packagegroup-imx-v2x"
CORE_IMAGE_EXTRA_INSTALL:remove = "docker"
CORE_IMAGE_EXTRA_INSTALL:remove = "imx-g2d-samples"

