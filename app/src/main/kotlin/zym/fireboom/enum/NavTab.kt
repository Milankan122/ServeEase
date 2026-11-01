package zym.fireboom.enum

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewParameterProvider

enum class NavTab(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("Home", Icons.Filled.Home, Icons.Outlined.Home),
    PROFILE("Profile", Icons.Filled.Person, Icons.Outlined.Person),
    SETTINGS("Settings", Icons.Filled.Settings, Icons.Outlined.Settings)
}

class NavTabProvider : PreviewParameterProvider<NavTab> {
    override val values: Sequence<NavTab> = sequenceOf(
        NavTab.HOME,
        NavTab.PROFILE,
        NavTab.SETTINGS
    )
}