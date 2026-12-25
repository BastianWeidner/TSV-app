package de.dachapp.module

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SicherungswarnungTest {
    private val tag = 24 * 3_600_000L
    private val jetzt = 100 * tag

    @Test
    fun ausGibtNichts() {
        assertNull(Sicherungswarnung.hinweis(false, false, 0, false, jetzt))
    }

    @Test
    fun ohneZiel() {
        assertEquals("Sicherung: kein Ziel gewählt", Sicherungswarnung.hinweis(true, false, 0, true, jetzt))
    }

    @Test
    fun fehlschlag() {
        assertEquals("Sicherung fehlgeschlagen", Sicherungswarnung.hinweis(true, true, jetzt - tag, false, jetzt))
    }

    @Test
    fun frischGelaufen() {
        assertNull(Sicherungswarnung.hinweis(true, true, jetzt - tag, true, jetzt))
    }

    @Test
    fun zuLangeNichtGelaufen() {
        assertEquals("Sicherung seit 4 Tagen nicht gelaufen", Sicherungswarnung.hinweis(true, true, jetzt - 4 * tag, true, jetzt))
    }

    @Test
    fun frischEingerichtetMeldetNicht() {
        assertNull(Sicherungswarnung.hinweis(true, true, 0, true, jetzt, seit = jetzt - tag))
        assertNull(Sicherungswarnung.hinweis(true, true, jetzt - 10 * tag, true, jetzt, seit = jetzt - tag))
        assertEquals("Sicherung seit 3 Tagen nicht gelaufen", Sicherungswarnung.hinweis(true, true, 0, true, jetzt, seit = jetzt - 3 * tag))
    }

    @Test
    fun meldenHoechstensTaeglich() {
        assertTrue(Sicherungswarnung.melden(okVorher = true, gemeldetZuletzt = jetzt - 1000, jetzt = jetzt))
        assertFalse(Sicherungswarnung.melden(okVorher = false, gemeldetZuletzt = jetzt - 1000, jetzt = jetzt))
        assertTrue(Sicherungswarnung.melden(okVorher = false, gemeldetZuletzt = jetzt - tag, jetzt = jetzt))
    }
}
