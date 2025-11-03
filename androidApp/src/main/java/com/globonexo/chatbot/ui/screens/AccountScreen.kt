package com.globonexo.chatbot.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.globonexo.chatbot.ui.theme.*

data class AccountMenuItem(
    val icon: ImageVector,
    val title: String,
    val subtitle: String? = null,
    val showDivider: Boolean = false,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(navController: NavController) {
    val userName = "John Doe"
    val userEmail = "john.doe@email.com"
    
    // Menu sections
    val accountMenuItems = listOf(
        AccountMenuItem(
            icon = Icons.Default.Person,
            title = "My Profile",
            subtitle = "View and edit your profile",
            showDivider = false,
            onClick = { /* Navigate to profile */ }
        ),
        AccountMenuItem(
            icon = Icons.Default.Star,
            title = "Upgrade to Premium",
            subtitle = "Unlock all AI features",
            showDivider = true,
            onClick = { /* Navigate to premium */ }
        )
    )
    
    val settingsMenuItems = listOf(
        AccountMenuItem(
            icon = Icons.Default.Settings,
            title = "Settings",
            subtitle = "App preferences and customization",
            onClick = { /* Navigate to settings */ }
        ),
        AccountMenuItem(
            icon = Icons.Default.Notifications,
            title = "Notifications",
            subtitle = "Manage notification preferences",
            onClick = { /* Navigate to notifications */ }
        ),
        AccountMenuItem(
            icon = Icons.Default.Lock,
            title = "Privacy & Security",
            subtitle = "Control your privacy settings",
            onClick = { /* Navigate to privacy */ }
        ),
        AccountMenuItem(
            icon = Icons.Default.Storage,
            title = "Data & Storage",
            subtitle = "Manage chat history and storage",
            showDivider = true,
            onClick = { /* Navigate to data */ }
        )
    )
    
    val generalMenuItems = listOf(
        AccountMenuItem(
            icon = Icons.Default.Language,
            title = "Language",
            subtitle = "English",
            onClick = { /* Navigate to language */ }
        ),
        AccountMenuItem(
            icon = Icons.Default.DarkMode,
            title = "Appearance",
            subtitle = "Dark mode",
            onClick = { /* Navigate to appearance */ }
        ),
        AccountMenuItem(
            icon = Icons.Default.Help,
            title = "Help & Support",
            subtitle = "Get help and contact us",
            onClick = { /* Navigate to help */ }
        ),
        AccountMenuItem(
            icon = Icons.Default.Info,
            title = "About",
            subtitle = "Version 1.0.0",
            showDivider = true,
            onClick = { /* Navigate to about */ }
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Account",
                        color = TextWhite,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                },
                actions = {
                    IconButton(onClick = { /* More options */ }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More",
                            tint = TextWhite
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkBackground
                )
            )
        },
        containerColor = DarkBackground
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // User Profile Section
            item {
                UserProfileSection(
                    userName = userName,
                    userEmail = userEmail
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
            
            // Account Section
            item {
                SectionHeader(title = "Account")
            }
            items(accountMenuItems) { item ->
                MenuItemRow(item = item)
                if (item.showDivider) {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            
            // Settings Section
            item {
                Spacer(modifier = Modifier.height(8.dp))
                SectionHeader(title = "Settings")
            }
            items(settingsMenuItems) { item ->
                MenuItemRow(item = item)
                if (item.showDivider) {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            
            // General Section
            item {
                Spacer(modifier = Modifier.height(8.dp))
                SectionHeader(title = "General")
            }
            items(generalMenuItems) { item ->
                MenuItemRow(item = item)
                if (item.showDivider) {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            
            // Logout Button
            item {
                Spacer(modifier = Modifier.height(8.dp))
                LogoutButton()
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun UserProfileSection(
    userName: String,
    userEmail: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable { /* Edit profile */ },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = DarkCard
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Profile Picture
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(PrimaryBlue.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = userName.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString(""),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
            }
            
            // User Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = userName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = userEmail,
                    fontSize = 14.sp,
                    color = TextGray
                )
            }
            
            // Edit Icon
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Edit profile",
                tint = IconGray,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        color = TextGray,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

@Composable
fun MenuItemRow(item: AccountMenuItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable(onClick = item.onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = DarkCard
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Icon
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(DarkSurface),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.title,
                    tint = if (item.title == "Upgrade to Premium") Color(0xFFFFD700) else PrimaryBlue,
                    modifier = Modifier.size(22.dp)
                )
            }
            
            // Title and Subtitle
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = item.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextWhite
                )
                if (item.subtitle != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.subtitle,
                        fontSize = 13.sp,
                        color = TextGray
                    )
                }
            }
            
            // Arrow
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Navigate",
                tint = IconGray,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun LogoutButton() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable { /* Logout */ },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF3A1F1F)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Logout,
                contentDescription = "Logout",
                tint = Color(0xFFFF6B6B),
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Log Out",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFFF6B6B)
            )
        }
    }
}
