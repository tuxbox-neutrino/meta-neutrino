
include neutrino-themes.inc

DESCRIPTION = "${PRE_DESCRIPTION}"
HOMEPAGE = "https://github.com/TangoCash/neutrino-tangos"
MAINTAINER = "Tango"
SUMMARY = "${DESCRIPTION} by ${MAINTAINER}"

# The whole repository is checked out: the reference date of the package is
# read from the HEAD of the source tree, and only a full checkout has the
# built revision there. A sub-path clone keeps the default branch as HEAD.
SRC_URI = "git://github.com/TangoCash/neutrino-tangos.git;branch=master;protocol=https"
S = "${WORKDIR}/git"

PR:append = ".2"

SRCREV = "${AUTOREV}"
PV = "git-${SRCREV}"

do_install () {
	install -d ${D}/var/tuxbox/themes
	THEME_LIST="GlassHD Lechuk Sportster TangoCash adtheme bgfade colors dbox-all megasat4000 nesh"
	for t in  ${THEME_LIST} ; do
		install -m 644 ${S}/data/themes/${t}.theme ${D}/var/tuxbox/themes
	done

	install -d ${D}/var/tuxbox/themes/${PN}-icons/icons
	ICONS=`find ${S}/data/icons -name *.png`
	for i in  ${ICONS} ; do
		install -m 644 ${i} ${D}/var/tuxbox/themes/${PN}-icons/icons
	done

	for t in  ${THEME_LIST} ; do
		LINKNAME=${D}/var/tuxbox/themes/${t}
		ln -sf /var/tuxbox/themes/${PN}-icons ${LINKNAME}
	done
}
