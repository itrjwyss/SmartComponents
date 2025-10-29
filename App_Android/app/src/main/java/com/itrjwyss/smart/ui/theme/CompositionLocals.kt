package com.itrjwyss.smart.ui.theme

import androidx.compose.runtime.compositionLocalOf

val LocalNavigateToScreenHandler = compositionLocalOf<(String) -> Unit> {
    error("No navigate to screen handler provided")
}

val LocalNavigateAndPopUp = compositionLocalOf<(String) -> Unit> {
    error("No navigate and pop up handler provided")
}
