package com.example.vaultx.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vaultx.model.Document
import com.example.vaultx.ui.theme.OtherBadge
import com.example.vaultx.ui.theme.VaultError
import com.example.vaultx.ui.theme.VaultErrorLight
import com.example.vaultx.ui.theme.VaultSuccess
import com.example.vaultx.ui.theme.VaultSuccessLight
import com.example.vaultx.ui.theme.VaultTealLight

@Composable
fun DocumentCard(
    document: Document,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            // Main information row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {

                // Document icon
                Row(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(
                            RoundedCornerShape(12.dp)
                        )
                        .background(
                            color = VaultTealLight
                        ),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.Description,
                        contentDescription = "Document",
                        modifier = Modifier.size(25.dp),
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }

                Spacer(
                    modifier = Modifier.size(12.dp)
                )

                // Title + type
                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = document.title,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 21.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(
                        modifier = Modifier.height(3.dp)
                    )

                    Text(
                        text = document.documentType,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            // Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {

                StatusBadge(
                    status = document.status
                )
            }

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            // Date
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.CalendarMonth,
                    contentDescription = "Date Added",
                    modifier = Modifier.size(19.dp),
                    tint = MaterialTheme.colorScheme.secondary
                )

                Spacer(
                    modifier = Modifier.size(8.dp)
                )

                Text(
                    text = "Added ${document.dateAdded}",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}


@Composable
private fun StatusBadge(
    status: String
) {

    val backgroundColor =
        when (status.lowercase()) {

            "secure",
            "verified" -> VaultSuccessLight

            "pending" -> VaultTealLight

            "expired",
            "rejected" -> VaultErrorLight

            else -> OtherBadge
        }

    val textColor =
        when (status.lowercase()) {

            "secure",
            "verified" -> VaultSuccess

            "pending" -> MaterialTheme.colorScheme.secondary

            "expired",
            "rejected" -> VaultError

            else -> MaterialTheme.colorScheme.onSurfaceVariant
        }

    Text(
        text = status,
        modifier = Modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(50.dp)
            )
            .padding(
                horizontal = 12.dp,
                vertical = 6.dp
            ),
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        color = textColor
    )
}