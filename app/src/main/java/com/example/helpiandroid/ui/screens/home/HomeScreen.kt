package com.example.helpiandroid.ui.screens.home

import CachedNetworkImage
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.helpiandroid.ui.components.ButtonWidget
import com.example.helpiandroid.ui.theme.AppTextStyle.medium12
import com.example.helpiandroid.ui.theme.AppTextStyle.medium14
import com.example.helpiandroid.ui.theme.AppTextStyle.medium18
import com.example.helpiandroid.ui.theme.AppTextStyle.regular12
import com.example.helpiandroid.ui.theme.HelpiAndroidTheme
import com.example.helpiandroid.ui.theme.cardBorderColor
import com.example.helpiandroid.ui.theme.whiteColor


// ── Dummy data models ─────────────────────────────────────────────────────────

data class BannerItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val gradientColors: List<Color>,
)

data class CategoryItem(
    val id: String,
    val name: String,
    val icon: ImageVector,
)

data class ServiceItem(
    val id: String,
    val name: String,
    val category: String,
    val rating: Float,
    val reviewCount: Int,
    val price: String,
    val icon: ImageVector,
)

// ── Dummy data ────────────────────────────────────────────────────────────────

val dummyBanners = listOf(
    BannerItem(
        id = "1",
        title = "20% Off Cleaning",
        subtitle = "Book any cleaning service today and save big!",
        gradientColors = listOf(Color(0xFF1565C0), Color(0xFF42A5F5)),
    ),
    BannerItem(
        id = "2",
        title = "Fast Plumbing Fix",
        subtitle = "Same day service available in your area.",
        gradientColors = listOf(Color(0xFF2E7D32), Color(0xFF66BB6A)),
    ),
    BannerItem(
        id = "3",
        title = "Electrical Experts",
        subtitle = "Certified electricians at your doorstep.",
        gradientColors = listOf(Color(0xFFE65100), Color(0xFFFFA726)),
    ),
)

val dummyCategories = listOf(
    CategoryItem("1", "Cleaning", Icons.Filled.Build),
    CategoryItem("2", "Plumbing", Icons.Filled.Build),
    CategoryItem("3", "Electrical", Icons.Filled.Build),
    CategoryItem("4", "Repair", Icons.Filled.Build),
    CategoryItem("5", "Laundry", Icons.Filled.Build),
    CategoryItem("6", "Gardening", Icons.Filled.Build),
)

val dummyServices = listOf(
    ServiceItem(
        "1", "Deep Home Cleaning", "Cleaning", 4.8f, 320, "₹499", Icons.Filled.Build
    ),
    ServiceItem("2", "Pipe Leak Repair", "Plumbing", 4.6f, 210, "₹299", Icons.Filled.Build),
    ServiceItem(
        "3", "Fan & Light Installation", "Electrical", 4.9f, 180, "₹199", Icons.Filled.Build
    ),
    ServiceItem("4", "Appliance Repair", "Repair", 4.5f, 150, "₹399", Icons.Filled.Build),
    ServiceItem(
        "5", "Laundry & Ironing", "Laundry", 4.7f, 290, "₹249", Icons.Filled.Build
    ),
    ServiceItem("6", "Garden Maintenance", "Gardening", 4.4f, 95, "₹599", Icons.Filled.Build),
    ServiceItem("6", "Garden Maintenance", "Gardening", 4.4f, 95, "₹599", Icons.Filled.Build),
    ServiceItem("6", "Garden Maintenance", "Gardening", 4.4f, 95, "₹599", Icons.Filled.Build),
    ServiceItem("6", "Garden Maintenance", "Gardening", 4.4f, 95, "₹599", Icons.Filled.Build),
)

// ── Home Screen ───────────────────────────────────────────────────────────────

@Composable
fun HomeScreen(
    onServiceClick: (String) -> Unit = {},
    onCategoryClick: (String) -> Unit = {},
    onSearchClick: () -> Unit = {},
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

  when {
      uiState.isLoading -> {
          Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
              Text("Loading.....")
          }
      }

      uiState.error != null -> {
          Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                  Text(text = uiState.error ?: "Error")
                  Spacer(modifier = Modifier.height(8.dp))
                  ButtonWidget(text = "Retry", onClick = { viewModel.retry() })
              }
          }
      }

      else ->


          LazyColumn(
              modifier = Modifier
                  .fillMaxSize()
                  .padding(16.dp)
                  .background(MaterialTheme.colorScheme.background),
              contentPadding = PaddingValues(bottom = 16.dp),
          ) {
              item {
                  CategorySection()
              }
              item {
                  LazyRow(

                      horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier
                  ) {
                      items(dummyServices) { banner ->

                          ServiceCard(banner)

                      }

                  }
              }

              item {
                  LazyRow(

                      horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier
                  ) {
                      items(dummyServices) { banner ->

                          Box(
                              modifier = Modifier
                                  .width(170.dp)
                                  .height(164.dp)
                          ) {
                              CachedNetworkImage(
                                  imageUrl = "https://helpi-s3.s3.eu-west-2.amazonaws.com/public/categories/1772721397349compressedimage.jpg",
                                  modifier = Modifier
                                      .fillMaxSize()
                                      .clip(RoundedCornerShape(8.dp))
                              )
                              Box(
                                  modifier = Modifier
                                      .padding(vertical = 4.dp, horizontal = 6.dp)
                                      .fillMaxWidth()
                                      .align(Alignment.BottomCenter)
                                      .background(whiteColor.copy(alpha = 0.75f))
                              ) {
                                  Text("hellooosncjsnc", Modifier.align(Alignment.Center))
                              }
                          }

                      }
                  }
              }

          }
  }
}

@Composable
fun ServiceCard(
    service: ServiceItem, modifier: Modifier = Modifier, onAddClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .width(160.dp)
            .border(1.dp, cardBorderColor, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),

        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
//        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surface,contentColor = MaterialTheme.colorScheme.onSurface )
    ) {
        Column(
            modifier = Modifier
        ) {
            // Image
            Box {
                CachedNetworkImage(
                    imageUrl = "https://helpi-s3.s3.eu-west-2.amazonaws.com/public/categories/1772721397349compressedimage.jpg",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                )
                Icon(
                    imageVector = Icons.Outlined.Star,
                    contentDescription = "icon",
                    modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(24.dp)
                )
            }

            Column(modifier = modifier.padding(8.dp)) {
                // Title
                Text(
                    text = service.name,
                    style = medium12(),

                    )

                Spacer(modifier = Modifier.height(4.dp))

                // Rating row
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFC107),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = "${service.rating}  (${service.reviewCount} Reviews)",
                        style = regular12()
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))
                // Price + Add button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = service.price, style = medium14()
                    )

                    ButtonWidget(
                        style = medium14(),
                        text = "Add",
                        padding = PaddingValues(horizontal = 14.dp, vertical = 5.dp),
                        modifier = Modifier
                            .padding(0.dp)
                            .defaultMinSize(
                                minHeight = 1.dp, minWidth = 1.dp
                            ),  // ✅ takes only as much space as needed
                        onClick = {})
                }
            }
        }
    }
}

@Composable
fun CategorySection() {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            "Category",
            style = medium18(),

            )
        FourColumnGrid(itemsList)

    }
}

@Composable
fun FourColumnGrid(
    items: List<Int> // replace with your model
) {
    Column(
        modifier = Modifier.fillMaxWidth()

    ) {

        val chunkedList = items.chunked(4) // 👈 same as Flutter logic

        chunkedList.forEach { rowItems ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                for (i in 0 until 4) {

                    if (i < rowItems.size) {
                        Box(
                            modifier = Modifier
                                .weight(1f) // ✅ equal width like Expanded
                            .background(
                                Color.LightGray, RoundedCornerShape(12.dp)
                            )
                                .clickable {
                                    println("Clicked ${rowItems[i]}")
                                }
                                .padding(vertical = 20.dp), contentAlignment = Alignment.Center) {
                            Text("Item ${rowItems[i]}")
                        }
                    } else {
                        Spacer(
                            modifier = Modifier.weight(1f) // ✅ empty space (IMPORTANT)
                        )
                    }
                }
            }
        }
    }
}

val itemsList = (0..10).toList()


// ── Preview ───────────────────────────────────────────────────────────────────

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HelpiAndroidTheme { HomeScreen() }
}