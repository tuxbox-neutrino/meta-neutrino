SUMMARY = "Neutrino Lua Plugin: Replay"
DESCRIPTION = "Plays the programme of the channel being watched again \
from its start, over the broadcaster's own internet stream."
HOMEPAGE = "https://github.com/tuxbox-neutrino/plugin-lua-replay"

# Neutrino's package manager lists the packages of this section as plugins.
SECTION = "neutrino-plugin"

LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=801f80980d171dd6425610833a22dbe6"

# Versions come from the repository's tags; the epoch ranks them above
# versions that are plain commit counts.
PE = "2"
PR = "r4"

inherit gitpkgv
PKGV = "${GITPKGVTAG}"

SRC_URI = "git://github.com/tuxbox-neutrino/plugin-lua-replay.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

inherit allarch

# for common neutrino paths (plugin dirs, prefix, ...)
include ../neutrino/neutrino-common-vars.inc

# The plugin shows its choice of how far to go back with msgbox.
RDEPENDS:${PN} = "msgbox"

do_compile[noexec] = "1"

# The Makefile installs the files under the name replay-lua; the package
# keeps the name replay.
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
