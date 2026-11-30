adb install --no-streaming "$1"
adb shell am start -W -n ir.tarikhyar.app/.MainActivity
sleep 8
adb shell dumpsys activity activities | grep -E "(mResumedActivity|topResumedActivity).*ir\.tarikhyar\.app/\.MainActivity" > /dev/null
