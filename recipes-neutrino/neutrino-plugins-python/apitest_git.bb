SUMMARY = "Neutrino Python Plugin: API test"
DESCRIPTION = "Calls most of Neutrino's Python API once and reports which \
calls answered and which failed."
HOMEPAGE = "https://github.com/tuxbox-neutrino/plugin-python-apitest"

# Neutrino's package manager lists the packages of this section as plugins.
SECTION = "neutrino-plugin"

# The head of the script names the license. The checksum covers the common
# text of that license, so that an edit of the repository's LICENSE file
# cannot stop a build that follows the head of the branch.
LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0-or-later;md5=fed54355545ffd980b814dab4a3b312c"

PR = "r0"

inherit gitpkgv
PKGV = "${GITPKGVTAG}"

SRC_URI = "git://github.com/tuxbox-neutrino/plugin-python-apitest.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

inherit allarch

# for common neutrino paths (plugin dirs, prefix, ...)
include ../neutrino/neutrino-common-vars.inc

# The script imports modules of the interpreter's core package only. The
# module "neutrino" it tests is part of a Neutrino built with Python.
RDEPENDS:${PN} = "python3-core"

do_compile[noexec] = "1"

do_install () {
	oe_runmake \
		DESTDIR=${D} \
		PLUGIN_DIR=${N_PLUGIN_DIR} \
		install
}

FILES:${PN} += "${N_PLUGIN_DIR}"
