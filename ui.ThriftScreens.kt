package com.example.a209532_khairunyasminnabila_drnorizal_project2.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.example.a209532_khairunyasminnabila_drnorizal_project2.data.ThriftItem
import com.example.a209532_khairunyasminnabila_drnorizal_project2.viewmodel.ThriftViewModel
import java.util.Locale

// ===== COLOR PALETTE =====
val MaroonDeep = Color(0xFF3A0D20)
val Maroon = Color(0xFF810B38)
val MaroonLight = Color(0xFFB0144F)
val MaroonBright = Color(0xFFD81B60)
val Cream = Color(0xFFFFF3E0)
val CreamBright = Color(0xFFFFFDF7)
val PeachLight = Color(0xFFFFE0B2)
val PeachMid = Color(0xFFFFCC80)
val PeachDark = Color(0xFFFFAB91)
val Gold = Color(0xFFFFD54F)
val RosePink = Color(0xFFF8BBD0)
val SoftBlue = Color(0xFFB3E5FC)
val SoftGreen = Color(0xFFC8E6C9)
val DarkText = Color(0xFF3E1F1F)
val MutedText = Color(0xFF8D6E63)

// ==========================================
// SKRIN 1: HOME SCREEN
// ==========================================
@Composable
fun HomeScreen(viewModel: ThriftViewModel, navController: NavHostController) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    val allItems by viewModel.thriftItems.collectAsState()

    val visibleItems = allItems.filter { item ->
        item.name.contains(searchQuery, ignoreCase = true) &&
                (selectedCategory == "All" || item.category == selectedCategory)
    }

    Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(MaroonDeep, Color(0xFF5A0E28), Maroon, MaroonLight, MaroonBright)))) {
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
            Column(modifier = Modifier.fillMaxWidth().padding(20.dp, 12.dp, 20.dp, 14.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("Hi, Yasmin! 👋", fontSize = 14.sp, color = Cream.copy(alpha = 0.85f))
                        Spacer(modifier = Modifier.height(3.dp))
                        Text("Let's Thrift!", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = Cream)
                    }
                    Text("A209532", fontSize = 12.sp, color = Gold, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(18.dp))
                Row(modifier = Modifier.fillMaxWidth().shadow(14.dp, RoundedCornerShape(16.dp)).clip(RoundedCornerShape(16.dp)).background(Brush.horizontalGradient(colors = listOf(CreamBright, Cream, PeachLight))).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("🔍", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Box(modifier = Modifier.weight(1f)) {
                        if (searchQuery.isEmpty()) Text("Cari baju preloved...", fontSize = 14.sp, color = MutedText)
                        BasicTextField(value = searchQuery, onValueChange = { searchQuery = it }, singleLine = true, textStyle = TextStyle(color = DarkText, fontSize = 14.sp), modifier = Modifier.fillMaxWidth())
                    }
                }
            }

            Column(modifier = Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Row(modifier = Modifier.fillMaxWidth().shadow(16.dp, RoundedCornerShape(20.dp)).clip(RoundedCornerShape(20.dp)).background(Brush.linearGradient(colors = listOf(PeachLight, PeachMid, PeachDark, Gold))).padding(18.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("🔥 MEGA SALE!", fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, color = MaroonDeep)
                        Text("Up to 50% off preloved items", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = MaroonDeep.copy(alpha = 0.8f))
                    }
                    Text("🛍️", fontSize = 28.sp)
                }

                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Categories", fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, color = Cream)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        CategoryItem("👕", "Tops", SoftBlue, selectedCategory == "Tops") { selectedCategory = if (selectedCategory == "Tops") "All" else "Tops" }
                        CategoryItem("👖", "Pants", PeachLight, selectedCategory == "Pants") { selectedCategory = if (selectedCategory == "Pants") "All" else "Pants" }
                        CategoryItem("👗", "Dress", RosePink, selectedCategory == "Dress") { selectedCategory = if (selectedCategory == "Dress") "All" else "Dress" }
                        CategoryItem("👟", "Shoes", SoftGreen, selectedCategory == "Shoes") { selectedCategory = if (selectedCategory == "Shoes") "All" else "Shoes" }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(if (selectedCategory == "All") "Featured Items" else selectedCategory, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, color = Cream)
                    visibleItems.chunked(2).forEach { rowItems ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            rowItems.forEach { item ->
                                ProductCard(item = item, isSaved = item.id in viewModel.savedItemIds, onSaveClick = { viewModel.toggleSave(item.id) }, onClick = { navController.navigate(Routes.detailRoute(item.id)) }, modifier = Modifier.weight(1f))
                            }
                            if (rowItems.size == 1) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
            BottomNavigationBar(navController, "Home")
        }
    }
}

// ==========================================
// SKRIN 2: ADD ITEM SCREEN
// ==========================================
@Composable
fun AddItemScreen(viewModel: ThriftViewModel, navController: NavHostController) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Tops") }
    var condition by remember { mutableStateOf("Like New") }
    var size by remember { mutableStateOf("") }
    var selectedEmoji by remember { mutableStateOf("👕") }

    val categories = listOf("Tops", "Pants", "Dress", "Shoes")
    val conditions = listOf("Like New", "Good", "Brand New", "Used")
    val emojis = listOf("👕", "👖", "👗", "👟")

    Column(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(MaroonDeep, Maroon, MaroonLight))).statusBarsPadding().padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("Add New Item", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Cream)
        Spacer(modifier = Modifier.height(20.dp))
        Text("Select Icon", color = Cream, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            for (emo in emojis) {
                Box(
                    modifier = Modifier.size(60.dp).clip(RoundedCornerShape(12.dp))
                        .background(if (selectedEmoji == emo) Gold else Cream)
                        .border(width = if (selectedEmoji == emo) 3.dp else 0.dp, color = if (selectedEmoji == emo) Gold else Color.Transparent, shape = RoundedCornerShape(12.dp))
                        .clickable { selectedEmoji = emo },
                    contentAlignment = Alignment.Center
                ) {
                    Text(emo, fontSize = 28.sp)
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Item Name", color = Cream, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        BasicTextField(value = name, onValueChange = { name = it }, singleLine = true, textStyle = TextStyle(color = DarkText, fontSize = 16.sp), modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Cream).padding(16.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("Price (e.g. RM25)", color = Cream, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        BasicTextField(value = price, onValueChange = { price = it }, singleLine = true, textStyle = TextStyle(color = DarkText, fontSize = 16.sp), modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Cream).padding(16.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("Category", color = Cream, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (cat in categories) {
                Box(modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(if (category == cat) Gold else Cream).clickable { category = cat }.padding(horizontal = 12.dp, vertical = 8.dp)) { Text(cat, color = DarkText, fontSize = 13.sp) }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Condition", color = Cream, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (cond in conditions) {
                Box(modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(if (condition == cond) Gold else Cream).clickable { condition = cond }.padding(horizontal = 12.dp, vertical = 8.dp)) { Text(cond, color = DarkText, fontSize = 13.sp) }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Size", color = Cream, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        BasicTextField(value = size, onValueChange = { size = it }, singleLine = true, textStyle = TextStyle(color = DarkText, fontSize = 16.sp), modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Cream).padding(16.dp))
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            if (name.isNotBlank() && price.isNotBlank() && size.isNotBlank()) {
                viewModel.addItem(0, name, price, category, condition, size)
                navController.popBackStack()
            }
        }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Gold)) {
            Text("Add Item", color = MaroonDeep, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        Spacer(modifier = Modifier.height(12.dp))
        TextButton(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) { Text("Cancel", color = Cream) }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

// ==========================================
// SKRIN 3: DETAIL SCREEN
// ==========================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    item: ThriftItem,
    onBackClick: () -> Unit,
    isSaved: Boolean,
    onSaveClick: () -> Unit,
    onDonateClick: () -> Unit
) {
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Item Details", color = Cream) },
            navigationIcon = { TextButton(onClick = onBackClick) { Text("← Back", color = Cream) } },
            actions = { IconButton(onClick = onSaveClick) { Text(if (isSaved) "♥" else "♡", color = if (isSaved) Color.Red else Cream, fontSize = 24.sp) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Maroon)
        )
    }) { padding ->
        Column(modifier = Modifier.fillMaxSize().background(Cream).padding(padding).padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier.fillMaxWidth().height(300.dp).clip(RoundedCornerShape(20.dp)).background(Brush.linearGradient(colors = listOf(Cream, PeachLight, PeachMid))),
                contentAlignment = Alignment.Center
            ) {
                Text("👕", fontSize = 120.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(item.name, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = DarkText)
            Text(item.price, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Maroon)
            Spacer(modifier = Modifier.height(16.dp))
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = CreamBright)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Condition: ${item.condition}", fontSize = 16.sp, color = DarkText)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Size: ${item.size}", fontSize = 16.sp, color = DarkText)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Category: ${item.category}", fontSize = 16.sp, color = DarkText)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onDonateClick,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Gold)
            ) { Text("Donate to Community", color = MaroonDeep, fontWeight = FontWeight.Bold) }
        }
    }
}

// ==========================================
// SKRIN 4: SAVED SCREEN
// ==========================================
@Composable
fun SavedScreen(viewModel: ThriftViewModel, navController: NavHostController) {
    val allItems by viewModel.thriftItems.collectAsState()
    val savedItems = allItems.filter { it.id in viewModel.savedItemIds }
    Column(modifier = Modifier.fillMaxSize().background(MaroonDeep).statusBarsPadding()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Saved Items", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Cream)
            Spacer(modifier = Modifier.height(20.dp))
            if (savedItems.isEmpty()) {
                Text("No saved items yet.", color = PeachLight)
            } else {
                savedItems.forEach { item ->
                    Card(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp).clickable { navController.navigate(Routes.detailRoute(item.id)) }, colors = CardDefaults.cardColors(containerColor = CreamBright)) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(50.dp).clip(RoundedCornerShape(10.dp)).background(PeachLight), contentAlignment = Alignment.Center) {
                                Text("👕", fontSize = 24.sp)
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(item.name, fontWeight = FontWeight.Bold, color = DarkText)
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        BottomNavigationBar(navController, "Saved")
    }
}

// ==========================================
// SKRIN 5: PROFILE SCREEN
// ==========================================
@Composable
fun ProfileScreen(navController: NavHostController) {
    Column(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(MaroonDeep, Maroon, MaroonLight))).statusBarsPadding()) {
        Column(modifier = Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(20.dp))
            Box(modifier = Modifier.size(100.dp).shadow(10.dp, CircleShape).clip(CircleShape).background(Brush.linearGradient(listOf(PeachLight, Gold))), contentAlignment = Alignment.Center) { Text("👩🏻‍💻", fontSize = 50.sp) }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Yasmin Nabila", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Cream)
            Text("@yasmin_thrifts", fontSize = 14.sp, color = PeachLight)
            Spacer(modifier = Modifier.height(30.dp))
            Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                ProfileMenuItem("🛍️", "My Listings", "3 items")
                ProfileMenuItem("📍", "Shipping Address", "")
                ProfileMenuItem("💳", "Payment Methods", "")
                ProfileMenuItem("⚙️", "Settings", "")
                ProfileMenuItem("❓", "Help Center", "")
            }
            Spacer(modifier = Modifier.height(30.dp))
            Button(onClick = { }, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent), border = BorderStroke(1.dp, PeachLight)) { Text("Log Out", color = PeachLight, fontWeight = FontWeight.Bold) }
            Spacer(modifier = Modifier.height(20.dp))
        }
        BottomNavigationBar(navController, "Profile")
    }
}

// ==========================================
// SKRIN 6: NEARBY THRIFT SHOPS (GPS + Overpass API)
// ==========================================
@Composable
fun ScanScreen(viewModel: ThriftViewModel, navController: NavHostController) {
    val context = LocalContext.current
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        hasPermission = granted
    }
    LaunchedEffect(Unit) {
        if (!hasPermission) permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
    }

    val nearbyShops by viewModel.nearbyShops.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val currentLocation by viewModel.currentLocation.collectAsState()

    Column(modifier = Modifier.fillMaxSize().background(MaroonDeep).statusBarsPadding().verticalScroll(rememberScrollState())) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Text("Nearby Thrift Shops 📍", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Cream)
            Spacer(modifier = Modifier.height(6.dp))
            Text("Find second-hand shops around you", fontSize = 13.sp, color = PeachLight)
            Spacer(modifier = Modifier.height(16.dp))

            if (hasPermission) {
                currentLocation?.let { loc ->
                    Text("📍 ${String.format(Locale.US, "%.4f", loc.latitude)}, ${String.format(Locale.US, "%.4f", loc.longitude)}", color = PeachLight, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Button(
                    onClick = {
                        if (hasPermission) {
                            viewModel.fetchCurrentLocation(context) { lat, lon ->
                                viewModel.findNearbyThriftShops(lat, lon)
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Gold)
                ) {
                    Text("📍 Find Nearby Thrift Shops", color = MaroonDeep, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (isLoading) {
                    CircularProgressIndicator(color = Gold, modifier = Modifier.align(Alignment.CenterHorizontally))
                } else if (nearbyShops.isEmpty()) {
                    Text("No shops found nearby. Try again or move to another area.", color = PeachLight, fontSize = 13.sp)
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(nearbyShops) { shop ->
                            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = CreamBright)) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(shop.tags?.name ?: "Unnamed Thrift Shop", fontWeight = FontWeight.Bold, color = DarkText)
                                    shop.tags?.street?.let { Text("📍 $it", color = MutedText, fontSize = 12.sp) }
                                    shop.tags?.city?.let { Text(it, color = MutedText, fontSize = 12.sp) }
                                    shop.tags?.opening_hours?.let { Text("🕒 $it", color = MutedText, fontSize = 11.sp) }
                                    shop.lat?.let { lat ->
                                        shop.lon?.let { lon ->
                                            Text("Lat: $lat, Lon: $lon", color = MutedText, fontSize = 11.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Text("Location permission required", color = Cream)
            }
        }
        BottomNavigationBar(navController, "Scan")
    }
}

// ==========================================
// SKRIN 7: COMMUNITY SCREEN (Firestore)
// ==========================================
@Composable
fun CommunityScreen(viewModel: ThriftViewModel, navController: NavHostController) {
    val communityItems by viewModel.communityItems.collectAsState()
    Column(modifier = Modifier.fillMaxSize().background(MaroonDeep).statusBarsPadding()) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Text("Community Thrift Bank", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Cream)
            Spacer(modifier = Modifier.height(16.dp))
            if (communityItems.isEmpty()) {
                Text("No donated items yet.", color = PeachLight)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(communityItems) { item ->
                        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = CreamBright)) {
                            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(50.dp).clip(RoundedCornerShape(10.dp)).background(PeachLight), contentAlignment = Alignment.Center) {
                                    Text("👕", fontSize = 24.sp)
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text(item.name, fontWeight = FontWeight.Bold, color = DarkText)
                                    Text("${item.price} · ${item.condition}", fontSize = 12.sp, color = MutedText)
                                }
                            }
                        }
                    }
                }
            }
        }
        BottomNavigationBar(navController, "Community")
    }
}

// ==========================================
// COMPONENTS
// ==========================================
@Composable
fun ProfileMenuItem(icon: String, title: String, subtitle: String) {
    Row(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(CreamBright).clickable { }.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(icon, fontSize = 24.sp)
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
            if (subtitle.isNotEmpty()) Text(subtitle, fontSize = 12.sp, color = MutedText)
        }
        Text(">", color = MutedText, fontSize = 18.sp)
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController, currentScreen: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp, 10.dp, 16.dp, 8.dp).shadow(18.dp, RoundedCornerShape(24.dp)).clip(RoundedCornerShape(24.dp)).background(Brush.verticalGradient(colors = listOf(CreamBright, Cream, PeachLight))).border(2.dp, Gold.copy(alpha = 0.5f), RoundedCornerShape(24.dp)).padding(horizontal = 4.dp, vertical = 12.dp), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
        NavItem("⌂", "Home", currentScreen == "Home") { navController.navigate(Routes.HOME) { popUpTo(Routes.HOME) { inclusive = true } } }
        NavItem("♡", "Saved", currentScreen == "Saved") { navController.navigate(Routes.SAVED) }
        NavItem("＋", "Sell", false) { navController.navigate(Routes.ADD_ITEM) }
        NavItem("📍", "Nearby", currentScreen == "Scan") { navController.navigate(Routes.SCAN) }
        NavItem("🌍", "Community", currentScreen == "Community") { navController.navigate(Routes.COMMUNITY) }
        NavItem("♙", "Me", currentScreen == "Profile") { navController.navigate(Routes.PROFILE) }
    }
}

@Composable
fun CategoryItem(icon: String, label: String, bgColor: Color, isSelected: Boolean = false, onClick: () -> Unit = {}) {
    Column(modifier = Modifier.clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick).padding(4.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(modifier = Modifier.size(62.dp).shadow(if (isSelected) 14.dp else 8.dp, CircleShape).clip(CircleShape).background(Brush.radialGradient(colors = if (isSelected) listOf(CreamBright, PeachLight) else listOf(bgColor, bgColor.copy(alpha = 0.7f)))).border(if (isSelected) 3.dp else 1.5.dp, if (isSelected) Gold else Cream.copy(alpha = 0.3f), CircleShape), contentAlignment = Alignment.Center) { Text(icon, fontSize = 28.sp) }
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.SemiBold, color = if (isSelected) Gold else Cream)
    }
}

@Composable
fun ProductCard(item: ThriftItem, isSaved: Boolean, onSaveClick: () -> Unit, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier.shadow(14.dp, RoundedCornerShape(20.dp)).clip(RoundedCornerShape(20.dp)).background(Brush.verticalGradient(colors = listOf(CreamBright, Cream, PeachLight))).border(1.5.dp, Gold.copy(alpha = 0.4f), RoundedCornerShape(20.dp)).clickable { onClick() }.padding(10.dp)) {
        Box(modifier = Modifier.fillMaxWidth().height(110.dp).clip(RoundedCornerShape(14.dp)).background(Brush.linearGradient(colors = listOf(Cream, PeachLight, PeachMid))), contentAlignment = Alignment.Center) {
            Text("👕", fontSize = 46.sp)
            Box(modifier = Modifier.align(Alignment.TopEnd).padding(6.dp).size(32.dp).shadow(5.dp, CircleShape).clip(CircleShape).background(Brush.radialGradient(colors = listOf(CreamBright, PeachLight))).border(1.dp, Gold.copy(alpha = 0.4f), CircleShape).clickable { onSaveClick() }, contentAlignment = Alignment.Center) {
                Text(if (isSaved) "♥" else "♡", color = if (isSaved) Color(0xFFE91E63) else Maroon, fontSize = 19.sp)
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(item.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText, maxLines = 1)
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.shadow(4.dp, RoundedCornerShape(8.dp)).clip(RoundedCornerShape(8.dp)).background(Brush.horizontalGradient(colors = listOf(Maroon, MaroonLight, MaroonBright))).padding(horizontal = 9.dp, vertical = 5.dp)) { Text(item.price, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = CreamBright) }
        }
    }
}

@Composable
fun NavItem(icon: String, label: String, isActive: Boolean, onClick: () -> Unit = {}) {
    Column(modifier = Modifier.clip(RoundedCornerShape(14.dp)).clickable(onClick = onClick).padding(horizontal = 8.dp, vertical = 3.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(modifier = Modifier.size(38.dp).clip(CircleShape).background(if (isActive) Brush.radialGradient(colors = listOf(Maroon, MaroonBright)) else Brush.radialGradient(colors = listOf(Color.Transparent, Color.Transparent))), contentAlignment = Alignment.Center) { Text(icon, fontSize = 20.sp, color = if (isActive) CreamBright else MutedText) }
        Spacer(modifier = Modifier.height(2.dp))
        Text(label, fontSize = 10.sp, color = if (isActive) Maroon else MutedText, fontWeight = if (isActive) FontWeight.ExtraBold else FontWeight.Medium)
    }
}