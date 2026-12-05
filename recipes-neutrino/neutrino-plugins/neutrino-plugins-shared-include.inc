# fb_device.h and rc_device_hardcoded.h are shared by several plugins and sit
# in the include directory of the plugin collection, not in the plugin's own
# repository. Recipes whose sources read them include this file.
SRC_URI += " \
	git://github.com/neutrino-images/ni-neutrino-plugins.git;name=include;protocol=https;subpath=include;destsuffix=include;branch=master \
"
SRCREV_include = "${AUTOREV}"
