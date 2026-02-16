package gtr.adam.hwbase.feature.HWDetialScreen

import android.R
import android.R.attr.bitmap
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import gtr.adam.hwbase.data.util.Condition
import gtr.adam.hwbase.feature.HWEvent
import gtr.adam.hwbase.feature.HWViewModel
import gtr.adam.hwbase.feature.imageProxyToBitmap
import gtr.adam.hwbase.ui.common.CameraController
import gtr.adam.hwbase.ui.common.ColorSelectDialog
import gtr.adam.hwbase.ui.model.HWModelUI
import gtr.adam.hwbase.ui.util.decodeAndFixOrientation
import gtr.adam.hwbase.ui.util.existsImageFile
import kotlin.random.Random

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun  HWDetailScreen(
    carId: Long?,
    onBack: () -> Unit,
    viewModel: HWViewModel
){

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        if (carId != null) {
            viewModel.onEvent(HWEvent.LoadSelectedCar(carId))
        } else {
            viewModel.onEvent(HWEvent.SetSelectedCar(
                HWModelUI(
                    condition = state.hwData.selectedCar.condition)
                )
            )
        }
    }

    Column (
        modifier = Modifier
            .padding(10.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        LazyColumn (
            modifier = Modifier.weight(9f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.5f)
                        .clip(RoundedCornerShape(5.dp))
                        .background(Color.Gray),
                    contentAlignment = Alignment.Center
                ) {
                    if (state.hwData.cameraView) {
                        CameraController(
                            carId = state.hwData.selectedCar.id,
                            onImageCaptured = { path ->
                                viewModel.onEvent(HWEvent.ImageTaken(path))
                            }
                        )
                    }
                    else {
                        if (existsImageFile(state.hwData.selectedCar.path)) {
                            val bitmap = decodeAndFixOrientation(state.hwData.selectedCar.path!!)
                            Image(
                                bitmap = bitmap.asImageBitmap(),
                                contentDescription = "Car image",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(1f),
                                contentScale = ContentScale.Inside
                            )
                        }
                        Row () {
                            IconButton(
                                onClick = {
                                    viewModel.onEvent(HWEvent.ShowCamera(true))
                                }
                            ) {
                                Icon(Icons.Outlined.PhotoCamera, contentDescription = "Take Picture")
                            }
                            if (state.hwData.selectedCar.path != null) {
                                IconButton(
                                    onClick = {
                                        viewModel.onEvent(HWEvent.DeleteImage(state.hwData.selectedCar.path.toString()))
                                    }
                                ) {
                                    Icon(
                                        Icons.Outlined.Delete,
                                        contentDescription = "Delete Picture"
                                    )
                                }
                            }
                        }
                    }
                }
            }
            item {
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    value = state.hwData.selectedCar.brand,
                    onValueChange = {viewModel.onEvent(HWEvent.UpdateSelectedCar(brand = it))},
                    label = { Text("Brand") },

                    colors = OutlinedTextFieldDefaults.colors().copy(

                    )
                )
            }
            item {
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    value = state.hwData.selectedCar.model,
                    onValueChange = {viewModel.onEvent(HWEvent.UpdateSelectedCar(model = it))},
                    label = { Text("Model") },
                    colors = OutlinedTextFieldDefaults.colors().copy(

                    )
                )
            }
            item {
                Row(
                    modifier = Modifier
                        .height(60.dp)
                        .padding(top = 5.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    /*OutlinedButton(
                        modifier = Modifier.weight(2f),
                        shape = RoundedCornerShape(5.dp),
                        onClick = { viewModel.onEvent(HWEvent.ExpandConditionMenu(true))  }
                    ) {
                        Row (
                            modifier = Modifier
                                .padding(5.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = state.hwData.selectedCar.condition.toString())
                            Icon(
                                modifier = Modifier
                                    .fillMaxHeight(1f)
                                    .aspectRatio(1f),
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = "Condition"
                            )
                        }
                        DropdownMenu(
                            modifier = Modifier,
                            expanded = state.hwData.conditionExpanded,
                            onDismissRequest = { viewModel.onEvent(HWEvent.ExpandConditionMenu(false)) },
                        ) {
                            repeat(Condition.entries.size){ index ->
                                val condition = Condition.entries[index]
                                DropdownMenuItem(
                                    text = { Text(condition.toString()) },
                                    onClick = {
                                        viewModel.onEvent(HWEvent.UpdateSelectedCar(condition = condition))
                                        viewModel.onEvent(HWEvent.ExpandConditionMenu(false))
                                    }
                                )
                            }
                        }
                    }*/

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(5.dp))
                            .fillMaxHeight()
                            .weight(1f)
                            .background(state.hwData.selectedCar.color)
                            .border(3.dp, Color.Black, RoundedCornerShape(5.dp))
                            .clickable {
                                viewModel.onEvent(HWEvent.ShowColorSelector(true))
                            }
                    ){}
                }
            }
            item {
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    value = state.hwData.selectedCar.edition,
                    onValueChange = {viewModel.onEvent(HWEvent.UpdateSelectedCar(edition = it))},
                    label = { Text("Edition") },

                    colors = OutlinedTextFieldDefaults.colors().copy(

                    )
                )
            }
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    for (tag in state.hwData.selectedCarTags) {
                        FilterChip(
                            onClick = { viewModel.onEvent(HWEvent.SetTagCompletion(tag.tagId))},
                            label = {
                                Text(tag.name)
                            },
                            selected = tag.isCompleted,
                            leadingIcon =
                                {
                                    Icon(
                                        imageVector = Icons.Filled.Close,
                                        contentDescription = "Done icon",
                                        modifier = Modifier.size(FilterChipDefaults.IconSize)
                                    )
                                },
                        )
                    }
                }
            }
            item {
                HorizontalDivider()
            }
            item {
                FlowRow(
                    modifier = Modifier.padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    for (tag in state.hwData.allCarTags) {
                        FilterChip(
                            onClick = { viewModel.onEvent(HWEvent.AddTagToCar(tag.tagId)) },
                            label = {
                                Text(tag.name)
                            },
                            selected = false,
                            leadingIcon = if (false) {
                                {
                                    Icon(
                                        imageVector = Icons.Filled.Done,
                                        contentDescription = "Done icon",
                                        modifier = Modifier.size(FilterChipDefaults.IconSize)
                                    )
                                }
                            } else {
                                null
                            },
                        )
                    }
                    FilterChip(
                        onClick = { viewModel.onEvent(HWEvent.AddNewTag("penis" + Random.nextInt()%100)) },
                        label = {
                            Text("New Mod")
                        },
                        selected = false,
                        leadingIcon =
                            {
                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = "Add icon",
                                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                                )
                            },
                    )
                }
            }
            item {
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    value = state.hwData.selectedCar.description,
                    onValueChange = {viewModel.onEvent(HWEvent.UpdateSelectedCar(description = it))},
                    label = { Text("Description") },
                    colors = OutlinedTextFieldDefaults.colors().copy(

                    )
                )
            }
        }
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 20.dp)
                    .height(60.dp),
                onClick = {
                    viewModel.onEvent(HWEvent.CancelImage(state.hwData.selectedCar.path))
                    onBack()
                },
                shape = RoundedCornerShape(5.dp)
            ) {
                Text(text = "Cancel")
            }
            Button(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 20.dp)
                    .height(60.dp),
                onClick = {
                    viewModel.onEvent(HWEvent.SaveSelectedCar)
                    onBack()
                          },
                shape = RoundedCornerShape(5.dp)
            ) {
                Text(text = "Save")
            }
        }
    }

    if (state.hwData.showColorDialog){
        ColorSelectDialog(
            initialColor = state.hwData.selectedCar.color,
            onSubmitButtonClick = { color -> viewModel.onEvent(HWEvent.UpdateSelectedCar(color = color)) },
            onDismissRequest = { viewModel.onEvent(HWEvent.ShowColorSelector(false)) }
        )
    }
}