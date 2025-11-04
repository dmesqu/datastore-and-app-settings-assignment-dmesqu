package edu.farmingdale.datastoredemo.ui

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.farmingdale.datastoredemo.R
import edu.farmingdale.datastoredemo.data.local.LocalEmojiData

@Composable
fun EmojiReleaseApp(
    emojiViewModel: EmojiScreenViewModel = viewModel(factory = EmojiScreenViewModel.Factory)
) {
    val uiState by emojiViewModel.uiState.collectAsState() //collect StateFlow for recomposition
    EmojiScreen(
        uiState = uiState,
        selectLayout = emojiViewModel::selectLayout,
        setDarkTheme = emojiViewModel::setDarkTheme
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EmojiScreen(
    uiState: EmojiReleaseUiState,
    selectLayout: (Boolean) -> Unit,
    setDarkTheme: (Boolean) -> Unit
) {
    val ctx = LocalContext.current
    val isLinearLayout = uiState.isLinearLayout

    //labels for toasts
    val explanations = remember {
        mapOf(
            "😀" to "Grinning Face","😃" to "Grinning Face with Big Eyes","😄" to "Grinning Face with Smiling Eyes",
            "😁" to "Beaming Face with Smiling Eyes","😆" to "Grinning Squinting Face","😅" to "Grinning Face with Sweat",
            "😂" to "Face with Tears of Joy","🤣" to "Rolling on the Floor Laughing","😊" to "Smiling Face with Smiling Eyes",
            "😇" to "Smiling Face with Halo","🙂" to "Slightly Smiling Face","🙃" to "Upside-Down Face",
            "😉" to "Winking Face","😌" to "Relieved Face","😍" to "Smiling Face with Heart-Eyes",
            "🥰" to "Smiling Face with Hearts","😘" to "Face Blowing a Kiss","😗" to "Kissing Face",
            "😙" to "Kissing Face with Smiling Eyes","😚" to "Kissing Face with Closed Eyes","😋" to "Face Savoring Food",
            "😛" to "Face with Tongue","😝" to "Squinting Face with Tongue","😜" to "Winking Face with Tongue",
            "🤪" to "Zany Face","🤨" to "Face with Raised Eyebrow","🧐" to "Face with Monocle","🤓" to "Nerd Face",
            "😎" to "Smiling Face with Sunglasses","🤩" to "Star-Struck","🥳" to "Partying Face","😏" to "Smirking Face",
            "😒" to "Unamused Face","😞" to "Disappointed Face","😔" to "Pensive Face","😟" to "Worried Face",
            "😕" to "Confused Face","🙁" to "Slightly Frowning Face","☹️" to "Frowning Face","😣" to "Persevering Face",
            "😖" to "Confounded Face","😫" to "Tired Face","😩" to "Weary Face","🥺" to "Pleading Face","😢" to "Crying Face",
            "😭" to "Loudly Crying Face","😤" to "Face with Steam From Nose","😠" to "Angry Face","😡" to "Pouting Face",
            "🤬" to "Face with Symbols on Mouth","😈" to "Smiling Face with Horns","👿" to "Angry Face with Horns",
            "💀" to "Skull","☠️" to "Skull and Crossbones","💩" to "Pile of Poo","🤡" to "Clown Face",
            "👹" to "Ogre","👺" to "Goblin","👻" to "Ghost","👽" to "Alien","👾" to "Alien Monster","🤖" to "Robot",
            "😺" to "Grinning Cat","😸" to "Grinning Cat with Smiling Eyes","😹" to "Cat with Tears of Joy",
            "😻" to "Smiling Cat with Heart-Eyes","😼" to "Cat with Wry Smile","😽" to "Kissing Cat","🙀" to "Weary Cat",
            "😿" to "Crying Cat","😾" to "Pouting Cat","🙈" to "See-No-Evil Monkey","🙉" to "Hear-No-Evil Monkey",
            "🙊" to "Speak-No-Evil Monkey","💋" to "Kiss Mark","💌" to "Love Letter","💘" to "Heart with Arrow",
            "💝" to "Heart with Ribbon","💖" to "Sparkling Heart","💗" to "Growing Heart","💓" to "Beating Heart",
            "💞" to "Revolving Hearts","💕" to "Two Hearts","💟" to "Heart Decoration","❣️" to "Heart Exclamation",
            "👍" to "Thumbs Up","👎" to "Thumbs Down","✊" to "Raised Fist","👊" to "Oncoming Fist","✌️" to "Victory Hand"
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.top_bar_name)) },
                actions = {
                    IconButton(onClick = { selectLayout(!isLinearLayout) }) {
                        Icon(
                            painter = painterResource(uiState.toggleIcon),
                            contentDescription = stringResource(uiState.toggleContentDescription),
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    //writes new theme value, MainActivity observes and reapplies theme
                    Switch(
                        checked = uiState.isDarkTheme,
                        onCheckedChange = setDarkTheme
                    )
                },
                colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.inversePrimary
                )
            )
        }
    ) { innerPadding ->
        val modifier = Modifier
            .padding(
                top = dimensionResource(R.dimen.padding_medium),
                start = dimensionResource(R.dimen.padding_medium),
                end = dimensionResource(R.dimen.padding_medium),
            )

        @Composable
        fun EmojiCard(emoji: String) {
            val label = explanations[emoji] ?: "You tapped $emoji"
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.clickable {
                    Toast.makeText(ctx, "$emoji  –  $label", Toast.LENGTH_SHORT).show()
                }
            ) {
                Text(
                    text = emoji,
                    fontSize = 50.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(dimensionResource(R.dimen.padding_medium)),
                    textAlign = TextAlign.Center
                )
            }
        }

        if (isLinearLayout) {
            LazyColumn(
                modifier = modifier.fillMaxWidth(),
                contentPadding = innerPadding,
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
            ) {
                items(LocalEmojiData.EmojiList, key = { it }) { e -> EmojiCard(e) }
            }
        } else {
            LazyVerticalGrid(
                modifier = modifier,
                columns = GridCells.Fixed(3),
                contentPadding = innerPadding,
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium)),
                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
            ) {
                items(LocalEmojiData.EmojiList, key = { it }) { e ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier
                            .height(110.dp)
                            .clickable {
                                val label = explanations[e] ?: "You tapped $e"
                                Toast.makeText(ctx, "$e  –  $label", Toast.LENGTH_SHORT).show()
                            },
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Text(
                            text = e, fontSize = 50.sp,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .fillMaxHeight()
                                .wrapContentHeight(Alignment.CenterVertically)
                                .padding(dimensionResource(R.dimen.padding_small))
                                .align(Alignment.CenterHorizontally),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}
