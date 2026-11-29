package com.aki.home

import android.app.role.RoleManager
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aki.home.ui.theme.AkiHomeTheme

class MainActivity : ComponentActivity() {
    private var isDefaultHome by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        refreshDefaultHomeState()

        setContent {
            val roleRequest = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.StartActivityForResult()
            ) {
                refreshDefaultHomeState()
            }

            AkiHomeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = AppIdentity.NAME,
                            style = MaterialTheme.typography.headlineLarge
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Your home, your way",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = if (isDefaultHome) {
                                "Aki Home is your current default home app."
                            } else {
                                "Aki Home is installed and available. Your current launcher has not been changed."
                            },
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = {
                                roleRequest.launch(defaultHomeRequestIntent())
                            },
                            enabled = !isDefaultHome
                        ) {
                            Text("Choose Aki Home as default")
                        }
                        Button(
                            onClick = { openDefaultHomeSettings() }
                        ) {
                            Text("Manage default home app")
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        refreshDefaultHomeState()
    }

    private fun refreshDefaultHomeState() {
        val roleManager = getSystemService(RoleManager::class.java)
        isDefaultHome = roleManager?.isRoleAvailable(RoleManager.ROLE_HOME) == true &&
            roleManager.isRoleHeld(RoleManager.ROLE_HOME)
    }

    private fun defaultHomeRequestIntent(): Intent {
        val roleManager = getSystemService(RoleManager::class.java)
        return if (
            roleManager?.isRoleAvailable(RoleManager.ROLE_HOME) == true &&
            !roleManager.isRoleHeld(RoleManager.ROLE_HOME)
        ) {
            roleManager.createRequestRoleIntent(RoleManager.ROLE_HOME)
        } else {
            homeSettingsIntent()
        }
    }

    private fun openDefaultHomeSettings() {
        val intent = homeSettingsIntent()
        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        } else {
            startActivity(Intent(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS))
        }
    }

    private fun homeSettingsIntent(): Intent = Intent(Settings.ACTION_HOME_SETTINGS)
}
