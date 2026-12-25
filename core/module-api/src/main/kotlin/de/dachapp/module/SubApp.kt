package de.dachapp.module

import android.content.Context
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Vertrag zwischen Dach-App und Unter-App. Jede Unter-App liefert genau ein Objekt, das dieses Interface
 * implementiert, und wird damit in der Dach-App registriert. Unter-Apps kennen einander nicht.
 */
interface SubApp {
    /** Stabile, eindeutige Kennung, z. B. "werwolf". Wird zum Merken der geöffneten Unter-App genutzt. */
    val id: String

    /** Name in der Übersicht. */
    val title: String

    /** Ein Satz, wofür die Unter-App da ist. */
    val description: String

    /**
     * Symbol, Farbe und Infotext für Kachel, Kopf und Info-Dialog der Übersicht (seit 1.36.0 hier statt in
     * VariantenInfos je Variante, damit eine neue Unter-App sie nur an einer Stelle braucht).
     */
    val symbol: ImageVector get() = Icons.Filled.Apps
    val farbe: Color get() = Color(0xFF757575)
    val info: String get() = description

    /**
     * Oberfläche der Unter-App, bildschirmfüllend. [onExit] führt zurück zur Übersicht.
     * Die Unter-App darf die Zurück-Taste selbst abfangen; tut sie es nicht, schließt die Dach-App sie.
     */
    @Composable
    fun Content(onExit: () -> Unit)

    /**
     * Ein kurzer Hinweis für die Heute-Zeile der Übersicht und Widgets, z. B. "Training 17:15" oder "3 offen";
     * null, wenn heute nichts ansteht. Läuft im Hintergrund und liest nur, darf also keine Oberfläche anfassen.
     */
    fun heute(context: Context): String? = null

    /**
     * Beitrag zum Wochenrückblick für die Woche ab [montag] (bis zum Wochenende, in der laufenden Woche bis [jetzt]);
     * null, wenn die Unter-App nichts beiträgt oder in der Woche nichts passiert ist. Läuft im Hintergrund und liest
     * nur, siehe [Wochenrueckblick].
     */
    fun woche(context: Context, montag: java.time.LocalDate, jetzt: Long): Wochenbeitrag? = null

    /**
     * Beitrag zum Rückblick für einen beliebigen [zeitraum] (Woche, Monat, Quartal, Halbjahr, Jahr). Ohne eigene
     * Umsetzung gibt es nur den Wochenbeitrag aus [woche]. Läuft im Hintergrund und liest nur.
     */
    fun rueckblick(context: Context, zeitraum: Zeitraum, jetzt: Long): Wochenbeitrag? =
        if (zeitraum.art == Rueckblickart.WOCHE) woche(context, zeitraum.von, jetzt) else null
}
