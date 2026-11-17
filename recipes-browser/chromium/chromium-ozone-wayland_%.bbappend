FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
SRC_URI:append:imxgpu = " file://0001-fix-dri-driver-dir-for-imxgpu-in-gpu-sandbox.patch"
