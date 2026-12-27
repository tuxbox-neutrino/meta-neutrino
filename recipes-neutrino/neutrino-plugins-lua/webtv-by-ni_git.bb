include neutrino-lua-plugins.inc
include neutrino-provider-webtv.inc

SUMMARY = "WebTV content from ni"
DESCRIPTION = "${SUMMARY}"
MAINTAINER = "ni"
SECTION = "optional"
HOMEPAGE = "https://github.com/neutrino-images/ni-neutrino-plugins"

SRC_NAME = "webtv"
MIGIT_SUBDIR = "scripts-lua/plugins/${SRC_NAME}"

SRC_URI = " \
	git://github.com/neutrino-images/ni-neutrino-plugins.git;protocol=https;branch=master \
"

SRCREV = "${AUTOREV}"
PKGV = "${MIGIT_PKGV}"
PE = "1"
PR = "r10"

do_compile[noexec] = "1"

PROVIDER_SKIP_BASENAMES = "filmon"

# webtv-by-tuxbox ships these. Neutrino keeps one channel for each address, so
# a second copy adds nothing but a second bouquet. The helper best_bitrate_m3u8
# stays in both packages, as rakutentv.xml names it.
PROVIDER_SKIP_BASENAMES += "plutotv_us sportschau yt_live zdfsport"

FILES:${PN} += " \
	${N_WEBTV_DIR} \
"
