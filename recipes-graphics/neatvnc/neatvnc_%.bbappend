PACKAGECONFIG:append = " tls"

# Remove the patch enabling aml v1 (since we want to stick to 0.x)
SRC_URI:remove = "file://0001-meson-Use-new-pkgconfig-for-aml1.patch"
SRC_URI:remove = "file://0001-Use-aml-v1.patch"
