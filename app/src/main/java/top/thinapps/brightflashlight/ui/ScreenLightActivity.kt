package top.thinapps.brightflashlight.ui

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import top.thinapps.brightflashlight.R
import top.thinapps.brightflashlight.databinding.ActivityScreenLightBinding
import top.thinapps.brightflashlight.prefs.AppPreferences
import java.util.Locale

class ScreenLightActivity : ComponentActivity() {

    private data class ScreenPreset(
        val key: String,
        val buttonId: Int,
        val colorResId: Int
    )

    private lateinit var binding: ActivityScreenLightBinding
    private lateinit var appPreferences: AppPreferences
    private var colorTrayCollapsed = false

    private val presets = listOf(
        ScreenPreset(PRESET_WHITE, R.id.btnPresetWhite, R.color.screen_preset_white),
        ScreenPreset(PRESET_COOL_WHITE, R.id.btnPresetCoolWhite, R.color.screen_preset_cool_white),
        ScreenPreset(PRESET_WARM, R.id.btnPresetWarm, R.color.screen_preset_warm),
        ScreenPreset(PRESET_CANDLE, R.id.btnPresetCandle, R.color.screen_preset_candle),
        ScreenPreset(PRESET_AMBER, R.id.btnPresetAmber, R.color.screen_preset_amber),
        ScreenPreset(PRESET_YELLOW, R.id.btnPresetYellow, R.color.screen_preset_yellow),
        ScreenPreset(PRESET_ORANGE, R.id.btnPresetOrange, R.color.screen_preset_orange),
        ScreenPreset(PRESET_RED, R.id.btnPresetRed, R.color.screen_preset_red),
        ScreenPreset(PRESET_PINK, R.id.btnPresetPink, R.color.screen_preset_pink),
        ScreenPreset(PRESET_MAGENTA, R.id.btnPresetMagenta, R.color.screen_preset_magenta),
        ScreenPreset(PRESET_LAVENDER, R.id.btnPresetLavender, R.color.screen_preset_lavender),
        ScreenPreset(PRESET_PURPLE, R.id.btnPresetPurple, R.color.screen_preset_purple),
        ScreenPreset(PRESET_BLUE, R.id.btnPresetBlue, R.color.screen_preset_blue),
        ScreenPreset(PRESET_SKY, R.id.btnPresetSky, R.color.screen_preset_sky),
        ScreenPreset(PRESET_CYAN, R.id.btnPresetCyan, R.color.screen_preset_cyan),
        ScreenPreset(PRESET_AQUA, R.id.btnPresetAqua, R.color.screen_preset_aqua),
        ScreenPreset(PRESET_TEAL, R.id.btnPresetTeal, R.color.screen_preset_teal),
        ScreenPreset(PRESET_GREEN, R.id.btnPresetGreen, R.color.screen_preset_green),
        ScreenPreset(PRESET_MINT, R.id.btnPresetMint, R.color.screen_preset_mint),
        ScreenPreset(PRESET_LIME, R.id.btnPresetLime, R.color.screen_preset_lime)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
        }

        appPreferences = AppPreferences(applicationContext)
        binding = ActivityScreenLightBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val backButton = setupBackButton()
        applyWindowInsets(backButton)
        setupColorTrayToggle()
        setupPresetButtons()
        clearPresetSelection()
        showColor(COLOR_MAX, COLOR_MAX, COLOR_MAX)
        restorePreferences()
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    }

    private fun setupBackButton(): View {
        val backButton: ImageButton = binding.root.findViewById(R.id.btnScreenBack)
        backButton.setOnClickListener { view ->
            view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            finish()
        }
        return backButton
    }

    private fun applyWindowInsets(backButton: View) {
        val baseTrayLeft = binding.layoutScreenControls.paddingLeft
        val baseTrayRight = binding.layoutScreenControls.paddingRight
        val baseScrollBottom = binding.scrollScreenControls.paddingBottom
        val backButtonLayoutParams = backButton.layoutParams as ViewGroup.MarginLayoutParams
        val baseBackStart = backButtonLayoutParams.marginStart
        val baseBackTop = backButtonLayoutParams.topMargin
        val backButtonClearance = baseBackTop + backButtonLayoutParams.height

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            val startInset = if (binding.root.layoutDirection == View.LAYOUT_DIRECTION_RTL) {
                bars.right
            } else {
                bars.left
            }

            binding.layoutScreenControls.updatePadding(
                left = baseTrayLeft + bars.left,
                right = baseTrayRight + bars.right
            )
            binding.scrollScreenControls.updatePadding(bottom = baseScrollBottom + bars.bottom)
            binding.scrollScreenControls.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                topMargin = backButtonClearance + bars.top
            }
            backButton.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                marginStart = baseBackStart + startInset
                topMargin = baseBackTop + bars.top
            }
            insets
        }
        ViewCompat.requestApplyInsets(binding.root)
    }

    private fun setupColorTrayToggle() {
        colorTrayToggleButton().setOnClickListener { view ->
            view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            toggleColorTray()
        }
        updateColorTrayToggle()
    }

    private fun toggleColorTray() {
        applyColorTrayCollapsed(!colorTrayCollapsed)
        saveColorTrayPreference()
    }

    private fun applyColorTrayCollapsed(collapsed: Boolean) {
        colorTrayCollapsed = collapsed
        binding.layoutScreenPresets.visibility = if (colorTrayCollapsed) View.GONE else View.VISIBLE
        updateColorTrayToggle()
    }

    private fun updateColorTrayToggle() {
        val toggleButton = colorTrayToggleButton()
        if (colorTrayCollapsed) {
            toggleButton.setImageResource(R.drawable.ic_expand_less)
            toggleButton.contentDescription = getString(R.string.action_show_color_tray)
        } else {
            toggleButton.setImageResource(R.drawable.ic_expand_more)
            toggleButton.contentDescription = getString(R.string.action_hide_color_tray)
        }
    }

    private fun setupPresetButtons() {
        presets.forEach { preset ->
            buttonForPreset(preset).setOnClickListener { view ->
                view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                applyPreset(preset.key)
            }
        }
    }

    private fun restorePreferences() {
        lifecycleScope.launch {
            val saved = appPreferences.preferences.first()
            applyColorTrayCollapsed(saved.screenLightTrayCollapsed)
            val preset = presetForKey(saved.screenLightPreset)
            if (preset == null) {
                clearPresetSelection()
                showColor(saved.screenLightR, saved.screenLightG, saved.screenLightB)
            } else {
                showPreset(preset)
            }
        }
    }

    private fun applyPreset(key: String) {
        val preset = presetForKey(key) ?: return
        showPreset(preset)
        saveColorPreference(preset)
    }

    private fun showPreset(preset: ScreenPreset) {
        setSelectedPreset(preset.key)
        showColor(colorForPreset(preset))
    }

    private fun clearPresetSelection() {
        setSelectedPreset(selectedKey = null)
    }

    private fun setSelectedPreset(selectedKey: String?) {
        val normalStroke = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.screen_preset_tile_stroke))
        val selectedStroke = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.screen_preset_tile_selected_stroke))
        val normalStrokeWidth = resources.getDimensionPixelSize(R.dimen.screen_light_preset_tile_stroke_width)
        val selectedStrokeWidth = resources.getDimensionPixelSize(R.dimen.screen_light_preset_selected_stroke_width)

        presets.forEach { preset ->
            val selected = preset.key == selectedKey
            val button = buttonForPreset(preset)
            button.isChecked = selected
            button.strokeColor = if (selected) selectedStroke else normalStroke
            button.strokeWidth = if (selected) selectedStrokeWidth else normalStrokeWidth
        }
    }

    private fun buttonForPreset(preset: ScreenPreset): MaterialButton {
        return binding.root.findViewById(preset.buttonId)
    }

    private fun colorTrayToggleButton(): ImageButton {
        return binding.root.findViewById(R.id.btnColorTrayToggle)
    }

    private fun colorText(): TextView {
        return binding.root.findViewById(R.id.tvColor)
    }

    private fun colorForPreset(preset: ScreenPreset): Int {
        return ContextCompat.getColor(this, preset.colorResId)
    }

    private fun presetForKey(key: String?): ScreenPreset? {
        return presets.firstOrNull { it.key == key }
    }

    private fun saveColorPreference(preset: ScreenPreset) {
        val color = colorForPreset(preset)
        lifecycleScope.launch {
            appPreferences.saveScreenLightColor(
                Color.red(color),
                Color.green(color),
                Color.blue(color),
                preset.key
            )
        }
    }

    private fun saveColorTrayPreference() {
        lifecycleScope.launch {
            appPreferences.saveScreenLightTrayCollapsed(colorTrayCollapsed)
        }
    }

    private fun showColor(color: Int) {
        showColor(Color.red(color), Color.green(color), Color.blue(color))
    }

    private fun showColor(r: Int, g: Int, b: Int) {
        val normalizedR = normalizeColor(r)
        val normalizedG = normalizeColor(g)
        val normalizedB = normalizeColor(b)
        val color = Color.rgb(normalizedR, normalizedG, normalizedB)
        binding.root.setBackgroundColor(color)
        applySystemBarContrast(color)
        colorText().text = getString(
            R.string.screen_color_value,
            formatColorHex(normalizedR, normalizedG, normalizedB)
        )
    }

    private fun applySystemBarContrast(color: Int) {
        val useDarkIcons = Color.luminance(color) >= SYSTEM_BAR_DARK_ICON_LUMINANCE
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = useDarkIcons
            isAppearanceLightNavigationBars = useDarkIcons
        }
    }

    private fun normalizeColor(value: Int): Int {
        return value.coerceIn(COLOR_MIN, COLOR_MAX)
    }

    private fun formatColorHex(r: Int, g: Int, b: Int): String {
        return String.format(Locale.US, "#%02X%02X%02X", r, g, b)
    }

    private companion object {
        const val PRESET_WHITE = "WHITE"
        const val PRESET_COOL_WHITE = "COOL_WHITE"
        const val PRESET_WARM = "WARM"
        const val PRESET_CANDLE = "CANDLE"
        const val PRESET_AMBER = "AMBER"
        const val PRESET_YELLOW = "YELLOW"
        const val PRESET_ORANGE = "ORANGE"
        const val PRESET_RED = "RED"
        const val PRESET_PINK = "PINK"
        const val PRESET_MAGENTA = "MAGENTA"
        const val PRESET_LAVENDER = "LAVENDER"
        const val PRESET_PURPLE = "PURPLE"
        const val PRESET_BLUE = "BLUE"
        const val PRESET_SKY = "SKY"
        const val PRESET_CYAN = "CYAN"
        const val PRESET_AQUA = "AQUA"
        const val PRESET_TEAL = "TEAL"
        const val PRESET_GREEN = "GREEN"
        const val PRESET_MINT = "MINT"
        const val PRESET_LIME = "LIME"
        const val COLOR_MIN = 0
        const val COLOR_MAX = 255
        const val SYSTEM_BAR_DARK_ICON_LUMINANCE = 0.5f
    }
}
