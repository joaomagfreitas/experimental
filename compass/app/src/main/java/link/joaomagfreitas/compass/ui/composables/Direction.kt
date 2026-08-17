package link.joaomagfreitas.compass.ui.composables

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import link.joaomagfreitas.compass.model.Direction

@Composable
fun DirectionLetter(direction: Direction, modifier: Modifier = Modifier) {
    AnimatedContent(
        targetState = direction,
        transitionSpec = {
            fadeIn() togetherWith fadeOut()
        },
    ) { targetDirection ->
        Text(
            color = Color.Black,
            style = TextStyle(fontSize = 196.sp, fontWeight = FontWeight.Black),
            text = targetDirection.letter(),
            modifier = modifier,
        )
    }
}