package dev.wailin.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.wailin.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtSpaceApp(
                        modifier = Modifier
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun AppPreview() {
    ArtSpaceApp(
        modifier = Modifier
    )
}

data class ArtWork(
    @param:DrawableRes val image: Int,
    @param:StringRes val title: Int,
    @param:StringRes val photographer: Int,
    @param:StringRes val year: Int
)

val artWorksArray = listOf(
    ArtWork(
        image = R.drawable.bird,
        title = R.string.img_bird_title,
        photographer = R.string.img_bird_photographer,
        year = R.string.img_bird_year,
    ),
    ArtWork(
        image = R.drawable.goose,
        title = R.string.img_goose_title,
        photographer = R.string.img_goose_photographer,
        year = R.string.img_goose_year,
    ),
    ArtWork(
        image = R.drawable.monkey,
        title = R.string.img_monkey_title,
        photographer = R.string.img_monkey_photographer,
        year = R.string.img_monkey_year,
    ),
    ArtWork(
        image = R.drawable.owl,
        title = R.string.img_owl_title,
        photographer = R.string.img_owl_photographer,
        year = R.string.img_owl_year,
    ),
//    ArtWork(
//        image = R.drawable.squirrel,
//        title = R.string.img_squirrel_title,
//        photographer = R.string.img_squirrel_photographer,
//        year = R.string.img_squirrel_year,
//    ),
).toTypedArray()

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {
    var currentIndex by remember { mutableStateOf(0) }
    val artWork = artWorksArray.getOrNull(currentIndex) ?: artWorksArray[0]

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState()),
    ) {
        ArtWall(
            image = artWork.image,
            description = artWork.title,
            modifier = Modifier
                .widthIn(220.dp, 600.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        ArtDescriptor(
            title = artWork.title,
            photographer = artWork.photographer,
            year = artWork.year,
            modifier = Modifier
                .widthIn(220.dp, 600.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        DisplayController(
            onPreviousClick = {
                currentIndex = when {
                    currentIndex <= 0 -> artWorksArray.size - 1
                    else -> currentIndex - 1
                }
            },
            onNextClick = {
                currentIndex = when {
                    currentIndex >= artWorksArray.size - 1 -> 0
                    else -> currentIndex + 1
                }
            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun ArtWall(
    @DrawableRes image: Int,
    @StringRes description: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
    ) {
        Surface(
            color = Color.White,
            shadowElevation = 8.dp,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
        ) {
            Image(
                painter = painterResource(image),
                contentDescription = stringResource(description),
                modifier = Modifier
                    .padding(8.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
        }
    }
}

@Composable
fun ArtDescriptor(
    @StringRes title: Int,
    @StringRes photographer: Int,
    @StringRes year: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color.LightGray,
        shape = RoundedCornerShape(8.dp),
        modifier = modifier,
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center,
            modifier = modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = stringResource(title),
                fontWeight = FontWeight.Light,
                style = MaterialTheme.typography.titleLarge,
            )
            Row {
                Text(
                    text = stringResource(photographer),
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = stringResource(year),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
    }
}

@Composable
fun DisplayController(
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier,
    ) {
        Button(
            onClick = onPreviousClick,
            modifier = Modifier.width(120.dp),
        ) {
            Text("Previous")
        }
        Button(
            onClick = onNextClick,
            modifier = Modifier.width(120.dp),
        ) {
            Text("Next")
        }
    }
}