SUMMARY = "Neutrino Lua Plugin: CleverTanken"
DESCRIPTION = "Current fuel prices of filling stations nearby in Germany, \
from the Tankerkoenig API, with a location search by postcode."
HOMEPAGE = "https://github.com/tuxbox-neutrino/plugin-lua-clevertanken"

# Neutrino's package manager lists the packages of this section as plugins.
SECTION = "neutrino-plugin"

LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://${S}/LICENSE;md5=1ebbd3e34237af26da5dc08a4e440464"

PR = "r0"

inherit gitpkgv
PKGV = "${GITPKGVTAG}"

SRC_URI = "git://github.com/tuxbox-neutrino/plugin-lua-clevertanken.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

inherit allarch

# for common neutrino paths (plugin dirs, config dir, prefix, ...)
include ../neutrino/neutrino-common-vars.inc

# The plugin loads the Lua module cjson and fetches its data with curl
# over HTTPS, checked against the system CA bundle.
RDEPENDS:${PN} = "lua-cjson curl ca-certificates"

do_compile[noexec] = "1"

do_install () {
	oe_runmake \
		DESTDIR=${D} \
		PREFIX=${N_PREFIX}${N_DATADIR}/neutrino \
		PLUGIN_SUBDIR=$(basename ${N_PLUGIN_DIR}) \
		LUAPLUGIN_SUBDIR=$(basename ${N_LUAPLUGIN_DIR}) \
		CONFIGDIR=${N_CONFIG_DIR} \
		install
}

FILES:${PN} += " \
	${N_PLUGIN_DIR} \
	${N_LUAPLUGIN_DIR} \
	${N_CONFIG_DIR}/clevertanken.conf \
"

# The configuration holds the user's API key and location; an upgrade must
# not replace it.
CONFFILES:${PN} = "${N_CONFIG_DIR}/clevertanken.conf"
