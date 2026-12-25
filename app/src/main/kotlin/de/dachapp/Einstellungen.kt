package de.dachapp

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Backup
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.NewReleases
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.SystemUpdate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import de.dachapp.module.Abschnitt
import de.dachapp.module.FormPage
import de.dachapp.module.SubApp

/**
 * Einstellungsseite der Übersicht (seit 1.36.0, Wunsch Bastian 2026-12-25): alles, was vorher verstreut war
 * (Zahnrad-Dialog mit versteckten „Updates“, eigene Knöpfe für Profil und Sicherung, „Was ist neu“ und Feedback
 * in der Fußzeile), an einer Stelle.
 */
@Composable
fun EinstellungenScreen(
    modules: List<SubApp>,
    onBack: () -> Unit,
    onProfil: (() -> Unit)?,
    onSicherung: () -> Unit,
) {
    val context = LocalContext.current
    val speicher = remember(context) { Ausgeblendet(context.applicationContext) }
    var ausgeblendet by remember { mutableStateOf(speicher.laden()) }
    var updateDialog by rememberSaveable { mutableStateOf(false) }
    var neuigkeiten by remember { mutableStateOf<List<de.dachapp.module.WasIstNeu.Version>?>(null) }
    var feedback by rememberSaveable { mutableStateOf(false) }
    BackHandler(onBack = onBack)

    FormPage(title = "Einstellungen", onBack = onBack) {
        Abschnitt("App") {
            if (onProfil != null) Eintrag(Icons.Outlined.Person, "Profil", "Körperdaten für Food & Boost und Krafttraining", onProfil)
            Eintrag(Icons.Outlined.Backup, "Sicherung", "Alle Daten sichern und zurückholen, automatisch oder von Hand", onSicherung)
            Eintrag(Icons.Outlined.SystemUpdate, "Updates", "Update-Ordner, täglich nachsehen, installierte Version") { updateDialog = true }
            Eintrag(Icons.Outlined.NewReleases, "Was ist neu", "Änderungen der letzten Versionen") {
                neuigkeiten = Neuigkeiten.alle(context, modules)
            }
            Eintrag(Icons.Outlined.Email, "Feedback geben", "Öffnet eine vorbereitete Mail") { feedback = true }
        }
        Abschnitt("Module in der Übersicht") {
            Text(
                "Ausgeblendete Module verschwinden nur aus der Übersicht, ihre Daten bleiben erhalten.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            modules.forEach { module ->
                val an = module.id !in ausgeblendet
                val umschalten = {
                    ausgeblendet = if (an) ausgeblendet + module.id else ausgeblendet - module.id
                    speicher.speichern(ausgeblendet)
                }
                Row(
                    Modifier.fillMaxWidth().heightIn(min = 56.dp).clickable(role = Role.Switch, onClick = umschalten),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ModulSymbol(ModulInfos.zu(module), groesse = 40.dp)
                    Text(module.title, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f).padding(horizontal = 12.dp))
                    Switch(checked = an, onCheckedChange = { umschalten() })
                }
            }
        }
        Text(
            listOfNotNull(stringResource(R.string.app_name), appVersion(context)?.let { "Version $it" }, "by BW").joinToString(" · "),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.align(Alignment.CenterHorizontally),
        )
    }

    // Einen Fund zeigt die Übersicht ohnehin beim Zurückkehren (Aktualisierung.beimStart), hier nichts weiterreichen.
    if (updateDialog) UpdateDialog(onFund = {}, onSchliessen = { updateDialog = false })
    neuigkeiten?.let { liste -> WasIstNeuDialog(liste, nachUpdate = false) { neuigkeiten = null } }
    if (feedback) FeedbackDialog(stringResource(R.string.app_name), appVersion(context), modules) { feedback = false }
}

@Composable
private fun Eintrag(icon: ImageVector, titel: String, text: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 56.dp).clickable(role = Role.Button, onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Column(Modifier.weight(1f).padding(horizontal = 16.dp)) {
            Text(titel, style = MaterialTheme.typography.bodyLarge)
            Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
