package de.dachapp

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.NewReleases
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.dachapp.module.SubApp
import de.dachapp.module.WasIstNeu
import de.dachapp.module.WasIstNeu.Punkt
import de.dachapp.module.WasIstNeu.Version

/**
 * „Was ist neu“ (Wunsch Bastian 2026-11-19): nach einem Update einmal die Änderungen zeigen, danach jederzeit
 * über Einstellungen → „Was ist neu“. Strikt lokal: gemerkt wird nur der zuletzt gesehene versionCode
 * in den SharedPreferences, keine Berechtigung, kein Netz. Logik und Filter siehe core/module-api WasIstNeu.kt.
 *
 * Neue Version eintragen: oben in [LISTE] einen Eintrag mit dem neuen versionCode aus app/build.gradle.kts.
 * Punkte, die nur eine Variante betreffen, bekommen `varianten = setOf("dach-app" | "schwimmen" | "gym" | "ela")`
 * (Gym-Punkte meist auch für „ela“, die Ela-Variante hat alle Gym-Module plus Wartung),
 * Punkte einer Unter-App `module = setOf("<id>")`, dann sieht die Gym-App z. B. keine Café-Punkte.
 * Kurz und in Alltagssprache schreiben, die Leser sind Tester und Freunde.
 */
object Neuigkeiten {
    private const val DACH = "dach-app"

    val LISTE: List<Version> = listOf(
        Version(
            67, "1.37.0",
            listOf(
                Punkt(
                    "Food & Boost: Schlaf und Ruhepuls von deiner Uhr. Im Essen-Tab zeigt „Erholung“ die letzte Nacht mit " +
                        "Tief- und REM-Schlaf und deinen Ruhepuls gegen deinen eigenen Schnitt, dazu eine Ampel mit Tipp fürs " +
                        "Training. Die Übersicht zeigt das morgens oben mit. Einmal unter Profil → „Aktivität aus Samsung Health“ " +
                        "auf „Schlaf und Puls freigeben“ tippen.",
                    varianten = setOf(DACH, "ela"), module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Der tägliche Import der Uhr läuft jetzt gegen 9 Uhr statt 5:30, damit die Nacht schon " +
                        "dabei ist. Der Rückblick zeigt Ø Schlaf und Ø Ruhepuls.",
                    varianten = setOf(DACH, "ela"), module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Barcode-Datenbank auf Stand Dezember 2026 (Open Food Facts): rund 7.300 Produkte mehr, " +
                        "jetzt knapp 322.000, und bei etwa 35.000 Produkten aktuellere Nährwerte oder Namen. McDonald's ist nicht mehr drin.",
                    module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Neues Standardsortiment mit gut 50 gängigen Supplements, Proteinen und Boostern ohne Marke " +
                        "(Vitamine, Mineralstoffe, Omega-3, Protein, Sport, Booster, Schlaf und Ruhe). Zu finden unter „Eintragen“ " +
                        "bei Supplements, beim Suchen und beim Einnahmeplan. Zu jedem Stoff stehen Höchstmengen von EFSA und BfR, " +
                        "Eisen warnt jetzt ab 40 mg am Tag.",
                    module = setOf("tracker"),
                ),
                Punkt(
                    "Sicherung: Schlägt die automatische Sicherung fehl oder läuft sie drei Tage lang nicht, zeigt die " +
                        "Übersicht oben einen roten Hinweis, der zur Sicherung führt. Bei einem Fehlschlag kommt zusätzlich eine " +
                        "Benachrichtigung, wo die App welche schicken darf.",
                ),
                Punkt(
                    "Krafttraining: Mobil-Bilder korrigiert. Bei „Knie zum Ellbogen“, „Oberkörper aufdrehen“, „Stütz mit " +
                        "Schultertippen“, „Nacken nach vorn“ und „Kobra“ knickt der Ellbogen jetzt richtig, dazu kleinere Fehler " +
                        "wie Füße oder Kopf im Boden.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Aufwärmen vor Krafttraining ist kürzer und gezielter. Am meisten bringen danach 1–2 leichte " +
                        "Sätze der ersten Übung, darauf weist der Vorschlag jetzt hin.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Der Trainingsplan setzt auf bewusst statt mehr. Er zählt die Sätze pro Muskel und Woche und " +
                        "hört auf, wenn es genug ist, statt die Zeit aufzufüllen. Dazu 2–3 Sätze je Übung, längere Pausen und bei jeder " +
                        "Übung „noch ~2 Wdh. im Tank“. Unter „Warum sieht der Plan so aus?“ steht die Begründung mit Quellen. " +
                        "Einen bestehenden Plan einmal neu bauen, damit er die neuen Regeln bekommt.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Jede Übung hat jetzt „So geht's und wozu“: Ablauf in Schritten, wofür die Übung gut ist, " +
                        "warum sie in deinem Plan so dosiert ist und was du damit schon geschafft hast.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Geht es bei den Grundübungen deines Plans etwa 3 Wochen nicht weiter, schlägt die App eine " +
                        "Entlastungswoche vor: gleiche Tage, etwa halbe Sätze, rund 10 % weniger Gewicht. Danach geht es meist wieder voran.",
                    module = setOf("krafttraining"),
                ),
            ),
        ),
        Version(
            66, "1.36.0",
            listOf(
                Punkt(
                    "Neue Seite „Einstellungen“ hinter dem Zahnrad: Profil, Sicherung, Updates, Was ist neu, Feedback und " +
                        "welche Module in der Übersicht erscheinen, alles an einer Stelle.",
                ),
                Punkt(
                    "Camper neu aufgebaut: Startseite mit Strom, kleiner Wasserwaage (groß per Knopf), Wasser und dem Koffer. " +
                        "Der Renogy-Ladebooster wird direkt per Bluetooth gelesen (Strom → Geräte suchen, Renogy-App vorher schließen). " +
                        "Der Koffer ist ein drehbares 3D-Modell, das Bett lässt sich hoch- und runterschieben. Gas und Tagebuch sind raus, " +
                        "die Checklisten stecken im Menü ⋮.",
                    module = setOf("camper"),
                ),
                Punkt("Unter der Haube auf den neuesten Stand gebracht (Android-Bibliotheken von Dezember 2026)."),
            ),
        ),
        Version(
            65, "1.35.0",
            listOf(
                Punkt(
                    "Food & Boost: Daten deiner Galaxy Watch über Samsung Health und Health Connect. Unter Profil → " +
                        "„Aktivität aus Samsung Health“ verbinden und „Im Hintergrund lesen“ erlauben, dann holt die App die " +
                        "Werte jeden Morgen von selbst ab. Alles bleibt auf dem Handy.",
                    varianten = setOf(DACH), module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Die Werte aus Samsung Health kommen jetzt jeden Morgen von selbst, wenn du unter Profil → " +
                        "„Aktivität aus Samsung Health“ das Lesen im Hintergrund erlaubst.",
                    varianten = setOf("ela"), module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Neuer Abschnitt „⌚ Uhr“ im Essen-Tab: Aktiv-, Ruhe- und Gesamtkalorien getrennt, dazu " +
                        "Schritte. Im Profil stehen die letzten 7 Tage. Krafttraining aus der App zählt nicht doppelt.",
                    varianten = setOf(DACH, "ela"), module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Die Werte der Uhr werden jetzt als Verlauf gespeichert, so sieht auch der Jahresrückblick " +
                        "deine Aktivität.",
                    varianten = setOf(DACH, "ela"), module = setOf("tracker"),
                ),
            ),
        ),
        Version(
            64, "1.34.0",
            listOf(
                Punkt(
                    "Krafttraining: Dreimal so viele Mobil-Übungen (141 statt 46), alle mit Bild, fast alle ohne Gerät. " +
                        "Dazu 21 fertige Abläufe, z. B. „Aufwärmen leise, ohne Springen“, „Schreibtisch-Pause“, „Vor dem Schlafen“ " +
                        "und „Gleichgewicht“.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Vorschläge zum Aufwärmen, Dehnen und für Stabi passen sich an das Training und das Ziel " +
                        "deines Trainingsplans an und wechseln sich ab. Gefällt einer nicht: „🔀 Mischen“.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Unter Daten → Einstellungen → „Was hab ich da?“ Band, Kettlebell oder Bank anhaken. " +
                        "Ohne Haken gibt es nur Übungen ohne Gerät, in fertigen Abläufen wird Fehlendes ersetzt.",
                    module = setOf("krafttraining"),
                ),
            ),
        ),
        Version(
            63, "1.33.0",
            listOf(
                Punkt(
                    "Food & Boost: Abend-Erinnerung. Nach dem Abendessen (zwischen 17 und 20 Uhr eingetragen) oder spätestens " +
                        "um 20:30 meldet sich die App mit dem, was heute noch offen ist: Kalorien und Protein, dazu ein Tipp, " +
                        "was noch passt. Zeiten und Schwelle unter Profil → „Abend-Erinnerung“, dort auch ausschaltbar.",
                    module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: mehr Layouts zum Teilen. Unter „📤 Als Bild teilen“ gibt es jetzt neben dem bisherigen Bild " +
                        "auch Ringe, Karte (Story), Zeile, Erfolge (erreichte Ziele des Tages) und Woche (7 Tage im Überblick).",
                    module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Mikro-Score. Ein Wert von 0 bis 100 % für Vitamine und Mineralstoffe: die 12 wichtigsten " +
                        "zählen 80 %, der Rest 20 %. Steht über der Vitamin-Liste und auf den Teilen-Bildern.",
                    module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Aufbau oder Diät. Bitte unter Profil → Ziel einstellen, ob du aufbaust („Zunehmen (Aufbau)“) " +
                        "oder Diät machst („Abnehmen (Diät)“). Im Aufbau ist das Kalorienziel ein Mindestwert, in der Diät ein " +
                        "Höchstwert. Rückblick, Erfolge und Teilen-Bilder werten danach aus.",
                    module = setOf("tracker"),
                ),
                Punkt(
                    "Krafttraining: Training als Bild teilen. Im fertigen Training „📤 Als Bild teilen“, mit Muskelkörper " +
                        "(hell = mitgearbeitet, kräftig = einmal trainiert, dunkel = doppelt), Dauer, Sätzen, Volumen und Bestleistung. " +
                        "Vier Layouts: Hell, Dunkel, Sticker, Quadrat.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Mehr Zeit im Mobil-Ablauf. Vor jeder Übung bleiben jetzt 10 Sekunden zum Einnehmen der " +
                        "Position, beim Seitenwechsel 5 Sekunden.",
                    module = setOf("krafttraining"),
                ),
            ),
        ),
        Version(
            62, "1.32.0",
            listOf(
                Punkt(
                    "Food & Boost: Aktivität aus Samsung Health. Unter Profil → „Aktivität aus Samsung Health“ verbinden, " +
                        "dann hebt Bewegung (Kalorien, Schritte) dein Kalorienziel an. Alles bleibt auf dem Handy.",
                    varianten = setOf("ela"), module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Der Ruheumsatz von Samsung Health steht neben der eigenen Rechnung, mit Empfehlung, welcher " +
                        "besser passt. Du wählst, welcher gilt. Gewicht aus Samsung Health lässt sich ins Profil übernehmen.",
                    varianten = setOf("ela"), module = setOf("tracker"),
                ),
                Punkt(
                    "Food & Boost: Neues Ziel unter Profil → Tagesziele: Zunehmen, Halten oder Abnehmen, mit einstellbarem " +
                        "Überschuss oder Defizit pro Tag. Der Rückblick sagt, wie viel zum Zunehmen noch fehlt.",
                    module = setOf("tracker"),
                ),
            ),
        ),
        Version(
            61, "1.31.0",
            listOf(
                Punkt(
                    "Krafttraining: Neuer Reiter „Mobil“ für Aufwärmen, Dehnen und Stabilisierung. Fertige Abläufe " +
                        "(z. B. Rumpf-Basis, Dehnen Beine & Rücken) oder eigene zusammenstellen, ein Haltetimer mit Ton führt " +
                        "durch jede Übung, bei „je Seite“ erst links, dann rechts. Jede Übung zeigt ihre Bewegung als kleine Animation.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Vor dem ersten Satz schlägt die App passendes Aufwärmen vor, nach dem Training passendes " +
                        "Dehnen. Einheiten und das Stabi-Wochenziel stehen im Rückblick. Reiter und Vorschläge lassen sich unter " +
                        "Daten → Einstellungen ausblenden.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Links und rechts getrennt zählen. Mit „L/R“ an einer Übung hat jeder Satz zwei Felder für die " +
                        "Wiederholungen, einseitige Übungen wie einarmiges Rudern oder Bulgarian Split Squat starten gleich so. " +
                        "Die Übungsansicht vergleicht beide Seiten und meldet, wenn eine Seite deutlich zurückliegt.",
                    module = setOf("krafttraining"),
                ),
            ),
        ),
        Version(
            60, "1.30.0",
            listOf(
                Punkt(
                    "Brennholz, Feuer: Reagierst du nicht auf die Nachlegen-Erinnerung, kommt nach 5 Minuten eine zweite. " +
                        "Kommt dann 10 Minuten lang wieder nichts, gilt das Feuer als aus und die Erinnerungen hören auf. " +
                        "Brennt es doch noch, setzt „Brennt noch“ es fort. Abschalten kannst du das unter „Zeiten“.",
                    module = setOf("brennholz"),
                ),
                Punkt(
                    "Brennholz, Feuer: Neues Nachlegeprotokoll unten im Reiter. Es zeigt nach Tagen, wann angezündet, " +
                        "nachgelegt (mit Scheiten oder Litern), erinnert und gelöscht wurde.",
                    module = setOf("brennholz"),
                ),
            ),
        ),
        Version(
            59, "1.29.0",
            listOf(
                Punkt(
                    "Krafttraining: Wenn du im Training eine Übung öffnest oder hinzufügst und zurückgehst, " +
                        "bleibst du an derselben Stelle in der Liste, statt wieder ganz oben zu landen.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Food & Boost: Tipp auf einen Nährwert (Kalorien, Eiweiß, Kohlenhydrate, Fett, Vitamine und mehr) zeigt, " +
                        "woher er kommt: jede Mahlzeit und jedes Produkt des Tages mit Menge und Anteil in Prozent, die größte Quelle zuerst.",
                    module = setOf("tracker"),
                ),
                Punkt(
                    "Krafttraining: Während ein Training läuft, bleibt der Bildschirm an. Und wenn du aus Versehen eine Übung " +
                        "oder einen Satz entfernst, holt „Rückgängig“ ihn ein paar Sekunden lang zurück.",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Krafttraining: Bei Langhantel-Übungen zeigt „🏋 Scheiben“, welche Scheiben auf jede Seite gehören, " +
                        "mit wählbarer Stange (20, 15 oder 10 kg).",
                    module = setOf("krafttraining"),
                ),
                Punkt(
                    "Food & Boost: Uhrzeit eines Eintrags direkt wählen, „Nochmal“ trägt einen Eintrag jetzt noch einmal ein, " +
                        "deine ★-Favoriten stehen als Schnellknöpfe im Essen-Tab, und 📅 springt im Kalender zu jedem Tag.",
                    module = setOf("tracker"),
                ),
                Punkt(
                    "Motorsägen und Wartung: Suchfeld, sobald die Liste länger wird.",
                    module = setOf("motorsaegen", "wartung"),
                ),
            ),
        ),
        Version(
            58, "1.28.0",
            listOf(
                Punkt(
                    "Neu für dich: Wartung & Fristen. Trag wiederkehrende Termine ein (Schornsteinfeger, Rauchmelder, " +
                        "Reifenwechsel, TÜV und mehr). Die App rechnet aus, wann es wieder fällig ist, erinnert rechtzeitig " +
                        "und merkt sich Kosten und Beleg-Fotos. Deine bisherigen Gym-Daten sind alle noch da.",
                    varianten = setOf("ela"),
                ),
            ),
        ),
        Version(
            57, "1.27.2",
            listOf(
                Punkt(
                    "Motorsägen-Import führt jetzt zusammen: Tabelle exportieren, ergänzen, wieder importieren. " +
                        "Vorhandenes wird aktualisiert statt doppelt angelegt, leere Zellen lassen den bisherigen Wert stehen.",
                    module = setOf("motorsaegen"),
                ),
            ),
        ),
        Version(
            56, "1.27.1",
            listOf(
                Punkt(
                    "Motorsägen: Sägen, Schwerter, Ketten, Ersatzteile und mehr lassen sich jetzt als CSV oder Excel-Datei exportieren und einlesen (Import ergänzt nur). " +
                        "Dazu gibt es einen Katalog des ganzen Bestands als PDF, Ketten und Schwerter kannst du duplizieren, und im Lager merkt sich die Soon™-Box, was du dir noch besorgen willst.",
                    module = setOf("motorsaegen"),
                ),
            ),
        ),
        Version(
            55, "1.27.0",
            listOf(
                Punkt("Neu: „Was ist neu“. Nach einem Update siehst du hier einmal, was sich geändert hat. Später findest du es unten in der Übersicht."),
                Punkt("Feedback geben: Unten in der Übersicht öffnet ein Knopf eine vorbereitete Mail an Bastian. Du siehst alles vor dem Absenden, die App selbst schickt nichts."),
                Punkt(
                    "Neue Unter-App Motorsägen: Timer für jeden Einsatz, Wartung nach Stunden, Tankfüllungen oder Tagen mit Erinnerung, " +
                        "offene Baustellen je Säge. Schwerter und Ketten mit Teilung, Nut und Treibgliedern, Kette wechseln mit einem Tipp, " +
                        "Schärf-Liste, Gemisch und Kettenöl, Ersatzteile und Schutzausrüstung.",
                    module = setOf("motorsaegen"),
                ),
                Punkt(
                    "Updates: Über das Zahnrad und „Updates“ wählst du einmal den Update-Ordner. Liegt dort eine neuere Version, " +
                        "zeigt die App oben „Neue Version da“ und meldet sich etwa einmal am Tag. „Installieren“ startet die Installation direkt.",
                    varianten = setOf(DACH, "gym"),
                ),
                Punkt(
                    "Updates: Über das Zahnrad und „Updates“ wählst du einmal den Update-Ordner. Liegt dort eine neuere Version, " +
                        "zeigt die App oben „Neue Version da“. Der Knopf öffnet die Datei in der Drive-App zum Installieren.",
                    varianten = setOf("schwimmen"),
                ),
                Punkt(
                    "Profil: Gewicht, Größe und Geschlecht pflegst du an einer Stelle (👤 oben in der Übersicht). Hattest du dein Gewicht " +
                        "bisher nur im Training eingetragen, übernimmt die App es jetzt ins Profil, Training und Food & Boost rechnen mit denselben Werten.",
                    module = setOf("krafttraining", "tracker"),
                ),
                Punkt(
                    "„Update-Ordner öffnen“ unter Zahnrad → „Updates“ bringt dich direkt zu Bastians Ordner in Drive.",
                    varianten = setOf("gym"),
                ),
            ),
        ),
    )

    private const val PREFS = "dach_neuigkeiten"
    private const val GESEHEN = "gesehen_version_code"

    private fun prefs(c: Context) = c.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    private fun paket(c: Context) = runCatching { c.packageManager.getPackageInfo(c.packageName, 0) }.getOrNull()

    fun variante(c: Context) = Aktualisierung.variante(c)

    /** Alle Einträge dieser Variante (für „Was ist neu“ in der Übersicht), neueste zuerst. */
    fun alle(c: Context, module: List<SubApp>): List<Version> =
        WasIstNeu.filtern(LISTE, variante(c), module.map { it.id }.toSet())

    /** Beim Start: was einmal gezeigt werden soll. Leere Liste = nichts zeigen. Merkt sich nichts, das macht [gesehen]. */
    fun beimStart(c: Context, module: List<SubApp>): List<Version> {
        val p = paket(c) ?: return emptyList()
        val prefs = prefs(c)
        val gesehen = if (prefs.contains(GESEHEN)) prefs.getLong(GESEHEN, 0) else null
        val neu = p.firstInstallTime == p.lastUpdateTime
        val r = WasIstNeu.zuZeigen(LISTE, p.longVersionCode, gesehen, neu, variante(c), module.map { it.id }.toSet())
        // Frisch installiert oder nichts Passendes: gleich als gesehen merken, damit erst das nächste Update etwas zeigt.
        if (r.isEmpty()) gesehen(c)
        return r
    }

    /** Aktuelle Version als gesehen merken. */
    fun gesehen(c: Context) {
        val code = paket(c)?.longVersionCode ?: return
        prefs(c).edit().putLong(GESEHEN, code).apply()
    }
}

/** Kleiner Knopf für die Fußzeile der Übersicht, neben „Feedback geben“. */
@Composable
fun WasIstNeuKnopf(onClick: () -> Unit) {
    TextButton(onClick = onClick) {
        Icon(Icons.Outlined.NewReleases, contentDescription = null, modifier = Modifier.size(18.dp))
        Text("Was ist neu", modifier = Modifier.padding(start = 6.dp), style = MaterialTheme.typography.labelLarge)
    }
}

/** Dialog mit den Änderungen, neueste Version zuerst. [nachUpdate] = automatisch nach einem Update geöffnet. */
@Composable
fun WasIstNeuDialog(versionen: List<Version>, nachUpdate: Boolean, onSchliessen: () -> Unit) {
    AlertDialog(
        onDismissRequest = onSchliessen,
        icon = { Icon(Icons.Outlined.NewReleases, contentDescription = null) },
        title = { Text(if (nachUpdate && versionen.isNotEmpty()) "Neu in Version ${versionen.first().name}" else "Was ist neu") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (versionen.isEmpty()) {
                    Text("Noch keine Einträge.", style = MaterialTheme.typography.bodyMedium)
                }
                versionen.forEachIndexed { i, v ->
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        if (!nachUpdate || versionen.size > 1 || i > 0) {
                            Text("Version ${v.name}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                        }
                        v.punkte.forEach { p ->
                            Row {
                                Text("•", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(end = 8.dp))
                                Text(p.text, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onSchliessen) { Text(if (nachUpdate) "Alles klar" else "Schließen") } },
    )
}
