package com.halil.ozel.recyclerviewsample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.halil.ozel.recyclerviewsample.ui.theme.RecyclerViewSampleTheme
import dagger.hilt.android.AndroidEntryPoint
import java.time.LocalDate

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: PersonViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            RecyclerViewSampleTheme {
                val people by viewModel.people.collectAsStateWithLifecycle()
                ArtistApp(people)
            }
        }
    }
}

@Composable
private fun ArtistApp(people: List<Person>) {
    var selectedName by rememberSaveable { mutableStateOf<String?>(null) }
    val selected = people.find { it.fullName == selectedName }
    val screens = rememberSaveableStateHolder()

    BackHandler(enabled = selected != null) { selectedName = null }

    if (selected == null) {
        // Keeps the scroll position and the sort order while a detail is open.
        screens.SaveableStateProvider("list") {
            PersonList(people, onItemClick = { selectedName = it.fullName })
        }
    } else {
        PersonDetail(selected, onBack = { selectedName = null })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonList(people: List<Person>, onItemClick: (Person) -> Unit) {
    var sortOption by rememberSaveable { mutableStateOf<SortOption?>(null) }
    val sortedPeople = remember(people, sortOption) { people.sortedWith(sortOption) }
    val listState = rememberLazyListState()
    var shownOption by rememberSaveable { mutableStateOf<SortOption?>(null) }

    // Start at the top after a new sort order, but not when the list comes back from a detail.
    LaunchedEffect(sortOption) {
        if (sortOption != shownOption) {
            shownOption = sortOption
            listState.scrollToItem(0)
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Artists") }) }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SortOption.entries.forEach { option ->
                    FilterChip(
                        selected = option == sortOption,
                        onClick = { sortOption = option.takeIf { it != sortOption } },
                        label = { Text(option.label) }
                    )
                }
            }
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    bottom = innerPadding.calculateBottomPadding()
                )
            ) {
                items(sortedPeople, key = { it.fullName }) { person ->
                    CustomItem(person = person, onClick = { onItemClick(person) })
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonDetail(person: Person, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(person.fullName) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            AsyncImage(
                model = person.imageUrl,
                contentDescription = person.fullName,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )
            Text(text = "\uD83D\uDC64 Name: ${person.fullName}")
            Text(text = "\uD83C\uDF82 Age: ${person.ageOn(LocalDate.now())}")
            Text(text = "\uD83C\uDF0D ${person.nation} ${nationToFlag(person.nation)}")
            Text(text = "${genreToEmoji(person.musicType)} ${person.musicType}")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PersonListPreview() {
    RecyclerViewSampleTheme {
        PersonList(
            listOf(
                Person(
                    firstName = "Preview",
                    lastName = "User",
                    birthDate = "2000-01-01",
                    nation = "USA",
                    musicType = "Pop",
                    imageUrl = ""
                )
            ),
            onItemClick = {}
        )
    }
}
