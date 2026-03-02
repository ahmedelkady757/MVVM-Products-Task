package com.example.architechturestartercode.presentation.favproducts.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.architechturestartercode.data.product.ProductsRepository
import com.example.architechturestartercode.data.product.model.Product
import com.example.architechturestartercode.presentation.allproducts.viewmodel.ProductStates
import com.example.architechturestartercode.presentation.favproducts.viewmodel.FavProductsViewModel

class FavActivity : AppCompatActivity() {

    lateinit var viewModel: FavProductsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val factory = FavProductsViewModel.Factory(ProductsRepository(applicationContext))
        viewModel = ViewModelProvider(this, factory).get(FavProductsViewModel::class.java)

        setContent {
            MaterialTheme {
                val productsState by viewModel.favProducts.collectAsState()
                val deleteSuccess by viewModel.deleteSuccess.collectAsState()

                LaunchedEffect(deleteSuccess) {
                    if (deleteSuccess) {
                        Toast.makeText(
                            this@FavActivity,
                            "Removed from Favorites",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                Box(modifier = Modifier.fillMaxSize()) {
                    when (val state = productsState) {
                        is ProductStates.Loading -> {
                            CircularProgressIndicator(
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }

                        is ProductStates.Success -> {
                            LazyColumn(modifier = Modifier.fillMaxSize()) {
                                items(state.products) { product ->
                                    FavProductItem(product = product, onDelete = {
                                        viewModel.deleteFromFav(it)
                                    })
                                }
                            }
                        }

                        is ProductStates.Failure -> {
                            Text(
                                text = state.errorMessage,
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .padding(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun FavProductItem(product: Product, onDelete: (Product) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(25.dp),
        shape = RoundedCornerShape(25.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            GlideImage(
                model = product.thumbnail,
                contentDescription = null,
                modifier = Modifier
                    .width(120.dp)
                    .height(120.dp)
            ) {
                it.centerCrop()
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.title ?: "",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = product.category ?: "",
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = product.brand ?: "",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Light
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = { onDelete(product) }) {
                    Text(text = "Delete")
                }
            }
        }
    }
}
