include neutrino-lua-plugins-target-pattern.inc

SRC_NAME = "xupnpd"
SRC_SUBPATH = "${SRC_NAME}"
SUMMARY = "Content for xupnpd"
PR = "r3"

PROVIDES="virtual/neutrino-lua-plugin-xupnpd"
RPROVIDES_${PN} = "virtual/neutrino-lua-plugin-xupnpd"

MIGIT_ENABLED = "0"

SRC_URI = " \
    git://github.com/tuxbox-neutrino/plugin-scripts-lua.git;protocol=https;subpath=${SRC_SUBPATH};destsuffix=${SRC_DEST_SUFFIX};branch=master \
"
S = "${WORKDIR}/${SRC_DEST_SUFFIX}"

# xupnpd loads feed plugins only from the plugins folder beside its scripts
# (cfg.plugin_path). A script one level above is never read.
XUPNPD_PLUGIN_DIR = "${datadir}/xupnpd/plugins"

do_install () {
	install -d ${D}${XUPNPD_PLUGIN_DIR}
	set -- ${S}/xupnpd_*.lua
	if [ -e "$1" ]; then
		install -m 644 "$@" ${D}${XUPNPD_PLUGIN_DIR}/
	else
		bbwarn "No xupnpd_*.lua content files found in ${S}; continuing"
	fi

	# clean up, not required for content
	rm -rf ${D}/share
	rm -rf ${D}/usr/share/tuxbox
}

# The plugin for adult content is a package of its own, so that an image
# offers it only where it is asked for. Installing it asks for xupnpd.
PACKAGES =+ "${PN}-18plus"
FILES:${PN}-18plus = "${XUPNPD_PLUGIN_DIR}/xupnpd_18plus.lua"
RDEPENDS:${PN}-18plus = "xupnpd"

# ${PN} itself does not depend on xupnpd: it belongs to the Lua plugin
# collection, and xupnpd enables a UPnP server on the box. xupnpd
# recommends this package instead.
