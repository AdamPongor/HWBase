package gtr.adam.hwbase.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.traversalIndex
import androidx.compose.ui.unit.dp
import kotlin.math.min

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HWSearchBar(
    modifier: Modifier = Modifier,
    initialValue: String = "",
    onSearch: (String) -> Unit = {},
    onQueryChange: (String) -> Unit = {},
    searchResults: List<String> = emptyList(),
) {
    // Controls expansion state of the search bar
    var expanded by rememberSaveable { mutableStateOf(false) }
    val textFieldState = rememberTextFieldState(initialValue)

    val resultsSize = min(searchResults.size, 5) * 55
    val searchbarSize = 70.dp

    Box(
        modifier
            .fillMaxWidth()
            .heightIn(min = searchbarSize, max = searchbarSize + resultsSize.dp)
            .semantics { isTraversalGroup = true }
    ) {
        SearchBar(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .semantics { traversalIndex = 0f }
                .padding(0.dp),
            inputField = {
                SearchBarDefaults.InputField(
                    modifier = Modifier.padding(0.dp).windowInsetsPadding(WindowInsets(top = 0.dp, left = 0.dp, right = 0.dp)),
                    query = textFieldState.text.toString(),
                    onQueryChange = {
                        onQueryChange(it)
                        textFieldState.edit { replace(0, length, it) }
                                    },
                    onSearch = {
                        onSearch(textFieldState.text.toString())
                        expanded = false
                    },
                    expanded = expanded,
                    onExpandedChange = { expanded = it },
                    placeholder = { Text("Search") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                    trailingIcon = {
                        Icon(
                            modifier = Modifier.clickable(
                                onClick = {
                                    onQueryChange("")
                                    textFieldState.edit { replace(0, length, "") }
                                } ),
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Search")
                    },
                )
            },
            expanded = expanded,
            onExpandedChange = { expanded = it },
            shape = RoundedCornerShape(10.dp),
            windowInsets = WindowInsets(top = 0.dp, left = 0.dp, right = 0.dp)
        ) {
            // Display search results in a scrollable column
            Column(Modifier.verticalScroll(rememberScrollState())) {
                searchResults.forEach { result ->
                    ListItem(
                        headlineContent = { Text(result) },
                        modifier = Modifier
                            .clickable {
                                onQueryChange(result)
                                textFieldState.edit { replace(0, this.length, result) }
                                expanded = false
                            }
                            .fillMaxWidth()
                            .height(55.dp)
                    )
                }
            }
        }
    }
}