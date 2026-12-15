SUMMARY = "Neutrino Lua Plugin: dailyme TV"
DESCRIPTION = "Plays the live channels of dailyme TV, sorted into groups, \
with the schedule on the infobar."
HOMEPAGE = "https://github.com/tuxbox-neutrino/plugin-lua-dailyme"

# Neutrino's package manager lists the packages of this section as plugins.
SECTION = "neutrino-plugin"

LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://${S}/LICENSE;md5=b234ee4d69f5fce4486a80fdaf4a4263"

PR = "r0"

inherit gitpkgv
PKGV = "${GITPKGVTAG}"

SRC_URI = "git://github.com/tuxbox-neutrino/plugin-lua-dailyme.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

inherit allarch

# for common neutrino paths (plugin dirs, prefix, ...)
include ../neutrino/neutrino-common-vars.inc

# The plugin decodes the channel list, some 400 kB, with the Lua module
# cjson; it falls back to json.lua, which takes much longer.
RDEPENDS:${PN} = "lua-cjson"

do_compile[noexec] = "1"

do_install () {
	oe_runmake \
		DESTDIR=${D} \
		PREFIX=${N_PREFIX}${N_DATADIR}/neutrino \
		PLUGIN_SUBDIR=$(basename ${N_PLUGIN_DIR}) \
		LUAPLUGIN_SUBDIR=$(basename ${N_LUAPLUGIN_DIR}) \
		install
}

FILES:${PN} += " \
	${N_PLUGIN_DIR} \
	${N_LUAPLUGIN_DIR} \
"
