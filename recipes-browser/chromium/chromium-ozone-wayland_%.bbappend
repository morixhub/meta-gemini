FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
SRC_URI:append:imxgpu = " file://0001-fix-dri-driver-dir-for-imxgpu-in-gpu-sandbox.patch"

# Re-introduce GPU rasterization
CHROMIUM_EXTRA_ARGS:remove = "--disable-gpu-rasterization"
CHROMIUM_EXTRA_ARGS:append = " --enable-gpu-rasterization"
