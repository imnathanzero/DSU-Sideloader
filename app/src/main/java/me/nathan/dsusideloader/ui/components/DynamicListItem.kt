package me.nathan.dsusideloader.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DynamicListItem(
    listLength: Int,
    currentValue: Int,
    content: @Composable () -> Unit,
) {
    val shape = segmentedItemShape(
        index = currentValue,
        count = listLength + 1,
    )
    Box(
        modifier = Modifier.padding(
            bottom = if (currentValue < listLength) 2.dp else 0.dp,
        ),
    ) {
        CardBox(
            addPadding = false,
            roundedCornerShape = shape,
        ) {
            content()
        }
    }
}
