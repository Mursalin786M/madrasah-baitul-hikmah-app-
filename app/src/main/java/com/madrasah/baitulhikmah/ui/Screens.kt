package com.madrasah.baitulhikmah.ui

import android.graphics.Bitmap
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.madrasah.baitulhikmah.BuildConfig
import com.madrasah.baitulhikmah.R
import com.madrasah.baitulhikmah.data.*
import com.madrasah.baitulhikmah.util.DeviceTools
import com.madrasah.baitulhikmah.util.RemoteConfigHelper
import com.madrasah.baitulhikmah.util.RemoteState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val EmeraldDark = Color(0xFF064E3B)
private val EmeraldMain = Color(0xFF065F46)
private val AmberGold = Color(0xFFD97706)
private val GreenWa = Color(0xFF16A34A)

@Composable
fun AssetImage(
    fileName: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    val bitmap: Bitmap? = remember(fileName) { DeviceTools.loadAssetBitmap(context, fileName) }
    if (bitmap != null) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = contentScale
        )
    } else {
        Box(modifier = modifier.background(Color(0xFFE2E8F0)))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MadrasahAppRoot() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    var showSplash by remember { mutableStateOf(true) }
    var currentLang by remember { mutableStateOf(AppLang.BN) }
    var selectedTab by remember { mutableStateOf(0) }
    var remoteState by remember { mutableStateOf(RemoteState()) }

    var activeReaderPdf by remember { mutableStateOf<PdfItem?>(null) }
    var activeLightboxImg by remember { mutableStateOf<String?>(null) }
    var showSecretPinDialog by remember { mutableStateOf(false) }
    var showSecretMenuDialog by remember { mutableStateOf(false) }
    var showAboutDevDialog by remember { mutableStateOf(false) }
    var showUpdateDialog by remember { mutableStateOf(false) }
    var showLangMenu by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        RemoteConfigHelper.fetchConfig(context) { state ->
            remoteState = state
        }
        delay(2500)
        showSplash = false
    }

    val s = AppData.strings(currentLang)
    val layoutDir = if (currentLang.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDir) {
        Box(modifier = Modifier.fillMaxSize()) {
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet(modifier = Modifier.width(290.dp)) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(EmeraldDark)
                                .padding(20.dp)
                        ) {
                            Image(
                                painter = painterResource(R.drawable.mbh_logo),
                                contentDescription = "Logo",
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, Color(0xFFFBBF24), CircleShape),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(s.madrasahName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(s.madrasahSub, color = Color(0xFFA7F3D0), fontSize = 12.sp)
                        }
                        Spacer(Modifier.height(8.dp))
                        NavigationDrawerItem(
                            label = { Text("Replay Splash Animation") },
                            selected = false,
                            icon = { Icon(Icons.Default.AutoAwesome, null, tint = AmberGold) },
                            onClick = {
                                scope.launch {
                                    drawerState.close()
                                    showSplash = true
                                    delay(2500)
                                    showSplash = false
                                }
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("Check App Update (Remote Config)") },
                            selected = false,
                            icon = { Icon(Icons.Default.Refresh, null, tint = EmeraldMain) },
                            onClick = {
                                scope.launch { drawerState.close() }
                                RemoteConfigHelper.fetchConfig(context) { remoteState = it }
                                showUpdateDialog = true
                            }
                        )
                        NavigationDrawerItem(
                            label = { Text("About Developer (${AppData.DEVELOPER_NAME})") },
                            selected = false,
                            icon = { Icon(Icons.Default.VerifiedUser, null, tint = EmeraldMain) },
                            onClick = {
                                scope.launch { drawerState.close() }
                                showAboutDevDialog = true
                            }
                        )
                        Spacer(Modifier.weight(1f))
                        HorizontalDivider()
                        NavigationDrawerItem(
                            label = { Text("Urgent Gadgets (Secret)", fontWeight = FontWeight.SemiBold) },
                            selected = false,
                            icon = { Icon(Icons.Default.Lock, null, tint = AmberGold) },
                            onClick = {
                                scope.launch { drawerState.close() }
                                showSecretPinDialog = true
                            }
                        )
                        Text(
                            "Developed by ${AppData.DEVELOPER_NAME} • v${BuildConfig.VERSION_NAME}",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            ) {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = EmeraldDark,
                                titleContentColor = Color.White,
                                navigationIconContentColor = Color.White
                            ),
                            navigationIcon = {
                                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                    Icon(Icons.Default.Menu, contentDescription = "Menu")
                                }
                            },
                            title = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(R.drawable.mbh_logo),
                                        contentDescription = "Logo",
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .border(1.dp, Color(0xFFFBBF24), CircleShape),
                                        contentScale = ContentScale.Crop
                                    )
                                    Spacer(Modifier.width(10.dp))
                                    Column {
                                        Text(s.madrasahName, fontSize = 15.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        Text(s.madrasahSub, fontSize = 11.sp, color = Color(0xFFA7F3D0), maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                }
                            },
                            actions = {
                                Box {
                                    TextButton(onClick = { showLangMenu = true }) {
                                        Text(currentLang.displayName, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                                        Icon(Icons.Default.ArrowDropDown, null, tint = Color.White)
                                    }
                                    DropdownMenu(expanded = showLangMenu, onDismissRequest = { showLangMenu = false }) {
                                        AppLang.entries.forEach { lang ->
                                            DropdownMenuItem(
                                                text = { Text(lang.displayName) },
                                                onClick = {
                                                    currentLang = lang
                                                    showLangMenu = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        )
                    },
                    bottomBar = {
                        NavigationBar(containerColor = Color.White) {
                            val navItems = listOf(
                                Triple(0, s.navHome, Icons.Default.Home),
                                Triple(1, s.navFeed, Icons.Default.Newspaper),
                                Triple(2, s.navAdmission, Icons.Default.School),
                                Triple(3, s.navKitab, Icons.Default.MenuBook),
                                Triple(4, s.navMore, Icons.Default.GridView)
                            )
                            navItems.forEach { (idx, label, icon) ->
                                NavigationBarItem(
                                    selected = selectedTab == idx,
                                    onClick = { selectedTab = idx },
                                    icon = { Icon(icon, contentDescription = label) },
                                    label = { Text(label, fontSize = 10.sp, maxLines = 1) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = EmeraldMain,
                                        selectedTextColor = EmeraldMain,
                                        indicatorColor = Color(0xFFD1FAE5)
                                    )
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                        when (selectedTab) {
                            0 -> HomeTab(
                                strings = s,
                                liveNotice = remoteState.liveNotice.ifBlank { s.defaultNotice },
                                onNavigateTab = { selectedTab = it },
                                onOpenLightbox = { activeLightboxImg = it }
                            )
                            1 -> FeedTab(
                                strings = s,
                                onOpenFatwa = { activeReaderPdf = AppData.fatwaMiras },
                                onOpenLightbox = { activeLightboxImg = it }
                            )
                            2 -> AdmissionTab(
                                strings = s,
                                onOpenLightbox = { activeLightboxImg = it }
                            )
                            3 -> KitabTab(
                                strings = s,
                                onOpenPdf = { activeReaderPdf = it }
                            )
                            4 -> MoreTab(
                                onOpenResult = { activeReaderPdf = AppData.examResult2026 },
                                onOpenLightbox = { activeLightboxImg = it },
                                onOpenSecret = { showSecretPinDialog = true }
                            )
                        }
                    }
                }
            }

            // SPLASH SCREEN OVERLAY (ONLY HD LOGO + DEVELOPED BY MUFTI MURSALIN)
            AnimatedVisibility(
                visible = showSplash,
                exit = fadeOut(animationSpec = tween(450))
            ) {
                SplashOverlay(onSkip = { showSplash = false })
            }
        }

        // MULTI-PAGE READER DIALOG
        activeReaderPdf?.let { pdf ->
            MultiPageReaderDialog(pdf = pdf, onDismiss = { activeReaderPdf = null })
        }

        // LIGHTBOX IMAGE DIALOG
        activeLightboxImg?.let { imgName ->
            Dialog(onDismissRequest = { activeLightboxImg = null }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
                Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.94f)), contentAlignment = Alignment.Center) {
                    AssetImage(imgName, "Full Preview", Modifier.fillMaxWidth().padding(12.dp), ContentScale.Fit)
                    IconButton(
                        onClick = { activeLightboxImg = null },
                        modifier = Modifier.align(Alignment.TopEnd).padding(16.dp).background(Color.White.copy(alpha = 0.2f), CircleShape)
                    ) {
                        Icon(Icons.Default.Close, "Close", tint = Color.White)
                    }
                }
            }
        }

        // SECRET PASSWORD DIALOG (743251)
        if (showSecretPinDialog) {
            var pinInput by remember { mutableStateOf("") }
            var pinError by remember { mutableStateOf(false) }
            AlertDialog(
                onDismissRequest = { showSecretPinDialog = false },
                title = { Text("Urgent Gadgets (Secret)", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
                text = {
                    Column {
                        Text("এই সেকশনটি খুলতে পাসওয়ার্ড দিন:", fontSize = 13.sp)
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = pinInput,
                            onValueChange = { pinInput = it; pinError = false },
                            label = { Text("Password") },
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            singleLine = true,
                            isError = pinError
                        )
                        if (pinError) {
                            Text("ভুল পাসওয়ার্ড! সঠিক পাসওয়ার্ড দিন।", color = Color.Red, fontSize = 11.sp)
                        }
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        if (pinInput.trim() == AppData.SECRET_PIN) {
                            showSecretPinDialog = false
                            showSecretMenuDialog = true
                        } else {
                            pinError = true
                        }
                    }) { Text("Unlock") }
                },
                dismissButton = {
                    TextButton(onClick = { showSecretPinDialog = false }) { Text("Cancel") }
                }
            )
        }

        // UNLOCKED SECRET TOOLS (DIRECT 4G/5G & REAL OOKLA SPEEDTEST)
        if (showSecretMenuDialog) {
            AlertDialog(
                onDismissRequest = { showSecretMenuDialog = false },
                title = { Text("Urgent Gadgets", fontWeight = FontWeight.Bold) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFECFDF5))) {
                            Column(Modifier.padding(12.dp)) {
                                Text("১. 4G / 5G Network Switcher", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text("সরাসরি ফোনের Phone Information / Network সেটিংস ওপেন হবে।", fontSize = 11.sp, color = Color.DarkGray)
                                Spacer(Modifier.height(6.dp))
                                Button(
                                    onClick = { DeviceTools.open4g5gPhoneInfo(context) },
                                    modifier = Modifier.fillMaxWidth()
                                ) { Text("Open 4G/5G Settings", fontSize = 12.sp) }
                            }
                        }
                        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF))) {
                            Column(Modifier.padding(12.dp)) {
                                Text("২. Real Ookla Speedtest", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text("আসল Ookla Speedtest সরাসরি ওপেন হবে।", fontSize = 11.sp, color = Color.DarkGray)
                                Spacer(Modifier.height(6.dp))
                                Button(
                                    onClick = { DeviceTools.openRealOoklaSpeedtest(context) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1D4ED8)),
                                    modifier = Modifier.fillMaxWidth()
                                ) { Text("Open Ookla Speedtest", fontSize = 12.sp) }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showSecretMenuDialog = false }) { Text("Close") }
                }
            )
        }

        if (showAboutDevDialog) {
            AlertDialog(
                onDismissRequest = { showAboutDevDialog = false },
                title = { Text("Developer Credit", fontWeight = FontWeight.Bold) },
                text = {
                    Text("App Name: Madrasah Baitul Hikmah\nDeveloped & Built by: ${AppData.DEVELOPER_NAME}\nVersion: ${BuildConfig.VERSION_NAME}")
                },
                confirmButton = {
                    Button(onClick = { showAboutDevDialog = false }) { Text("OK") }
                }
            )
        }

        if (showUpdateDialog) {
            val hasUpdate = remoteState.latestVersionCode > BuildConfig.VERSION_CODE && remoteState.apkUrl.isNotBlank()
            AlertDialog(
                onDismissRequest = { showUpdateDialog = false },
                title = { Text("App Update (Remote Config)", fontWeight = FontWeight.Bold) },
                text = {
                    Text(
                        if (hasUpdate) "নতুন ভার্সন পাওয়া গেছে! ডাউনলোড করতে নিচের বাটনে চাপ দিন।"
                        else "বর্তমান ভার্সন: v${BuildConfig.VERSION_NAME}\nFirebase স্ট্যাটাস: ${if (remoteState.isFirebaseConnected) "Connected" else "Offline / Ready"}"
                    )
                },
                confirmButton = {
                    if (hasUpdate) {
                        Button(onClick = { DeviceTools.openUrl(context, remoteState.apkUrl) }) { Text("Download APK") }
                    } else {
                        Button(onClick = { showUpdateDialog = false }) { Text("OK") }
                    }
                }
            )
        }
    }
}

@Composable
private fun SplashOverlay(onSkip: () -> Unit) {
    var animStarted by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { animStarted = true }
    val scale by animateFloatAsState(if (animStarted) 1f else 0.55f, tween(900), label = "logoScale")
    val infiniteTransition = rememberInfiniteTransition(label = "halo")
    val haloRot by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(12000, easing = LinearEasing), RepeatMode.Restart),
        label = "rot"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF022C22), EmeraldDark, Color(0xFF0F172A))))
            .padding(24.dp)
    ) {
        TextButton(
            onClick = onSkip,
            modifier = Modifier.align(Alignment.TopEnd)
        ) { Text("Skip", color = Color.White.copy(alpha = 0.8f)) }

        Box(modifier = Modifier.align(Alignment.Center).scale(scale), contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier
                    .size(210.dp)
                    .rotate(haloRot)
                    .border(2.dp, Color(0xFFFBBF24).copy(alpha = 0.5f), CircleShape)
            )
            Image(
                painter = painterResource(R.drawable.mbh_logo),
                contentDescription = "MBH Logo",
                modifier = Modifier
                    .size(176.dp)
                    .clip(CircleShape)
                    .border(4.dp, Color(0xFFFBBF24), CircleShape)
                    .background(Color.White, CircleShape),
                contentScale = ContentScale.Crop
            )
        }

        Surface(
            color = Color.White.copy(alpha = 0.12f),
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, Color(0xFFFBBF24).copy(alpha = 0.4f)),
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 28.dp)
        ) {
            Text(
                "Developed by ${AppData.DEVELOPER_NAME}",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                modifier = Modifier.padding(horizontal = 22.dp, vertical = 10.dp)
            )
        }
    }
}

@Composable
private fun HomeTab(
    strings: LangStrings,
    liveNotice: String,
    onNavigateTab: (Int) -> Unit,
    onOpenLightbox: (String) -> Unit
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Hero Card
        Card(shape = RoundedCornerShape(18.dp), elevation = CardDefaults.cardElevation(4.dp)) {
            Box(modifier = Modifier.fillMaxWidth().height(185.dp)) {
                AssetImage("145772.jpg", "Main Gate", Modifier.fillMaxSize())
                Box(
                    modifier = Modifier.fillMaxSize().background(
                        Brush.verticalGradient(listOf(Color.Transparent, Color(0xDD022C22)))
                    )
                )
                Column(modifier = Modifier.align(Alignment.BottomStart).padding(14.dp)) {
                    Surface(color = Color(0xFFF59E0B), shape = RoundedCornerShape(50)) {
                        Text(strings.heroBadge, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF022C22), modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(strings.madrasahName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Text(strings.heroAddress, color = Color(0xFFD1FAE5), fontSize = 11.sp)
                }
            }
        }

        // Live Notice
        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB)), border = BorderStroke(1.dp, Color(0xFFFDE68A))) {
            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.Campaign, null, tint = AmberGold)
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(strings.noticeTitle, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color(0xFF92400E))
                    Text(liveNotice, fontSize = 12.sp, color = Color(0xFF78350F))
                }
            }
        }

        // Quick Actions 2x2
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                onClick = { onNavigateTab(2) },
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldMain),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f).height(58.dp)
            ) {
                Icon(Icons.Default.School, null, Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(strings.qaAdmission, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Button(
                onClick = { onNavigateTab(1) },
                colors = ButtonDefaults.buttonColors(containerColor = AmberGold),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f).height(58.dp)
            ) {
                Icon(Icons.Default.Newspaper, null, Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(strings.qaFeed, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(
                onClick = { DeviceTools.dialPhone(context, AppData.PRIMARY_PHONE) },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f).height(54.dp)
            ) {
                Icon(Icons.Default.Call, null, tint = EmeraldMain, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("${strings.qaCall}\n${AppData.PRIMARY_PHONE}", fontSize = 11.sp, color = Color.DarkGray, lineHeight = 14.sp)
            }
            OutlinedButton(
                onClick = { DeviceTools.openWhatsApp(context, AppData.PRIMARY_PHONE) },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f).height(54.dp)
            ) {
                Icon(Icons.Default.Chat, null, tint = GreenWa, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("${strings.qaWhatsapp}\n${AppData.PRIMARY_PHONE}", fontSize = 11.sp, color = Color.DarkGray, lineHeight = 14.sp)
            }
        }

        // Google Maps Direction
        Card(
            modifier = Modifier.fillMaxWidth().clickable { DeviceTools.openUrl(context, AppData.MAPS_URL) },
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFBFDBFE))
        ) {
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = Color(0xFF2563EB), modifier = Modifier.size(28.dp))
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(strings.mapTitle, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(strings.mapSub, fontSize = 11.sp, color = Color.Gray)
                }
                Icon(Icons.Default.Navigation, null, tint = Color(0xFF2563EB))
            }
        }

        // Photo Gallery Strip
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFE2E8F0))) {
            Column(Modifier.padding(12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("মাদ্রাসার ফটো গ্যালারি", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    TextButton(onClick = { onNavigateTab(4) }) { Text("সব দেখুন", fontSize = 12.sp) }
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(AppData.campusPhotos) { photo ->
                        AssetImage(
                            photo, "Campus",
                            Modifier.size(105.dp, 78.dp).clip(RoundedCornerShape(10.dp)).clickable { onOpenLightbox(photo) }
                        )
                    }
                }
            }
        }

        // Bottom YouTube Playlists
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFE2E8F0))) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.PlayCircle, null, tint = Color.Red)
                    Spacer(Modifier.width(6.dp))
                    Text(strings.ytTitle, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                AppData.playlists.forEach { pl ->
                    Surface(
                        modifier = Modifier.fillMaxWidth().clickable { DeviceTools.openUrl(context, pl.url) },
                        color = Color(0xFFF8FAFC),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                    ) {
                        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.PlayArrow, null, tint = Color.Red)
                            Spacer(Modifier.width(8.dp))
                            Text(pl.title, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Icon(Icons.Default.OpenInNew, null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FeedTab(
    strings: LangStrings,
    onOpenFatwa: () -> Unit,
    onOpenLightbox: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = EmeraldDark)) {
                Column(Modifier.fillMaxWidth().padding(14.dp)) {
                    Text(strings.feedTitle, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(strings.feedSub, color = Color(0xFFA7F3D0), fontSize = 11.sp)
                }
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onOpenFatwa() },
                border = BorderStroke(2.dp, Color(0xFFFCD34D)),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column {
                    Row(Modifier.fillMaxWidth().background(Color(0xFFFFFBEB)).padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("বিশেষ ফতোয়া • মোট ১০ পেজ", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = AmberGold)
                            Text(AppData.fatwaMiras.title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Surface(color = EmeraldMain, shape = RoundedCornerShape(8.dp)) {
                            Text("১০ পেজ পড়ুন", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                        }
                    }
                    AssetImage("fatwa_miras_1.jpg", "Fatwa Page 1", Modifier.fillMaxWidth().height(210.dp), ContentScale.Crop)
                }
            }
        }
        items(AppData.feedPosts) { post ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                modifier = Modifier.fillMaxWidth().clickable { onOpenLightbox(post.assetFile) }
            ) {
                Column {
                    Text(post.title, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.padding(10.dp))
                    AssetImage(post.assetFile, post.title, Modifier.fillMaxWidth().heightIn(max = 340.dp), ContentScale.Fit)
                }
            }
        }
    }
}

@Composable
private fun AdmissionTab(strings: LangStrings, onOpenLightbox: (String) -> Unit) {
    val context = LocalContext.current
    var isNewStudent by remember { mutableStateOf(true) }
    var studentName by remember { mutableStateOf("") }
    var fatherName by remember { mutableStateOf("") }
    var aadhaar by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }
    var post by remember { mutableStateOf("") }
    var ps by remember { mutableStateOf("") }
    var dist by remember { mutableStateOf("") }
    var guardianName by remember { mutableStateOf("") }
    var guardianJob by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var prevSchool by remember { mutableStateOf("") }
    var jamat by remember { mutableStateOf("নূরানী / কায়দা") }
    var showTerms by remember { mutableStateOf(false) }
    var agreed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(colors = CardDefaults.cardColors(containerColor = EmeraldDark)) {
            Column(Modifier.padding(14.dp)) {
                Text(strings.admTitle, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(color = Color.White.copy(alpha = 0.12f), shape = RoundedCornerShape(12.dp), modifier = Modifier.weight(1f)) {
                        Column(Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("ভর্তি ফিস", color = Color(0xFFA7F3D0), fontSize = 11.sp)
                            Text("₹2,500", color = Color(0xFFFCD34D), fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                        }
                    }
                    Surface(color = Color.White.copy(alpha = 0.12f), shape = RoundedCornerShape(12.dp), modifier = Modifier.weight(1f)) {
                        Column(Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("মাসিক চার্জ", color = Color(0xFFA7F3D0), fontSize = 11.sp)
                            Text("₹2,000", color = Color(0xFFFCD34D), fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                        }
                    }
                }
            }
        }

        AssetImage(
            "208644.jpg", "Admission Banner",
            Modifier.fillMaxWidth().height(170.dp).clip(RoundedCornerShape(14.dp)).clickable { onOpenLightbox("208644.jpg") }
        )

        Card(colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, EmeraldMain.copy(alpha = 0.3f))) {
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("ভর্তির পূর্ণাঙ্গ আবেদন ফর্ম", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = EmeraldDark)
                    FilterChip(selected = isNewStudent, onClick = { isNewStudent = !isNewStudent }, label = { Text(if (isNewStudent) "নতুন" else "পুরাতন", fontSize = 11.sp) })
                }
                OutlinedTextField(studentName, { studentName = it }, label = { Text("ছাত্রের নাম *") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(fatherName, { fatherName = it }, label = { Text("পিতার নাম *") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(aadhaar, { aadhaar = it }, label = { Text("আধার নম্বর *") }, modifier = Modifier.weight(1f), singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                    OutlinedTextField(dob, { dob = it }, label = { Text("জন্ম তারিখ *") }, modifier = Modifier.weight(1f), singleLine = true)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(village, { village = it }, label = { Text("গ্রাম *") }, modifier = Modifier.weight(1f), singleLine = true)
                    OutlinedTextField(post, { post = it }, label = { Text("পোস্ট *") }, modifier = Modifier.weight(1f), singleLine = true)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(ps, { ps = it }, label = { Text("থানা *") }, modifier = Modifier.weight(1f), singleLine = true)
                    OutlinedTextField(dist, { dist = it }, label = { Text("জেলা *") }, modifier = Modifier.weight(1f), singleLine = true)
                }
                OutlinedTextField(guardianName, { guardianName = it }, label = { Text("অভিভাবকের নাম (পিতা না থাকলে)") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(guardianJob, { guardianJob = it }, label = { Text("অভিভাবকের পেশা *") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(phone, { phone = it }, label = { Text("ফোন / হোয়াটসঅ্যাপ নম্বর *") }, modifier = Modifier.fillMaxWidth(), singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
                OutlinedTextField(prevSchool, { prevSchool = it }, label = { Text("পূর্ব মাদ্রাসা / স্কুলের নাম ও ঠিকানা") }, modifier = Modifier.fillMaxWidth(), singleLine = true)

                Text("কোন জামাতে ভর্তি হতে ইচ্ছুক:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(listOf("নূরানী / কায়দা", "নাযেরা", "হিফযুল কুরআন", "কিতাব ও স্কুল")) { opt ->
                        FilterChip(selected = jamat == opt, onClick = { jamat = opt }, label = { Text(opt, fontSize = 11.sp) })
                    }
                }

                TextButton(onClick = { showTerms = !showTerms }) {
                    Text(if (showTerms) "ভর্তির ১২টি শর্তাবলী লুকান ▲" else "ভর্তির ১২টি শর্তাবলী পড়ুন ▼", fontSize = 12.sp)
                }
                if (showTerms) {
                    Text(
                        "১. ছাত্রের আধার ও জন্ম সার্টিফিকেট, ২ কপি ফটো ও গার্জেনের আইডি জমা দিতে হবে।\n২. সুন্নত অনুযায়ী লেবাস-পোশাক ও চাল-চলন জরুরী।\n৩. নেশা দ্রব্য ও মোবাইল সম্পূর্ণ নিষিদ্ধ।\n৪. বিনা অনুমতিতে বাইরে যাওয়া নিষেধ।\n৫. ১৫ বছরের নিচে গার্জেন ছাড়া ছুটি নয়।\n৬. সাক্ষাৎ: বৃহস্পতি ও শুক্র নির্ধারিত সময়ে।\n৭. বছরে দু'বার গার্জেন মিটিং বাধ্যতামূলক।\n৮. প্রতি মাসের ১০ তারিখের মধ্যে মাসিক চার্জ জমা দিতে হবে।\n৯. রমযানেও পড়াশোনা চালু থাকবে।\n১০-১২. কর্তৃপক্ষের আনুগত্য ও আহলে সুন্নাত ওয়াল জামাতের আকিদা মেনে চলতে হবে।",
                        fontSize = 11.sp, color = Color.DarkGray
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { agreed = !agreed }) {
                    Checkbox(checked = agreed, onCheckedChange = { agreed = it })
                    Text("আমি ও আমার অভিভাবক সমস্ত নিয়মাবলী পড়ে-বুঝে সমর্থন করলাম।", fontSize = 11.sp)
                }

                Button(
                    onClick = {
                        val msg = "আসসালামু আলাইকুম,\n*মাদ্রাসা বাইতুল হিকমাহ্, ভবানীপুর - ভর্তির আবেদন*\n" +
                            "ধরন: ${if (isNewStudent) "নতুন" else "পুরাতন"}\nছাত্রের নাম: $studentName\nপিতার নাম: $fatherName\n" +
                            "আধার: $aadhaar\nজন্ম তারিখ: $dob\nঠিকানা: $village, $post, $ps, $dist\n" +
                            "অভিভাবক: $guardianName ($guardianJob)\nফোন: $phone\nপূর্ব প্রতিষ্ঠান: $prevSchool\nজামাত: $jamat"
                        DeviceTools.openWhatsApp(context, AppData.PRIMARY_PHONE, msg)
                    },
                    enabled = studentName.isNotBlank() && phone.isNotBlank() && agreed,
                    colors = ButtonDefaults.buttonColors(containerColor = GreenWa),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Icon(Icons.Default.Send, null, Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("সম্পূর্ণ ফর্ম WhatsApp-এ পাঠান", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun KitabTab(strings: LangStrings, onOpenPdf: (PdfItem) -> Unit) {
    val context = LocalContext.current
    var showHadith by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(colors = CardDefaults.cardColors(containerColor = EmeraldDark)) {
            Column(Modifier.fillMaxWidth().padding(14.dp)) {
                Text(strings.kitabTitle, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("সরাসরি পড়ুন অথবা ডাউনলোড করুন", color = Color(0xFFA7F3D0), fontSize = 11.sp)
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFE2E8F0))) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("মাদ্রাসার ফতোয়া ও আমল (PDF)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = EmeraldDark)

                Surface(
                    modifier = Modifier.fillMaxWidth().clickable { onOpenPdf(AppData.fatwaMiras) },
                    color = Color(0xFFFFFBEB), shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, Color(0xFFFDE68A))
                ) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.MenuBook, null, tint = AmberGold)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(AppData.fatwaMiras.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Text(AppData.fatwaMiras.subtitle, fontSize = 10.sp, color = Color(0xFF92400E))
                        }
                        Icon(Icons.Default.ChevronRight, null, tint = AmberGold)
                    }
                }

                AppData.localAmolPdfs.forEach { item ->
                    Surface(
                        modifier = Modifier.fillMaxWidth().clickable { onOpenPdf(item) },
                        color = Color(0xFFF8FAFC), shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                    ) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.PictureAsPdf, null, tint = EmeraldMain)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text(item.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Text(item.subtitle, fontSize = 10.sp, color = Color.Gray)
                            }
                            Icon(Icons.Default.ChevronRight, null, tint = Color.Gray)
                        }
                    }
                }
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFE2E8F0))) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("কুরআন ও হাদীস সেকশন", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = EmeraldDark)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { showHadith = true },
                        colors = ButtonDefaults.buttonColors(containerColor = if (showHadith) EmeraldMain else Color(0xFFE2E8F0), contentColor = if (showHadith) Color.White else Color.Black),
                        modifier = Modifier.weight(1f)
                    ) { Text("হাদীস শরীফ", fontSize = 12.sp) }
                    Button(
                        onClick = { showHadith = false },
                        colors = ButtonDefaults.buttonColors(containerColor = if (!showHadith) EmeraldMain else Color(0xFFE2E8F0), contentColor = if (!showHadith) Color.White else Color.Black),
                        modifier = Modifier.weight(1f)
                    ) { Text("কুরআন শরীফ", fontSize = 12.sp) }
                }
                val list = if (showHadith) AppData.hadithBooks else AppData.quranBooks
                list.forEach { book ->
                    Surface(color = Color(0xFFF8FAFC), shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, Color(0xFFE2E8F0))) {
                        Row(Modifier.fillMaxWidth().padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(book.title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Text(book.subtitle, fontSize = 10.sp, color = Color.Gray)
                            }
                            Button(onClick = { DeviceTools.openUrl(context, book.url) }, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)) {
                                Text("ডাউনলোড", fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MoreTab(
    onOpenResult: () -> Unit,
    onOpenLightbox: (String) -> Unit,
    onOpenSecret: () -> Unit
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Exam Result Y-2026
        Card(
            modifier = Modifier.fillMaxWidth().clickable { onOpenResult() },
            colors = CardDefaults.cardColors(containerColor = EmeraldDark)
        ) {
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.EmojiEvents, null, tint = Color(0xFFFCD34D), modifier = Modifier.size(28.dp))
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(AppData.examResult2026.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(AppData.examResult2026.subtitle, color = Color(0xFFA7F3D0), fontSize = 11.sp)
                }
                Icon(Icons.Default.ChevronRight, null, tint = Color.White)
            }
        }

        // Sadqah & UPI
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFE2E8F0))) {
            Column(Modifier.fillMaxWidth().padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("মাদ্রাসা উন্নয়ন ও সদকা ফান্ড (GPay / UPI)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = EmeraldDark)
                Spacer(Modifier.height(8.dp))
                AssetImage("209316.jpg", "GPay QR", Modifier.size(180.dp).clip(RoundedCornerShape(12.dp)).clickable { onOpenLightbox("209316.jpg") }, ContentScale.Fit)
                Spacer(Modifier.height(8.dp))
                Surface(color = Color(0xFFECFDF5), shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, Color(0xFFA7F3D0)), modifier = Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("Official UPI ID", fontSize = 10.sp, color = EmeraldMain, fontWeight = FontWeight.Bold)
                            Text(AppData.UPI_ID, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        Button(onClick = { DeviceTools.copyToClipboard(context, "UPI ID", AppData.UPI_ID, "UPI ID কপি হয়েছে") }) {
                            Text("কপি", fontSize = 11.sp)
                        }
                    }
                }
            }
        }

        // Contacts
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFE2E8F0))) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("যোগাযোগ ও ঠিকানা", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                listOf("Primary" to AppData.PRIMARY_PHONE, "Secondary" to AppData.SECONDARY_PHONE).forEach { (label, num) ->
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("$label Number", fontSize = 10.sp, color = EmeraldMain, fontWeight = FontWeight.Bold)
                            Text("+91 $num", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            IconButton(onClick = { DeviceTools.dialPhone(context, num) }) { Icon(Icons.Default.Call, null, tint = EmeraldMain) }
                            IconButton(onClick = { DeviceTools.openWhatsApp(context, num) }) { Icon(Icons.Default.Chat, null, tint = GreenWa) }
                        }
                    }
                }
            }
        }

        // Corner Secret Button
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            Button(
                onClick = onOpenSecret,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E293B)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Lock, null, tint = Color(0xFFFBBF24), modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Urgent Gadgets", fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun MultiPageReaderDialog(pdf: PdfItem, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Column(Modifier.fillMaxSize().background(Color(0xFF0F172A))) {
            Row(
                Modifier.fillMaxWidth().background(EmeraldDark).padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(Modifier.weight(1f)) {
                    Text(pdf.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text("মোট ${pdf.pages.size} পেজ", color = Color(0xFFFCD34D), fontSize = 11.sp)
                }
                IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, "Close", tint = Color.White) }
            }
            LazyColumn(
                Modifier.fillMaxSize().padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(pdf.pages.indices.toList()) { idx ->
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column {
                            Text(
                                "পৃষ্ঠা ${idx + 1} / ${pdf.pages.size}",
                                fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White,
                                modifier = Modifier.fillMaxWidth().background(EmeraldMain).padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                            AssetImage(pdf.pages[idx], "Page ${idx + 1}", Modifier.fillMaxWidth(), ContentScale.FillWidth)
                        }
                    }
                }
            }
        }
    }
}
