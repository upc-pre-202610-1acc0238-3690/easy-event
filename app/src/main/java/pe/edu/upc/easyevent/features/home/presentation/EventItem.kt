package pe.edu.upc.easyevent.features.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import pe.edu.upc.easyevent.R
import pe.edu.upc.easyevent.features.home.domain.model.Event

@Composable
fun EventItem(event: Event, onClick: () -> Unit = {}) {

    Card(modifier = Modifier.padding(8.dp)) {
        Column {
            Box {
                AsyncImage(
                    model = event.poster,
                    contentDescription = event.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
                IconButton(
                    onClick = onClick,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .background(
                            MaterialTheme.colorScheme.onPrimary, CircleShape
                        )
                ) {
                    if (event.isFavorite) {
                        Icon(
                            painter = painterResource(id = R.drawable.favorite_filled),
                            contentDescription = "Unmark as favorite",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    } else {
                        Icon(
                            painter = painterResource(id = R.drawable.favorite_outline),
                            contentDescription = "Mark as favorite",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant

                        )
                    }
                }
            }
            Text(
                text = event.title,
                modifier = Modifier.padding(8.dp),
                fontWeight = FontWeight.SemiBold
            )
        }
    }

}