
PROVIDES = "virtual/neutrino"
RPROVIDES:${PN} = "neutrino-mp virtual/neutrino"

RCONFLICTS:${PN} = "neutrino-mp"
RREPLACES:${PN} = "neutrino-mp"

CONFLICTS:${PN} = "neutrino-mp"
REPLACES:${PN} = "neutrino-mp"


inherit autotools pkgconfig systemd ccache gitpkgv neutrino-boxmap
include neutrino-build-config.inc

# Keep configure in sync with configure.ac so optional Lua provider selection
# works in OE builds without relying on generated files in the source tree.
AUTOTOOLS_AUTORECONF = "1"

DEPENDS += " \
	curl \
	ffmpeg \
	flac \
	freetype \
	freetype-native \
	fribidi \
	gettext \
	giflib \
	glib-2.0 \
	libass \
	libbluray \
	libdvbsi++ \
	libid3tag \
	libjpeg-turbo \
	pugixml \
	libpng \
	libsigc++-2.0\
	virtual/lua \
	luaposix \
	openssl \
	openthreads \
	virtual/libstb-hal \
	virtual/libiconv \
	fontconfig \
	libpng \
	tremor \
	zlib \
"

RDEPENDS:${PN} = "virtual/libstb-hal virtual/lua luaposix lua-expat ffmpeg"
# `streamripper` backs the streamripper.sh internet-radio recording helper.
# Like grab/hd-idle it is a standalone CLI tool, not linked into Neutrino, so
# it is an optional recommendation rather than a hard runtime dependency.
RRECOMMENDS:${PN} += "streamripper"
# `grab` is optional, but enables screenshot/GLCD capture features in Neutrino.
RRECOMMENDS:${PN} += "grab"
# `hd-idle` enables the HDD spindown timeout applied by the disk menu
# (CHDDDestExec); without it the "Apply" action cannot spin down USB disks.
RRECOMMENDS:${PN} += "hd-idle"
# `autofs` backs the AutoMount pages of the web interface, which Neutrino's
# own `make install` ships into the httpd directory. It used to come with the
# separate neutrino-webif package; images carry it anyway, so like grab it is
# a recommendation for feed installs rather than a hard dependency.
RRECOMMENDS:${PN} += "autofs"
# The web interface was once packaged on its own as neutrino-webif, into the
# same httpd directory. Neutrino owns those files now and takes that package's
# place on an upgrade instead of clashing with it.
RREPLACES:${PN} += "neutrino-webif"
RCONFLICTS:${PN} += "neutrino-webif"
# `ntpdate` is an optional portability fallback for Neutrino's network-time
# sync. sectionsd picks a provider at sync time:
#   chrony (preferred) > ntpdate > ntpd > DVB stream time (TDT/TOT).
# On Tuxbox-OS default images chrony owns network time, and
# `NO_RECOMMENDATIONS=1` keeps ntpdate out of the rootfs, so this recommendation
# only takes effect on opkg/derived images that ship no chrony. Neutrino never
# rewrites chrony.conf and disables NTP gracefully when no provider is present,
# so this stays a recommendation, not a hard dependency.
RRECOMMENDS:${PN} += "ntpdate"

# Python scripting: the binding of the script API, pyclient and the Python
# client scripts Neutrino ships. The interpreter starts with the first Python
# script, not with Neutrino. libpython comes in as a shared-library
# dependency; python3-core brings the standard library the interpreter needs
# to start at all.
PACKAGECONFIG ??= "python"
PACKAGECONFIG[python] = "--enable-python,--disable-python,python3,python3-core"

S = "${WORKDIR}/git"

# Use modern override syntax so systemd.bbclass can reliably generate
# package scripts/presets on kirkstone and newer bitbake versions.
SYSTEMD_SERVICE:${PN} = "neutrino.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

YT_DEV_KEY ?= "XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX"

TMDB_DEV_KEY ?= "XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX"

SHOUTCAST_DEV_KEY ?= "XXXXXXXXXXXXXXXX"

OMDB_API_KEY ?= "XXXXXXXX"

WEATHER_DEV_KEY ?= "XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX"

# Service Key for the image portal service.  Defaults to the distro-wide
# value from tuxbox.conf (${TUXBOX_SERVICE_KEY}) so the compile-time
# baked constant matches /etc/image-version.  Contract:
# docs/SERVICE-KEY.md
SERVICE_KEY ?= "${TUXBOX_SERVICE_KEY}"

# to find in neutrino-common-vars.inc
#N_PREFIX = "/usr" 

N_EXEC_PREFIX = "${N_PREFIX}/bin"

EXTRA_OECONF = " \
	--enable-maintainer-mode \
	--enable-silent-rules \
	--enable-upnp \
	--enable-mdev \
	--enable-fribidi \
	--enable-pugixml \
	--enable-giflib \
	--with-tremor \
	--enable-flac \
	--enable-ffmpegdec \
	--enable-lua \
	--with-lua-provider=${TUXBOX_LUA_PROVIDER} \
	${NEUTRINO_OECONF_BASE} \
	--exec_prefix=${N_EXEC_PREFIX} \
	--includedir=${N_PREFIX}/include \
	\
	--with-stb-hal-includes=${STAGING_INCDIR}/libstb-hal \
	\
	${NEUTRINO_OECONF_DIRS_COMMON} \
	--with-datadir=${N_DATADIR} \
	${NEUTRINO_OECONF_DIRS_NEUTRINO} \
	\
	--with-tmdb-api-key="${TMDB_DEV_KEY}" \
	--with-omdb-api-key="${OMDB_API_KEY}" \
	--with-youtube-api-key="${YT_DEV_KEY}" \
	--with-shoutcast-dev-id="${SHOUTCAST_DEV_KEY}" \
	--with-weather-api-key="${WEATHER_DEV_KEY}" \
	--with-weather-api-version="${WEATHER_API_VERSION}" \
	--with-service-key="${SERVICE_KEY}" \
	\
	--enable-pip \
	--enable-lcd4linux \
	--enable-mcp \
"

EXTRA_OECONF:remove:qemux86 = " --enable-pip"
EXTRA_OECONF:remove:qemux86-64 = " --enable-pip"

# EXTRA_OECONF += " \
# 	--enable-dynamicdemux \
# "

EXTRA_OEMAKE += "'ARFLAGS=rc'"

# VERSION_FILE = "${N_PREFIX}/.version"

# Keep Lua headers reachable for both plain Lua and LuaJIT builds.
N_LUA_CFLAGS = "-I${STAGING_INCDIR} -I${STAGING_INCDIR}/luajit-2.1"

N_CFLAGS = "-Wall -Wextra -Wshadow -Wno-psabi ${DEBUG_FLAGS} ${FULL_OPTIMIZATION} -fno-strict-aliasing -rdynamic -DENABLE_FREESATEPG -DNEW_LIBCURL \
-I${S}/lib/libcoolstream2 -I${STAGING_INCDIR}/freetype2 -I${STAGING_INCDIR}/sigc++-2.0 -I${STAGING_INCDIR}/glib-2.0 -I${STAGING_LIBDIR}/glib-2.0/include \
${N_LUA_CFLAGS} \
"

N_CXXFLAGS = "${N_CFLAGS}"

N_LDFLAGS += "-Wl,--hash-style=gnu -Wl,-rpath-link, ${STAGING_LIBDIR} -lcurl -ldl -lass"
N_CPPFLAGS = "-DDYNAMIC_LUAPOSIX -D__KERNEL_STRICT_NAMES -D__STDC_CONSTANT_MACROS"
CPPFLAGS = "${N_CPPFLAGS}"

do_configure:prepend() {
        ln -sf ${B}/src/gui/version.h ${S}/src/gui/
}


do_compile () {
	# unset CFLAGS CXXFLAGS LDFLAGS
	oe_runmake CFLAGS="${N_CFLAGS}" CXXFLAGS="${N_CXXFLAGS}" LDFLAGS="${N_LDFLAGS}"
}


do_install:prepend () {
	install -d ${D}${sysconfdir}/network
	install -d ${D}${systemd_unitdir}/system
	install -d ${D}${bindir}
	install -d ${D}${N_CONFIG_DIR}
	install -d ${D}${sysconfdir}/neutrino/plugins
	install -d ${D}${localstatedir}/cache
	install -d ${D}/lib/mdev/fs

	# why this ???
	touch ${D}/usr/bin/enigma2
}

do_install:append() {
	install -d ${D}${sysconfdir}/neutrino/bin ${D}${sysconfdir}/neutrino/plugins/luaplugins
	install -d ${D}${sysconfdir}/neutrino/plugins/webradio ${D}${sysconfdir}/neutrino/plugins/webtv
	# luaclient looks here first for a script called by its name alone
	install -d ${D}${N_LUACLIENTSCRIPT_DIR_VAR}
	if ${@bb.utils.contains('PACKAGECONFIG', 'python', 'true', 'false', d)}; then
		# pyclient looks here first for a script called by its name alone
		install -d ${D}${N_PYCLIENTSCRIPT_DIR_VAR}
	fi

	# We don't install the update.urls file with the neutrino target.
	# The content is inserted during the creation of the image (See: neutrino-image-base.inc).
	# touch ${D}/etc/update.urls

	# Install this layer's own files here, not in do_install:prepend: whatever
	# the upstream "make install" ships under the same name would otherwise
	# overwrite them again (this is what happened to tobackup.conf).
	install -m 0644 ${WORKDIR}/neutrino.service ${D}${systemd_unitdir}/system/
	install -m 0644 ${WORKDIR}/neutrino-log.service ${D}${systemd_unitdir}/system
	install -m 0755 ${WORKDIR}/neutrino.sh_tuxbox ${D}${bindir}/neutrino.sh
	install -m 0755 ${WORKDIR}/streamripper.sh ${D}${bindir}/streamripper.sh
	install -m 755 ${WORKDIR}/pre-wlan0.sh ${D}${sysconfdir}/network/
	install -m 755 ${WORKDIR}/post-wlan0.sh ${D}${sysconfdir}/network/
	install -m 644 ${WORKDIR}/timezone.xml ${D}${sysconfdir}/timezone.xml
	install -m 755 ${WORKDIR}/mount.mdev ${D}/lib/mdev/fs/mount
}

FILES:${PN} += "\
	${sysconfdir} \
	${datadir} \
	/share \
	/lib \
"

# Files the user edits on the box: on an update opkg keeps a copy changed
# on the box and puts the packaged version next to it as <file>-opkg.
# Release data (satellites.xml, cables.xml, terrestrial.xml,
# providermap.xml, radio-stations.xml, timezone.xml) and the start
# templates under initial/ are not listed, so an update keeps replacing
# them with current data.
CONFFILES:${PN} += "\
	${N_CONFIG_DIR}/nhttpd.conf \
	${N_CONFIG_DIR}/tuxtxt/tuxtxt2.conf \
	${N_CONFIG_DIR}/radio-favorites.xml \
	${N_CONFIG_DIR}/weather-favorites.xml \
	${N_CONFIG_DIR}/tobackup.conf \
	${N_CONFIG_DIR}/epglanguages.conf \
	${N_CONFIG_DIR}/encoding.conf \
	${N_CONFIG_DIR}/bad_package_pattern.list \
	${N_ZAPITDIR}/myservices.xml \
	${N_ZAPITDIR}/epgmap.xml \
	${N_WEBTV_DIR_VAR}/webtv_usr.xml \
	${N_WEBRADIO_DIR_VAR}/webradio_usr.xml \
	${sysconfdir}/network/pre-wlan0.sh \
	${sysconfdir}/network/post-wlan0.sh \
"

systemd_prerm() {
}

systemd_postinst() {
OPTS=""

if [ -n "$D" ]; then
    OPTS="--root=$D"
fi

if type systemctl >/dev/null 2>/dev/null; then
	if [ -z "$D" ]; then
		systemctl daemon-reload
	fi

	systemctl $OPTS ${SYSTEMD_AUTO_ENABLE} ${SYSTEMD_SERVICE}
fi
}


pkg_postinst_ontarget:${PN} () {
	update-alternatives --install /bin/backup.sh backup.sh /usr/bin/backup.sh 100
	update-alternatives --install /bin/install.sh install.sh /usr/bin/install.sh 100
	update-alternatives --install /bin/restore.sh restore.sh /usr/bin/restore.sh 100
	# pic2m2v is only available on platforms that use "real" libstb-hal
	if which pic2m2v >/dev/null 2>&1; then
		# neutrino icon path
		I=/usr/share/tuxbox/neutrino/icons
		pic2m2v $I/mp3.jpg $I/radiomode.jpg $I/scan.jpg $I/shutdown.jpg $I/start.jpg
	fi
	touch /tmp/.restart_neutrino
}
