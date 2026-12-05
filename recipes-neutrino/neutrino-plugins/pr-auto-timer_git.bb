include neutrino-plugins-ni-env.inc

DESCRIPTION = "Automatisches Anlegen von Rec/Zap-Timern"

PR = "r3"

SUB_PATH = "scripts-sh/plugins/${PLUGIN_NAME}"

# Files the user edits; an upgrade must not replace them.
CONFFILES:${PN} += " \
	${N_CONFIG_DIR}/auto-record-cleaner.conf \
	${N_CONFIG_DIR}/auto-record-cleaner.rules \
	${N_CONFIG_DIR}/pr-auto-timer.conf \
	${N_CONFIG_DIR}/pr-auto-timer.rules \
"
