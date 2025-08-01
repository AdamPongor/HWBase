package gtr.adam.hwbase.ui.common

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun LabeledIconButton(

    modifier: Modifier = Modifier,
    label: String = "",
    color: Color = MaterialTheme.colorScheme.secondaryContainer,
    onClick: () -> Unit = {},
    onLongClick: () -> Unit = {},
    icon: @Composable() () -> Unit = {},
){
    Box(
        modifier = modifier.clip(RectangleShape).background(color).combinedClickable (
            onClick = onClick,
            onLongClick = onLongClick
        ),
        contentAlignment = Alignment.Center
    ) {
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ){
            icon()
            if (label != ""){
                Text(
                    text = label,
                    style = TextStyle(textAlign = TextAlign.Center),
                )
            }

        }
    }
}

@Preview
@Composable
fun LIBPre(){
    LabeledIconButton(
        label = "Effects"
    ){
        Icon(Icons.Filled.Settings, "preview")
    }
}