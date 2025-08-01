package gtr.adam.hwbase.feature.HWListScreen

import android.util.Log
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import gtr.adam.hwbase.feature.HWViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.unit.dp
import gtr.adam.hwbase.feature.HWEvent
import gtr.adam.hwbase.ui.common.HWCard
import gtr.adam.hwbase.ui.common.HWSearchBar
import java.nio.file.WatchEvent

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HWListScreen(
    owned: Boolean,
    onDetails: (Long) -> Unit,
    viewModel: HWViewModel
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(HWEvent.ExpandItem(null))
        viewModel.onEvent(HWEvent.SetOwned(owned))
        viewModel.onEvent(HWEvent.LoadList(query = state.hwData.query))
    }

    Column (
        modifier = Modifier.fillMaxSize()
    ) {
        HWSearchBar(
            modifier = Modifier,
            initialValue = state.hwData.query,
            onSearch = { query ->
                viewModel.onEvent(HWEvent.ChangeQuery(query))
                viewModel.onEvent(HWEvent.LoadList(query))
            },
            onQueryChange = {query ->
                viewModel.onEvent(HWEvent.ChangeQuery(query))
                viewModel.onEvent(HWEvent.LoadList(query))
            },
            searchResults = state.hwData.hwCars.map { it.brand }.toSet().toList()
        )

        LazyColumn (
            modifier = Modifier
        ){
            item {
                Spacer(modifier = Modifier.padding(top = 5.dp))
            }
            items(state.hwData.hwCars.size) { index ->
                val i = index
                HWCard(
                    modifier = Modifier
                        .height(110.dp)
                        .padding(horizontal = 10.dp)
                        .padding(vertical = 5.dp)
                    ,
                    HWcar = state.hwData.hwCars[index],
                    expanded = i == state.hwData.expanded,
                    owned = owned,
                    onClick = {
                        onDetails(state.hwData.hwCars[index].id!!)
                    },
                    onLongClick = {
                        viewModel.onEvent(HWEvent.ExpandItem(i))
                        Log.d("xd expand", (i == state.hwData.expanded).toString())
                    },
                    onDelete = {
                        viewModel.onEvent(HWEvent.ExpandItem(i))
                        viewModel.onEvent(HWEvent.DeleteCar(state.hwData.hwCars[index]))
                    },
                    onCollect = {
                        viewModel.onEvent(HWEvent.ExpandItem(i))
                        viewModel.onEvent(HWEvent.Collect(state.hwData.hwCars[index].id!!))
                    }
                )
            }
            item {
                Spacer(modifier = Modifier.padding(bottom = 5.dp))
            }
        }
    }
}

