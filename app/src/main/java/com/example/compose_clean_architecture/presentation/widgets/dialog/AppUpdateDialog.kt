package com.example.compose_clean_architecture.presentation.widgets.dialog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.compose_clean_architecture.core.constants.AppConstant
import com.example.compose_clean_architecture.presentation.components.AppText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppUpdateDialog(
    title: String,
    description: String,
    force: Boolean,
    onDismissRequest: () -> Unit,
    onUpdate: () -> Unit,
    onLater: () -> Unit = onDismissRequest
) {
    val sheetState = rememberModalBottomSheetState(
        confirmValueChange = { !force }
    )

    ModalBottomSheet(
        onDismissRequest = { if (!force) onDismissRequest() },
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = AppConstant.borderRadius16, topEnd = AppConstant.borderRadius16)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (!force) {
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(Color.Gray.copy(alpha = 0.4f))
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            AppText.HeadlineSmallBold(
                text = title,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(16.dp))

            AppText.BodyLarge(
                text = description,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                if (!force) {
                    OutlinedButton(
                        onClick = onLater,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        AppText.BodyLarge(
                            text = "Later",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                }

                Button(
                    onClick = onUpdate,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    AppText.BodyLargeBold(
                        text = "Update Now",
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
