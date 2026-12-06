
include neutrino-lua-plugins-target-pattern.inc
LICENSE = "WTFPL"

MAINTAINER = "satbaby"

PR = "r4"

# The plugin reads its texts from a directory of its own name next to it.
do_install:append () {
	install -d ${D}${PLUGIN_INSTALLDIR}/zdfhbbtv/locale
	install -m 644 ${PLUGIN_SOURCE_DIR}/zdfhbbtv/locale/*.lua ${D}${PLUGIN_INSTALLDIR}/zdfhbbtv/locale
}
