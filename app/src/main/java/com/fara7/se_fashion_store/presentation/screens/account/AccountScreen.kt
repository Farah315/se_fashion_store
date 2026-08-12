package com.fara7.se_fashion_store.presentation.screens.account

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.AccountViewModel

@Composable
fun AccountScreen(
    viewModel:  AccountViewModel,
    onLogout:   () -> Unit,
    onMyOrders: () -> Unit
) {
    val user = viewModel.currentUser

    LazyColumn(Modifier.fillMaxSize().background(Color.White)) {
        item { FashionTopBar("Account") }

        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    "Personal Information",
                    fontWeight = FontWeight.SemiBold,
                    fontSize   = 15.sp,
                    modifier   = Modifier.padding(top = 20.dp)
                )

                Surface(
                    color    = SurfaceColor,
                    shape    = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                ) {
                    Column {
                        InfoRow("Name :", user?.fullName ?: "Guest")
                        HorizontalDivider(color = DividerColor, modifier = Modifier.padding(horizontal = 12.dp))
                        InfoRow("E-mail :", user?.email ?: "")
                        HorizontalDivider(color = DividerColor, modifier = Modifier.padding(horizontal = 12.dp))
                        InfoRow("Number :", user?.phone ?: "")
                    }
                }
            }
        }

        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    "My addresses",
                    fontWeight = FontWeight.SemiBold,
                    fontSize   = 15.sp,
                    modifier   = Modifier.padding(top = 20.dp, bottom = 10.dp)
                )

                user?.addresses?.forEach { address ->
                    Surface(
                        color    = SurfaceColor,
                        shape    = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                    ) {
                        Row(
                            modifier          = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.LocationOn, null, tint = Primary, modifier = Modifier.size(18.dp))
                            Text(
                                address.fullAddress,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 8.dp),
                                fontSize = 14.sp
                            )
                            Icon(Icons.Default.Delete, null, tint = ErrorColor, modifier = Modifier.size(18.dp))
                        }
                    }
                }

                Row(
                    modifier          = Modifier
                        .fillMaxWidth()
                        .border(1.dp, DividerColor, RoundedCornerShape(10.dp))
                        .clickable { }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Add, null, tint = Primary, modifier = Modifier.size(18.dp))
                    Text("Add new address", fontSize = 14.sp, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }

        item { Spacer(Modifier.height(16.dp)) }

        item {
            Surface(
                color    = SurfaceColor,
                shape    = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clickable { onMyOrders() }
            ) {
                Row(
                    modifier          = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("My orders", modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
                    Icon(Icons.Default.ChevronRight, null, tint = TextSecondary)
                }
            }
        }

        item { Spacer(Modifier.height(12.dp)) }

        item {
            Surface(
                color    = SurfaceColor,
                shape    = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Row(
                    modifier          = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Language", modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
                    Surface(color = Primary, shape = RoundedCornerShape(6.dp)) {
                        Text(
                            "English",
                            color    = Color.White,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text("عربي", color = TextSecondary, fontSize = 12.sp, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }

        item { Spacer(Modifier.height(16.dp)) }

        item {
            Row(
                modifier              = Modifier.fillMaxWidth().padding(horizontal= 16.dp).padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick  = { viewModel.logout(); onLogout() },
                    colors   = ButtonDefaults.textButtonColors(contentColor = ErrorColor)
                ) {
                    Icon(Icons.Default.Logout, null, modifier = Modifier.size(18.dp))
                    Text("Log out", modifier = Modifier.padding(start = 6.dp))
                }
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
        Text(label, color = TextSecondary, modifier = Modifier.width(72.dp), fontSize = 14.sp)
        Text(value, color = TextPrimary, fontWeight = FontWeight.Medium, fontSize = 14.sp)
    }
}
