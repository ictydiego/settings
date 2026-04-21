package br.unasp.settings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.unasp.settings.ui.theme.SettingsTheme

/**
 * 4. Estilo: Definição do HeaderTextStyle conforme requisitos técnicos.
 */
val HeaderTextStyle = TextStyle(
    fontWeight = FontWeight.ExtraBold,
    fontSize = 28.sp
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SettingsTheme {
                // 1. Estrutura: Utilizando Scaffold para organizar a tela
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    SettingsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    // 3. Estado: Utilizando remember e mutableStateOf para reatividade
    var isConsentChecked by remember { mutableStateOf(false) }
    var isMobileDataEnabled by remember { mutableStateOf(true) }
    var textSizeFactor by remember { mutableFloatStateOf(16f) }
    
    val paymentOptions = listOf(
        stringResource(R.string.payment_credit_card),
        stringResource(R.string.payment_paypal),
        stringResource(R.string.payment_bank_transfer)
    )
    var selectedPaymentMethod by remember { mutableStateOf(paymentOptions[0]) }
    var showSignOutDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Cabeçalho da tela
        SettingsHeader(
            icon = Icons.Default.Settings,
            title = stringResource(R.string.settings_title)
        )

        // Imagem de Perfil
        SettingsImage {
            // Ação ao clicar na imagem
        }

        Divider()

        // Opção de Checkbox (Cookies)
        SettingsCheckbox(
            label = stringResource(R.string.settings_consent),
            isChecked = isConsentChecked,
            onCheckedChange = { isConsentChecked = it }
        )

        // Opção de Switch (Dados Móveis)
        SettingsSwitch(
            label = stringResource(R.string.settings_mobile_data),
            isEnabled = isMobileDataEnabled,
            onToggle = { isMobileDataEnabled = it }
        )

        // Opção de Slider (Tamanho do Texto)
        SettingsSlider(
            label = stringResource(R.string.settings_text_size),
            value = textSizeFactor,
            onValueChange = { textSizeFactor = it }
        )

        // Opção de Radio Buttons (Método de Pagamento)
        SettingsRadioButtons(
            label = stringResource(R.string.settings_payment_method),
            options = paymentOptions,
            selectedOption = selectedPaymentMethod,
            onOptionSelected = { selectedPaymentMethod = it }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Botão de Sign Out
        Button(
            onClick = { showSignOutDialog = true },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.settings_sign_out))
        }

        // Diálogo de Confirmação
        if (showSignOutDialog) {
            SettingsAlertDialog(
                onDismiss = { showSignOutDialog = false },
                onConfirm = {
                    showSignOutDialog = false
                    // Lógica para sair da conta
                }
            )
        }
    }
}

// 2. Componentes Separados e Modulares

@Composable
fun SettingsHeader(icon: ImageVector, title: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(36.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = title,
            style = HeaderTextStyle
        )
    }
}

@Composable
fun SettingsImage(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(120.dp)
            .clip(CircleShape)
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = stringResource(R.string.profile_image_description),
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun SettingsCheckbox(label: String, isChecked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!isChecked) }
    ) {
        Checkbox(checked = isChecked, onCheckedChange = onCheckedChange)
        Text(text = label, modifier = Modifier.padding(start = 8.dp))
    }
}

@Composable
fun SettingsSwitch(label: String, isEnabled: Boolean, onToggle: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label)
        Switch(checked = isEnabled, onCheckedChange = onToggle)
    }
}

@Composable
fun SettingsSlider(label: String, value: Float, onValueChange: (Float) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = "$label: ${value.toInt()}sp")
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 12f..30f,
            steps = 9
        )
    }
}

@Composable
fun SettingsRadioButtons(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOptionSelected(option) }
                    .padding(vertical = 4.dp)
            ) {
                RadioButton(
                    selected = (option == selectedOption),
                    onClick = { onOptionSelected(option) }
                )
                Text(text = option, modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}

@Composable
fun SettingsAlertDialog(onDismiss: () -> Unit, onConfirm: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.settings_sign_out_title)) },
        text = { Text(stringResource(R.string.settings_sign_out_confirm)) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(stringResource(R.string.settings_ok))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.settings_cancel))
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun SettingsPreview() {
    SettingsTheme {
        SettingsScreen()
    }
}
