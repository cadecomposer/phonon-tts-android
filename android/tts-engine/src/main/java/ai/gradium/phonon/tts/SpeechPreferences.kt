package ai.gradium.phonon.tts

import android.content.Context

/** Preferences that affect how incoming text is spoken. */
object SpeechPreferences {
    private const val NAME = "speech"
    private const val STRIP_SSML = "strip_ssml"

    /** Raw SSML is read aloud unless the user explicitly opts in to stripping it. */
    fun stripSsml(context: Context): Boolean =
        context.getSharedPreferences(NAME, Context.MODE_PRIVATE).getBoolean(STRIP_SSML, false)

    fun setStripSsml(context: Context, enabled: Boolean) {
        context.getSharedPreferences(NAME, Context.MODE_PRIVATE).edit().putBoolean(STRIP_SSML, enabled).apply()
    }
}
