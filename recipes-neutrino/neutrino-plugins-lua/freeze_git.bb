SUMMARY = "Neutrino Lua Plugin: Freeze"
DESCRIPTION = "Freezes the picture: shows a screenshot of video and OSD \
as a still until a key ends it."
HOMEPAGE = "https://github.com/tuxbox-neutrino/plugin-lua-freeze"

# Neutrino's package manager lists the packages of this section as plugins.
SECTION = "neutrino-plugin"

LICENSE = "WTFPL"
LIC_FILES_CHKSUM = "file://${S}/LICENSE;md5=f312a7c4d02230e8f2b537295d375c69"

PR = "r0"

inherit gitpkgv
PKGV = "${GITPKGVTAG}"

SRC_URI = "git://github.com/tuxbox-neutrino/plugin-lua-freeze.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

inherit allarch

# for common neutrino paths (plugin dirs, prefix, ...)
include ../neutrino/neutrino-common-vars.inc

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
