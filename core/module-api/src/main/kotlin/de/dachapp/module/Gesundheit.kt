package de.dachapp.module

import android.content.Context
import android.content.Intent
import java.time.LocalDate

/**
 * Gesundheitsdaten des Handys (Health Connect, gespeist z. B. von Samsung Health), nur lesend und ohne Internet.
 * Die Varianten „ela“ und (seit 1.35.0) „alle“ setzen [quelle] beim Start des Prozesses (Modul core/gesundheit,
 * auch wenn nur ein Wecker die App weckt); in „gym“ und „schwimmen“ bleibt sie null, und die Unter-Apps zeigen nichts davon.
 */
object Gesundheit {
    @Volatile var quelle: Gesundheitsquelle? = null
}

interface Gesundheitsquelle {
    enum class Status { NICHT_VERFUEGBAR, UPDATE_NOETIG, BEREIT }

    /** Anzeigename, z. B. „Health Connect“. */
    val name: String

    fun status(context: Context): Status

    /** Intent für die Freigabe-Abfrage (mit startActivityForResult starten, danach [erlaubt] neu lesen). */
    fun erlaubnisIntent(context: Context): Intent

    /** Intent, der Health Connect öffnet bzw. installiert/aktualisiert. */
    fun oeffnenIntent(context: Context): Intent

    /** Freigegebene Datenarten (Teilmenge von [Datenart]). */
    suspend fun erlaubt(context: Context): Set<Datenart>

    /** Ein Eintrag je Tag von [von] bis einschließlich [bis] (Gerätezeitzone), nur mit freigegebenen Daten. */
    suspend fun tage(context: Context, von: LocalDate, bis: LocalDate): List<Gesundheitstag>

    /** Zuletzt gespeicherter Ruheumsatz in kcal pro Tag (z. B. aus der Körperanalyse der Uhr). */
    suspend fun ruheumsatz(context: Context): Messwert?

    /** Zuletzt gespeichertes Körpergewicht in kg. */
    suspend fun gewicht(context: Context): Messwert?

    enum class Hintergrund { NICHT_MOEGLICH, NICHT_ERLAUBT, ERLAUBT }

    /**
     * Darf die App ohne geöffnetes Fenster lesen (täglicher Import per Wecker)? NICHT_MOEGLICH: Health Connect auf
     * diesem Handy kennt das noch nicht, dann wird nur beim Öffnen gelesen.
     */
    suspend fun hintergrund(context: Context): Hintergrund = Hintergrund.NICHT_MOEGLICH
}

/** SCHLAF, RUHEPULS und PULS seit 1.37.0 (Erholung von der Uhr); PULS nur für den Ruhepuls im Schlaf als Ersatz. */
enum class Datenart { AKTIVE_KALORIEN, GESAMTE_KALORIEN, RUHEUMSATZ, SCHRITTE, GEWICHT, SCHLAF, RUHEPULS, PULS }

/**
 * Tageswerte; null = nicht freigegeben oder nichts gespeichert. [schlaf]: die längste Schlafphase, die an diesem Tag
 * endet (also die Nacht davor). [ruhepuls]: Ruhepuls der Uhr, sonst ([ruhepulsAusSchlaf]) aus dem Puls in dieser Nacht.
 */
data class Gesundheitstag(
    val datum: LocalDate,
    val aktivKcal: Double? = null,
    val gesamtKcal: Double? = null,
    val schritte: Long? = null,
    val schlaf: Schlafphase? = null,
    val ruhepuls: Double? = null,
    val ruhepulsAusSchlaf: Boolean = false,
)

/**
 * Eine Nacht: Zeiten in ms, Minuten geschlafen (ohne Wachphasen) und, wenn die Uhr Schlafstadien liefert, Minuten je
 * Stadium (sonst null).
 */
data class Schlafphase(
    val von: Long,
    val bis: Long,
    val schlafMin: Int,
    val tiefMin: Int? = null,
    val remMin: Int? = null,
    val leichtMin: Int? = null,
    val wachMin: Int? = null,
)

/** Messwert mit Zeitpunkt in ms. */
data class Messwert(val wert: Double, val zeit: Long)
