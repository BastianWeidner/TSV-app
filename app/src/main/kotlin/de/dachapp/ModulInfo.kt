package de.dachapp

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import de.dachapp.module.SubApp

/** Symbol, Farbe und Infotext einer Unter-App für die Übersicht. */
data class ModulInfo(val icon: ImageVector, val farbe: Color, val info: String)

/** Übersichts-Angaben einer Unter-App. Seit 1.36.0 liefert jede Unter-App sie selbst (SubApp.symbol/farbe/info). */
object ModulInfos {
    fun zu(m: SubApp): ModulInfo = ModulInfo(m.symbol, m.farbe, m.info)
}
