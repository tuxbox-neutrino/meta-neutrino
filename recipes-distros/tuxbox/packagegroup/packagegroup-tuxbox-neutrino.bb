# Packagegroup: Tuxbox Neutrino Stack
#
# Neutrino GUI and related packages

DESCRIPTION = "Tuxbox-OS Neutrino GUI packages"
LICENSE = "MIT"
PR = "r8"

inherit packagegroup

RDEPENDS:${PN} = " \
    neutrino \
    libstb-hal \
    logoupdater \
    mediathek \
    neutrino-plugins \
    ${@bb.utils.contains('MACHINE_FEATURES', 'fastboot', 'neutrino-lua-stb-plugins', '', d)} \
    ${@bb.utils.contains('DISTRO_TYPE', 'development', 'neutrino-webui-ext-api-docs', '', d)} \
"

# Optional themes and generic script plugin bundles beyond the default runtime set.
# apitest is listed here to be built for the feed: tuxbox-image is assembled
# without recommended packages and does not install it. An image that installs
# recommended packages gets it.
RRECOMMENDS:${PN} = " \
    apitest \
    neutrino-lua-plugins \
    neutrino-themes \
    neutrino-logos \
"
