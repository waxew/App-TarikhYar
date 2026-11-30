package ir.tarikhyar.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Initializes the Hilt application component.
 *
 * Existing profile and event data remain in the legacy SharedPreferences repository
 * until an explicit, tested migration path is implemented.
 */
@HiltAndroidApp
class TarikhYarApplication : Application()
