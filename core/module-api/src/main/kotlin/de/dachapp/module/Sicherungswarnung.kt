package de.dachapp.module

/**
 * Wann die Übersicht vor der automatischen Sicherung warnt (seit 1.37.0, Wunsch Bastian 2026-12-25): sonst fiel ein
 * Fehlschlag nur auf, wenn man die Sicherungsseite öffnete. Reine Logik ohne Android, damit sie testbar ist.
 */
object Sicherungswarnung {
    /** Ab so vielen Tagen ohne Lauf gilt die automatische Sicherung als hängengeblieben (Job läuft etwa täglich). */
    const val TAGE = 3
    private const val TAG_MS = 24 * 3_600_000L

    /**
     * Kurzer Hinweis für die Heute-Zeile, oder null, wenn alles passt bzw. die automatische Sicherung aus ist.
     * [seit]: wann die automatische Sicherung eingeschaltet bzw. das Ziel gesetzt wurde (0 = unbekannt); so meldet
     * eine frisch eingerichtete Sicherung nicht gleich „nicht gelaufen“.
     */
    fun hinweis(
        automatisch: Boolean, hatZiel: Boolean, letzteZeit: Long, letzteOk: Boolean, jetzt: Long, seit: Long = 0L,
    ): String? {
        if (!automatisch) return null
        if (!hatZiel) return "Sicherung: kein Ziel gewählt"
        if (letzteZeit > 0 && !letzteOk) return "Sicherung fehlgeschlagen"
        val bezug = maxOf(letzteZeit, seit)
        if (bezug <= 0) return null
        val tage = ((jetzt - bezug) / TAG_MS).toInt()
        return if (tage >= TAGE) "Sicherung seit $tage Tagen nicht gelaufen" else null
    }

    /**
     * Soll ein Fehlschlag per Benachrichtigung gemeldet werden? Ja beim ersten Fehlschlag nach einem Erfolg, sonst
     * höchstens einmal am Tag (der Job wiederholt einen Fehlschlag mehrmals mit Pause).
     */
    fun melden(okVorher: Boolean, gemeldetZuletzt: Long, jetzt: Long): Boolean =
        okVorher || jetzt - gemeldetZuletzt >= TAG_MS
}
