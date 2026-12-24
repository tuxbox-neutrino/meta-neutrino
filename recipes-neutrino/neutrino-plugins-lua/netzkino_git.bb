SUMMARY = "Neutrino Lua Plugin: Netzkino"
DESCRIPTION = "Plays the films of the streaming service Netzkino and saves \
them to the recording directory."
HOMEPAGE = "https://github.com/tuxbox-neutrino/plugin-lua-netzkino"

# Neutrino's package manager lists the packages of this section as plugins.
SECTION = "neutrino-plugin"

# The plugin's file header carries the MIT text. The checksum covers the
# common text of that license, so that an edit of the repository's LICENSE
# file cannot stop a build that follows the head of the branch.
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# Versions come from the repository's tags; the epoch ranks them above
# versions that are plain commit counts.
PE = "1"
PR = "r4"

inherit gitpkgv
PKGV = "${GITPKGVTAG}"

SRC_URI = "git://github.com/tuxbox-neutrino/plugin-lua-netzkino.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

inherit allarch

# for common neutrino paths (plugin dirs, prefix, ...)
include ../neutrino/neutrino-common-vars.inc

# The plugin reads the film lists with the Lua module json. It saves a film
# with the program curl, which checks the server's certificate against the
# CA bundle.
RDEPENDS:${PN} = "lua-json curl ca-certificates"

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
