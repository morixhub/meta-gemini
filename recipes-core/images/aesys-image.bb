SUMMARY = "Aesys base image for production purposes"

inherit core-image
inherit extrausers
inherit populate_sdk_base

# Extend recognized IMAGE_FEATURES valid items
IMAGE_FEATURES[validitems] += " aesys-development-ip "
IMAGE_FEATURES[validitems] += " aesys-disable-overlayroot "
IMAGE_FEATURES[validitems] += " aesys-disable-pxe "
IMAGE_FEATURES[validitems] += " aesys-disable-static-pxe "
IMAGE_FEATURES[validitems] += " aesys-disable-mixed-pxe "

# Remove nfs-client (because it implies rpcbind, which we want to get rid of, for OS hardening purposes)
IMAGE_FEATURES:remove = "nfs-client"

# Set root's password and related access control
# (encrypted password obtained with command "openssl passwd -1 ae1221")
IMAGE_FEATURES:remove = "debug-tweaks"
IMAGE_FEATURES:append = " allow-root-login "
EXTRA_USERS_PARAMS += "usermod -p '\$1\$FMup4eG7\$5kGXZnwbAA/kNnkqhHLaA1' root;" 

# Static and mixed PXE disabled by default on Aesys base images
IMAGE_FEATURES:append = " aesys-disable-static-pxe "
IMAGE_FEATURES:append = " aesys-disable-mixed-pxe "

# Remove development tools from final image
IMAGE_FEATURES:remove = "tools-sdk"

# Normalize image name
IMAGE_NAME = "${IMAGE_LINK_NAME}-image"

# Set the desired image formats
IMAGE_FSTYPES = "wic.bmap wic.zst squashfs"

# Add features
IMAGE_FEATURES:append = " ssh-server-openssh "

# Add psplash (removed now)
#IMAGE_FEATURES:append = " splash "

# Remove tools intended for modem management (not requested)
IMAGE_INSTALL:remove = "modemmanager"
IMAGE_INSTALL:remove = "ofono"

# Add support for NXP Wi-Fi (IW416)
IMAGE_INSTALL:append:aesys-2414 = " kernel-module-nxp-wlan firmware-nxp-wifi-nxp8987-sdio moal-auto-startup "
IMAGE_INSTALL:append:aesys-2414-2g = " kernel-module-nxp-wlan firmware-nxp-wifi-nxp8987-sdio moal-auto-startup "
IMAGE_INSTALL:append:aesys-2522 = " kernel-module-nxp-wlan firmware-nxp-wifi-nxp8987-sdio moal-auto-startup "
IMAGE_INSTALL:append:aesys-2602 = " kernel-module-nxp-wlan firmware-nxp-wifi-nxp8987-sdio moal-auto-startup "

# Add base packages (some packages cannot be included in aesys-packagegroup-base due to different architecture specialization)
IMAGE_INSTALL:append = " aesys-packagegroup-base "
IMAGE_INSTALL:append = " glibc-utils "
IMAGE_INSTALL:append = " libxml2-utils xmlstarlet "
IMAGE_INSTALL:append = " zic-target "

# Add SQLite-related packages
IMAGE_INSTALL:append = " sqlite3 "

# Add Avahi-related packages
IMAGE_INSTALL:append = " avahi-daemon libavahi-core libavahi-common libavahi-client avahi-utils "

# Add PAM and related modules
IMAGE_INSTALL:append = " libpam nss-pam-ldapd pam-radius "

# Add unionfs-fuse packages
IMAGE_INSTALL:append = " unionfs-fuse "

# Add coreutils
IMAGE_INSTALL:append = " coreutils "

# Add pulseaudio
IMAGE_INSTALL:append = " pulseaudio pulseaudio-server pulseaudio-misc pulseaudio-module-dbus-protocol "

# Add AuFS utils, if requested by distribution
IMAGE_INSTALL:append = " ${@bb.utils.contains('DISTRO_FEATURES', 'aufs', ' aufs-utils ', '', d)}"

# Add aesys packages
IMAGE_INSTALL:append = " aesys-os-ver aesys-hw-wdog aesys-automount aesys-persistent-nic-names aesys-firstinit aesys-startup-shutdown aesys-ca-certificates aesys-dynamic-hostname "
IMAGE_INSTALL:append:aesys-2414 = " aesys-greenpak-programmer "
IMAGE_INSTALL:append:aesys-2414-2g = " aesys-greenpak-programmer "

# Add image customization
IMAGE_PREPROCESS_COMMAND += " aesys_image_customization; "

# Remove tcf-agent (not requested)
IMAGE_INSTALL:remove:aesys-2328 = "tcf-agent"

# Add rootfs customization
ROOTFS_POSTPROCESS_COMMAND += " aesys_rootfs_customization; "

# Fix audio cards order (on selected boards)
ROOTFS_POSTPROCESS_COMMAND:append:aesys-2328 = " aesys_soundcards_imx6_order_fix; "
ROOTFS_POSTPROCESS_COMMAND:append:aesys-2522 = " aesys_soundcards_imx8_order_fix; "
ROOTFS_POSTPROCESS_COMMAND:append:aesys-2602 = " aesys_soundcards_imx8_order_fix; "

# If requested, then inject the default IP address intended for development into the image
ROOTFS_POSTPROCESS_COMMAND += '${@bb.utils.contains_any("IMAGE_FEATURES", 'aesys-development-ip', " aesys_development_ip; ", "", d)}'

# If requested, then inject the file for forcing disabled overlay
ROOTFS_POSTPROCESS_COMMAND += '${@bb.utils.contains_any("IMAGE_FEATURES", 'aesys-disable-overlayroot', " aesys_disable_overlayroot; ", "", d)}'

# If requested, then inject the file for forcing disabled PXE
ROOTFS_POSTPROCESS_COMMAND += '${@bb.utils.contains_any("IMAGE_FEATURES", 'aesys-disable-pxe', " aesys_disable_pxe; ", "", d)}'
ROOTFS_POSTPROCESS_COMMAND += '${@bb.utils.contains_any("IMAGE_FEATURES", 'aesys-disable-static-pxe', " aesys_disable_static_pxe; ", "", d)}'
ROOTFS_POSTPROCESS_COMMAND += '${@bb.utils.contains_any("IMAGE_FEATURES", 'aesys-disable-mixed-pxe', " aesys_disable_mixed_pxe; ", "", d)}'

# Remote inherited banners, if any
ROOTFS_POSTPROCESS_COMMAND += " aesys_clear_banners; "

# Disable unwanted services from board 2328
ROOTFS_POSTPROCESS_COMMAND:append:aesys-2328 = " disable_unwanted_services_2328; "

# Image customization
aesys_image_customization () {

    # Create mount dirs
    mkdir -p ${IMAGE_ROOTFS}/boot ;
    mkdir -p ${IMAGE_ROOTFS}/data ;

    # Create auxiliary dirs
    mkdir -p ${IMAGE_ROOTFS}/data/.sys ;

    # Create writable configuration dir
    mkdir -p ${IMAGE_ROOTFS}/data/etcrw ;

    # Introduce link requested for ReadSpeaker TTS to work
    # (it may be dangling if TTS is not actually available at runtime)
    if [ ! -h ${IMAGE_ROOTFS}/etc/vtpath.ini ]; then
        ln -s -r ${IMAGE_ROOTFS}/tts/cfg/vtpath.ini ${IMAGE_ROOTFS}/etc/vtpath.ini ;
    fi

    # Disable securefs check by default
    touch ${IMAGE_ROOTFS}/data/.sys/securefs.skip ;

    # Set image name
    mkdir -p ${IMAGE_ROOTFS}/etc ;
    echo ${IMAGE_BASENAME} > ${IMAGE_ROOTFS}/etc/image-ver ;
    chmod 0444 ${IMAGE_ROOTFS}/etc/image-ver ;

    #######################################################
    # OS HARDENING BEGIN
    #######################################################
    if [ -f ${IMAGE_ROOTFS}/etc/shadow ]; then
        chown root:root ${IMAGE_ROOTFS}/etc/shadow ;
        chmod 640 ${IMAGE_ROOTFS}/etc/shadow ;
    fi

    if [ -f ${IMAGE_ROOTFS}/etc/gshadow ]; then
        chown root:root ${IMAGE_ROOTFS}/etc/gshadow ;
        chmod 640 ${IMAGE_ROOTFS}/etc/gshadow ;
    fi

    if [ -f ${IMAGE_ROOTFS}/etc/passwd- ]; then
        chown root:root ${IMAGE_ROOTFS}/etc/passwd- ;
        chmod 600 ${IMAGE_ROOTFS}/etc/passwd- ;
    fi

    if [ -f ${IMAGE_ROOTFS}/etc/shadow- ]; then
        chown root:root ${IMAGE_ROOTFS}/etc/shadow- ;
        chmod 640 ${IMAGE_ROOTFS}/etc/shadow- ;
    fi

    if [ -d ${IMAGE_ROOTFS}/home/weston ]; then
        chmod 750 ${IMAGE_ROOTFS}/home/weston ;
    fi

    if [ -d ${IMAGE_ROOTFS}/etc/cron.hourly ]; then
        chown root:root ${IMAGE_ROOTFS}/etc/cron.hourly ;
        chmod 700 ${IMAGE_ROOTFS}/etc/cron.hourly ;
    fi

    if [ -d ${IMAGE_ROOTFS}/etc/cron.daily ]; then
        chown root:root ${IMAGE_ROOTFS}/etc/cron.daily ;
        chmod 700 ${IMAGE_ROOTFS}/etc/cron.daily ;
    fi

    if [ -d ${IMAGE_ROOTFS}/etc/cron.weekly ]; then
        chown root:root ${IMAGE_ROOTFS}/etc/cron.weekly ;
        chmod 700 ${IMAGE_ROOTFS}/etc/cron.weekly ;
    fi

    if [ -d ${IMAGE_ROOTFS}/etc/cron.monthly ]; then
        chown root:root ${IMAGE_ROOTFS}/etc/cron.monthly ;
        chmod 700 ${IMAGE_ROOTFS}/etc/cron.monthly ;
    fi

    if [ -d ${IMAGE_ROOTFS}/etc/cron.d ]; then
        chown root:root ${IMAGE_ROOTFS}/etc/cron.d ;
        chmod 700 ${IMAGE_ROOTFS}/etc/cron.d ;
    fi

    if [ -f ${IMAGE_ROOTFS}/etc/cron.deny ]; then
        rm ${IMAGE_ROOTFS}/etc/cron.deny ;
    fi

    if [ -f ${IMAGE_ROOTFS}/etc/at.deny ]; then
        rm ${IMAGE_ROOTFS}/etc/at.deny ;
    fi
    #######################################################
    # OS HARDENING END
    #######################################################
}

# Root FS customization
aesys_rootfs_customization () {

    # Enable bash customization for root user
    cp ${IMAGE_ROOTFS}/etc/skel/.bashrc ${IMAGE_ROOTFS}/root/ ;
    cp ${IMAGE_ROOTFS}/etc/skel/.profile ${IMAGE_ROOTFS}/root/ ;
}

# Sound cards order fix
aesys_soundcards_imx6_order_fix () {

    # Override ctl.default in asound.conf
    printf '\n\nctl.!default{ \ntype hw \ncard "tas2563" \n}\n\n' >> ${IMAGE_ROOTFS}/etc/asound.conf ;

    # Override pcm.default in asound.conf
    printf '\n\npcm.dmix_tas2563 { \ntype dmix \nipc_key 5678293 \nslave { \npcm { \ntype hw \ncard "tas2563" \n}\nrate 48000 \n}\n}\n\n' >> ${IMAGE_ROOTFS}/etc/asound.conf ;
    printf '\n\npcm.!default{ \ntype plug \nslave.pcm "dmix_tas2563" \n}\n\n' >> ${IMAGE_ROOTFS}/etc/asound.conf ;
}

aesys_soundcards_imx8_order_fix () {

    # Override ctl.default in asound.conf
    printf '\n\nctl.!default{ \ntype hw \ncard "SGTL5000Card" \n}\n\n' >> ${IMAGE_ROOTFS}/etc/asound.conf ;

    # Override pcm.default in asound.conf
    printf '\n\npcm.dmix_sgtl5000 { \ntype dmix \nipc_key 5678293 \nslave { \npcm { \ntype hw \ncard "SGTL5000Card" \n}\nrate 48000 \n}\n}\n\n' >> ${IMAGE_ROOTFS}/etc/asound.conf ;
    printf '\n\npcm.!default{ \ntype plug \nslave.pcm "dmix_sgtl5000" \n}\n\n' >> ${IMAGE_ROOTFS}/etc/asound.conf ;
}

# Managing of development IP address
aesys_development_ip () {
    
    sed -i 's|^iface wired0 inet dhcp.*|iface wired0 inet static\n\taddress 192.168.79.18\n\tnetmask 255.255.255.0\n|' ${IMAGE_ROOTFS}${sysconfdir}/network/interfaces ;
}

# Root overlay disabling
aesys_disable_overlayroot () {

    mkdir -p ${IMAGE_ROOTFS}/data/.sys ;
    touch ${IMAGE_ROOTFS}/data/.sys/overlayroot.disabled ;
}

# PXE boot disabling
aesys_disable_pxe () {

    mkdir -p ${IMAGE_ROOTFS}/data/.sys ;
    touch ${IMAGE_ROOTFS}/data/.sys/pxe.disabled ;
}

aesys_disable_static_pxe () {

    mkdir -p ${IMAGE_ROOTFS}/data/.sys ;
    touch ${IMAGE_ROOTFS}/data/.sys/pxe.static.disabled ;
}

aesys_disable_mixed_pxe () {

    mkdir -p ${IMAGE_ROOTFS}/data/.sys ;
    touch ${IMAGE_ROOTFS}/data/.sys/pxe.mixed.disabled ;
}

# Banner management
aesys_clear_banners () {

    : > ${IMAGE_ROOTFS}/etc/issue ;
    : > ${IMAGE_ROOTFS}/etc/issue.net ;
    if [ -n "${DISTRO_NAME}" ]; then
            printf "${DISTRO_NAME} " >> ${IMAGE_ROOTFS}/etc/issue
            printf "${DISTRO_NAME} " >> ${IMAGE_ROOTFS}/etc/issue.net
            if [ -n "${DISTRO_VERSION}" ]; then
                    distro_version_nodate="${@d.getVar('DISTRO_VERSION').replace('snapshot-${DATE}','snapshot').replace('${DATE}','')}"
                    printf "%s " $distro_version_nodate >> ${IMAGE_ROOTFS}/etc/issue
                    printf "%s " $distro_version_nodate >> ${IMAGE_ROOTFS}/etc/issue.net
            fi
            printf "\\\n \\\l\n" >> ${IMAGE_ROOTFS}/etc/issue
            echo >> ${IMAGE_ROOTFS}/etc/issue
            echo "%h"    >> ${IMAGE_ROOTFS}/etc/issue.net  
            echo >> ${IMAGE_ROOTFS}/etc/issue.net
    fi
}

# Disable unwanted process on specific boards
disable_unwanted_services_2328 () {
    systemctl --root=${IMAGE_ROOTFS} disable \
        nslcd.service \
        avahi-daemon.service \
        variscite-bt.service \
        variscite-wifi.service \
        ofono.service \
        obex.service \
        ntpd.service \
        tcf-agent.service \
        avahi-daemon.socket || true ;
}

