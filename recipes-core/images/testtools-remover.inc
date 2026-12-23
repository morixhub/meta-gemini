# This include file makes any recipe to drop unuseful test packages

# Get rid of unuseful test packages
IMAGE_FEATURES:remove = "tools-testapps"
CORE_IMAGE_EXTRA_INSTALL:remove = "packagegroup-fsl-tools-testapps"
CORE_IMAGE_EXTRA_INSTALL:remove = "packagegroup-fsl-tools-benchmark"

