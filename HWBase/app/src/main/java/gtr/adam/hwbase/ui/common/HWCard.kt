package gtr.adam.hwbase.ui.common

import android.widget.Space
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gtr.adam.hwbase.data.util.Condition
import gtr.adam.hwbase.data.util.DarkColor
import gtr.adam.hwbase.data.util.LightColor
import gtr.adam.hwbase.data.util.toColor
import gtr.adam.hwbase.ui.model.HWModelUI

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HWCard(
    modifier: Modifier = Modifier,
    HWcar: HWModelUI,
    expanded: Boolean,
    owned: Boolean,
    onClick: () -> Unit = {},
    onLongClick: () -> Unit = {},
    onCollect: () -> Unit = {},
    onDelete: () -> Unit = {},
) {
    val isDarkTheme = isSystemInDarkTheme()

    ElevatedCard (
        modifier = modifier.fillMaxWidth().combinedClickable(
            onClick = onClick,
            onLongClick = onLongClick,
        ),
        shape = RoundedCornerShape(5.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDarkTheme) HWcar.condition.DarkColor() else HWcar.condition.LightColor(),
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ){
            Column (
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxHeight().padding(10.dp),
            ){

                Text(
                    text = HWcar.brand,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(
                    text = HWcar.model,
                    fontSize = 18.sp
                )
                if (HWcar.edition != ""){
                    Text(
                        text = HWcar.edition,
                        fontSize = 18.sp
                    )
                }
                else {
                    Spacer(modifier = modifier.padding(vertical = 1.dp))
                }

            }
            Column (
                modifier = Modifier.fillMaxHeight().padding(10.dp),
                verticalArrangement = Arrangement.Center
            ){
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box (
                        modifier = Modifier
                            .clip(shape = RoundedCornerShape(8.dp))
                            .background(HWcar.color)
                            .border(2.dp, MaterialTheme.colorScheme.onPrimaryContainer, RoundedCornerShape(8.dp))
                            .aspectRatio(1f)

                    )

                    if (expanded){
                        if (!owned){
                            IconButton(
                                onClick = {
                                    onCollect()
                                },
                                colors = IconButtonDefaults.iconButtonColors().copy(
                                    containerColor = Color.Green
                                )
                            ) {
                                Icon(
                                    Icons.Default.CheckCircleOutline,
                                    contentDescription = "Collect",
                                    tint = Color.White
                                )
                            }
                        }
                        IconButton(
                            onClick = {
                                onDelete()
                            },
                            colors = IconButtonDefaults.iconButtonColors().copy(
                                containerColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Icon(
                                Icons.Outlined.Delete,
                                contentDescription = "Collect",
                                tint = MaterialTheme.colorScheme.onError
                            )
                        }
                    }
                }
            }
        }
    }
}
@Preview
@Composable
fun HWCardPreview(){
    val car = HWModelUI(
        id = 0,
        brand = "Nissan",
        model = "GTR R35",
        color = Color.White,
        condition = Condition.UNOPENED,
        description = "Godzilla graphic on sides"
    )
    Box(modifier = Modifier.width(500.dp).height(100.dp)){
        HWCard(HWcar = car, owned = true, expanded = true)
    }


}