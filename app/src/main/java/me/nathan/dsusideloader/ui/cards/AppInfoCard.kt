package me.nathan.dsusideloader.ui.cards

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.nathan.dsusideloader.BuildConfig
import me.nathan.dsusideloader.R
import me.nathan.dsusideloader.ui.components.SimpleCard

@Composable
fun AppInfoCard(
    onClickImage: () -> Unit,
) {
    SimpleCard(
        addPadding = false,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Surface(
                modifier = Modifier
                    .padding(10.dp)
                    .padding(top = 16.dp),
                color = MaterialTheme.colorScheme.inverseOnSurface,
            ) {
                Box {
                    Image(
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .align(Alignment.Center)
                            .clickable { onClickImage() },
                        painter = painterResource(id = R.drawable.app_icon_mini),
                        contentDescription = "App icon",
                    )
                }
            }
            Text(
                text = stringResource(id = R.string.app_name),
                fontSize = 22.sp,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
            )
            Text(
                text = stringResource(
                    id = R.string.version_info,
                    BuildConfig.VERSION_NAME,
                    BuildConfig.VERSION_CODE,
                ),
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(0.75f),
            )
        }
        Spacer(modifier = Modifier.padding(10.dp))
    }
}
