# Remove support for PCIe-based devices
EXTRA_OEMAKE += " \
    CONFIG_PCIE8897=n \
    CONFIG_PCIE9097=n \
    CONFIG_PCIE9098=n \
    CONFIG_PCIEIW624=n \
    CONFIG_PCIEAW693=n \
"
