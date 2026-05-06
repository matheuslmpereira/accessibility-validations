ADB=adb
TALKBACK_SERVICE=com.google.android.marvin.talkback/com.google.android.marvin.talkback.TalkBackService

.PHONY: devices
devices:
	$(ADB) devices

.PHONY: enable-talkback
enable-talkback:
	$(ADB) shell settings put secure enabled_accessibility_services $(TALKBACK_SERVICE)
	$(ADB) shell settings put secure accessibility_enabled 1

.PHONY: disable-talkback
disable-talkback:
	$(ADB) shell settings put secure enabled_accessibility_services null
	$(ADB) shell settings put secure accessibility_enabled 0

.PHONY: check-talkback
check-talkback:
	$(ADB) shell settings get secure enabled_accessibility_services
	$(ADB) shell settings get secure accessibility_enabled

.PHONY: open-accessibility-settings
open-accessibility-settings:
	$(ADB) shell am start -a android.settings.ACCESSIBILITY_SETTINGS