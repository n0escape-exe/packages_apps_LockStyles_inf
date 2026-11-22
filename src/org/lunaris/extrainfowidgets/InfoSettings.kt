/* SPDX-License-Identifier: Apache-2.0 */
package org.lunaris.extrainfowidgets

import org.lunaris.clockmaker.ClockGlassStyle

object ExtraInfoLayout {
    const val ENABLED = "lockscreen_extra_info_widgets_enabled"
    const val LAYOUT = "lockscreen_extra_info_widgets_layout"
    const val BLUR = "lockscreen_extra_info_widgets_blur"
}

object ExtraInfoFreeformLayout {
    const val MODE = "lockscreen_extra_info_widgets_independent"
    const val LAYOUT = "lockscreen_extra_info_widgets_freeform_layout"
}

object InfoBackground {
    const val SETTING = "lockscreen_extra_info_widgets_background_style"
    const val GLASS_SETTING = "lockscreen_extra_info_widgets_glass_style"
    const val AX_BLUR = "ax_blur"
    const val LIQUID_GLASS = "liquid_glass"

    fun style(value: String?): String = if (value == LIQUID_GLASS) LIQUID_GLASS else AX_BLUR
}
