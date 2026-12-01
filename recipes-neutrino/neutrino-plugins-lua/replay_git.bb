include neutrino-lua-plugins-target-pattern.inc

MAINTAINER = "vanhofen"
HOMEPAGE = "https://github.com/neutrino-images/ni-neutrino-plugins"

PV = "ni-git-${SRCPV}"
PE = "1"
PR = "r3"

# The source directory and its files are named replay-lua; the package
# keeps the name replay.
SRC_NAME = "replay-lua"

SRC_SUBPATH = "scripts-lua/plugins/${SRC_NAME}"

MIGIT_SUBDIR = "${SRC_SUBPATH}"

SRC_URI = " \
	git://github.com/neutrino-images/ni-neutrino-plugins.git;protocol=https;branch=master \
"
