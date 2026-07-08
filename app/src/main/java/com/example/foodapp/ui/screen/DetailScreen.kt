package com.example.foodapp.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import com.example.foodapp.R
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(onBack : () -> Unit){
    val menuItems = listOf("Classic CheeseBurger", "Spicy Chkicken Sandwich", "Large Fries", "Vanilla Shake")
    var carCount by remember { mutableStateOf(0) }
    var showCheckout by remember { mutableStateOf(false) }
    var showSuccessAnimation by remember { mutableStateOf(false) }
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.lottie))
    val lottieProgress by animateLottieCompositionAsState(
        composition = composition,
        isPlaying = showSuccessAnimation,
        iterations = 1
    )
    val snackBarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState()

    Scaffold(snackbarHost = { SnackbarHost(snackBarHostState) }) {padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)){
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                item{
                    Image(painter = painterResource(id = R.drawable.img), contentDescription = "Image", modifier = Modifier.fillMaxWidth()
                        .height(250.dp),
                        contentScale = ContentScale.Crop
                    )

                }
                item{
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Classic CheeseBurger", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.ExtraBold)
                        Text(text = "American Burgers Fast Food", color = Color.Gray)
                        Spacer(Modifier.height(24.dp))
                        Text("Full Menu", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                    }
                }
                items(menuItems.size){index ->
                    Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                        ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(menuItems[index], fontWeight = FontWeight.Bold)
                            Text("$12.99")
                        }
                        IconButton(onClick = {carCount++}, colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        )) {
                            Icon(Icons.Default.Add, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
            AnimatedVisibility(visible = carCount > 0 && !showSuccessAnimation,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp)) {
                ExtendedFloatingActionButton(onClick = {showCheckout}, containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.White,
                    icon = {Icon(Icons.Default.ShoppingCart, null)},
                    text = {Text("View Cart (${carCount} items)")}

                    )
            }
            FilledIconButton(onClick = onBack, modifier = Modifier.padding(top = 48.dp, start = 16.dp).size(40.dp), colors = IconButtonDefaults.filledIconButtonColors(containerColor = Color.White)) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null, tint = Color.Black)
            }
            if(showSuccessAnimation){
                LottieAnimation(
                    composition = composition,
                    progress = {lottieProgress},
                    modifier = Modifier.size(400.dp)
                        .align(Alignment.Center),
                    contentScale = ContentScale.FillWidth
                )
            }

        }
    }
    if(showCheckout){
        ModalBottomSheet(
            onDismissRequest = {showCheckout = false},
            sheetState = sheetState,
            containerColor = Color.White
        ) {
            CheckoutContent(
                count = carCount,
                onPlaceOrder = {
                    showCheckout = false
                    val finalCount = carCount
                    carCount = 0
                    scope.launch {
                        showSuccessAnimation = true
                        delay(3000)
                        showSuccessAnimation = false
                        snackBarHostState.showSnackbar(message = "Order for $finalCount items placed!",duration = SnackbarDuration.Short)

                    }
                }
            )
        }
    }

}

@Composable
fun CheckoutContent(count : Int, onPlaceOrder : () -> Unit){
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 48.dp)) {
        Text("Your Order", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))
        val itemTotal = count * 12.99
        val total = itemTotal * 2.00
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween){
            Text("Delivery Fee")
            Text("$2.00", color = MaterialTheme.colorScheme.primary)
        }
        HorizontalDivider(Modifier.padding(vertical = 20.dp))
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween){
            Text("Total", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("$${String.format("% 2f", total)}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

        }
        Spacer(Modifier.height(32.dp))
        Button(onClick = onPlaceOrder, Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(16.dp)) {
            Text("Place Order", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

        }
    }

}