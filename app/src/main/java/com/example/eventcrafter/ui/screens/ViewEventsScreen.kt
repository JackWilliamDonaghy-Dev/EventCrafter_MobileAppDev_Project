package com.example.eventcrafter.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eventcrafter.data.Event
import com.example.eventcrafter.ui.AppViewModelProvider
import com.example.eventcrafter.ui.viewmodels.EventListViewModel

@Composable
fun ViewEventsScreen(
    onAddEditEvent: () -> Unit,
    viewModel: EventListViewModel = viewModel(factory = AppViewModelProvider.Factory),
    onEventClick: (Int) -> Unit
){
    val eventListUiState by viewModel.eventListUiState.collectAsState()
    Column {
        Text("Event List Screen")
        Text("Number of Events - ${eventListUiState.eventList.size}")
        EventList(
            eventList = eventListUiState.eventList,
            onEventClick = { onEventClick(it.id) },
            modifier = Modifier.padding(horizontal = 8.dp),

            )
    }
}

@Composable
private fun EventList(
    eventList: List<Event>,
    onEventClick: (Event) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
    ) {
        items(items = eventList, key = { it.id }) { event ->
            EventCard(event = event,
                modifier = Modifier
                    .padding(8.dp)
                    .clickable { onEventClick(event) })
        }
    }
}

@Composable
private fun EventCard(
    event: Event, modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = event.name,
                    style = MaterialTheme.typography.titleLarge,
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = "${event.givenDuration} min",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}