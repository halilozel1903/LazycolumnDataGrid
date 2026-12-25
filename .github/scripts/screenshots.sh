#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
sleep 20 # wait for the artist photos
shot list "Taylor Swift"
tap "Age ↑"
sleep 10
shot youngest-first "Tate McRae"
tap "Tate McRae" 2>/dev/null || adb shell input tap 540 640
sleep 5
shot detail "Back"

# The back button returns to the list, still sorted.
adb shell input keyevent KEYCODE_BACK
sleep 2
shot after-back "Tate McRae"
