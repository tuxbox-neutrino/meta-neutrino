SUMMARY = "Neutrino LUA Plugins"
DESCRIPTION = "A collection of Neutrino-Script Plugins from different providers."
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=801f80980d171dd6425610833a22dbe6 \
"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup neutrino-boxmap

PR = "r2"
PACKAGES = "${PN}"

# favorites-to-bin writes a .bin update package, the format of the Coolstream
# images.
FAVORITES_TO_BIN = "${@'favorites-to-bin' if d.getVar('NEUTRINO_BOXTYPE') == 'coolstream' else ''}"

RDEPENDS:${PN} = " \
        ard-mediathek \
        browser \
        ${FAVORITES_TO_BIN} \
        heizoelpreise \
        local-tv \
        logoupdater \
        mediathek \
        mtv \
        myspass \
        netzkino \
        neutrino-lua-plugins-shared-files \
        neutrino-lua-plugins-plutotv \
        rcu-switcher \
        replay \
        rss \
        settingsupdater \
        to-web-tv-xml \
        webradio \
        webtv \
        xupnpd-content \
        zdfhbbtv \
"
