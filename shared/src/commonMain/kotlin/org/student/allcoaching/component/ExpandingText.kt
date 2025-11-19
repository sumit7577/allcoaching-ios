package org.student.allcoaching.component

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextGranularity.Companion.Character
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import network.chaintech.sdpcomposemultiplatform.sdp
import org.student.allcoaching.ui.theme.primaryLight
import kotlin.math.min

private const val MINIMIZED_MAX_LINES = 8

/* @param showMoreText The text to display for "... Show More" button.
* @param showMoreStyle The SpanStyle for "... Show More" button.
* @param showLessText The text to display for "Show Less" button.
* @param showLessStyle The SpanStyle for "Show Less" button.
* @param textAlign The alignment of the text.
* @param fontSize The font size of the text.
*/
@Composable
fun ExpandingText(
    modifier: Modifier = Modifier,
    text: String,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    minLines:Int = MINIMIZED_MAX_LINES,
    onExpandedChange: (Boolean) -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }
    var clickable by remember { mutableStateOf(false) }
    var lastCharIndex by remember { mutableStateOf(0) }

    val endOfTitle = if (isExpanded) " Show Less" else " Read More"

    val annotatedText = buildAnnotatedString {
        if (clickable) {
            if (isExpanded) {
                withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.onBackground)){
                    append(text)
                    append(" ")
                }
                pushStringAnnotation(tag = "expand", annotation = "toggle")
                withStyle(style = SpanStyle(color = primaryLight, fontWeight = FontWeight.Bold)) {
                    append("Show Less")
                }
                pop()
            } else {
                val adjustedText = text.substring(0, lastCharIndex)
                    .dropLast(endOfTitle.length)
                    .dropLastWhile { it == ' ' || it == '.' }
                withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.onBackground)){
                    append(adjustedText.trimEnd())
                    append("... ")
                }
                pushStringAnnotation(tag = "expand", annotation = "toggle")
                withStyle(style = SpanStyle(color = primaryLight, fontWeight = FontWeight.Bold)) {
                    append("Read More")
                }
                pop()
            }
        } else {
            append(text)
        }
    }

    ClickableText(
        text = annotatedText,
        style = style,
        maxLines = if (isExpanded) Int.MAX_VALUE else minLines,
        onTextLayout = {
            if (!isExpanded && it.hasVisualOverflow) {
                clickable = true
                lastCharIndex = it.getLineEnd(minLines - 1)
            }
        },
        onClick = { offset ->
            annotatedText.getStringAnnotations(tag = "expand", start = offset, end = offset)
                .firstOrNull()?.let {
                    isExpanded = !isExpanded
                    onExpandedChange(isExpanded)
                }
        },
        modifier = Modifier.animateContentSize(),
    )
}


/*@Composable
fun ExpandingText(
    modifier: Modifier = Modifier,
    text: String,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    minLines:Int = MINIMIZED_MAX_LINES,
    onExpandedChange: (Boolean) -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }
    var textLayoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }
    var isClickable by remember { mutableStateOf(false) }
    var finalText by remember { mutableStateOf(text) }

    val endOfTitle =
        if (isExpanded) "Show Less" else "Read More"

    LaunchedEffect(textLayoutResult) {
        if (textLayoutResult == null) return@LaunchedEffect

        when {
            isExpanded -> {
                finalText = "$text $endOfTitle"
            }

            !isExpanded && textLayoutResult!!.hasVisualOverflow -> {
                val lastCharIndex = textLayoutResult!!.getLineEnd(minLines - 2)
                val showMoreString = "... $endOfTitle"
                val adjustedText = text
                    .substring(startIndex = 0, endIndex = lastCharIndex)
                    .dropLast(showMoreString.length)
                    .dropLastWhile { it == ' ' || it == '.' }

                finalText = "${adjustedText.substring(0,20)}$showMoreString"
                println("value ${finalText}")

                isClickable = true
            }
        }
    }
    println("value ${finalText}")

    Text(
        text = finalText,
        maxLines = if (isExpanded) Int.MAX_VALUE else minLines,
        style = style,
        onTextLayout = { textLayoutResult = it },
        modifier = modifier
            .clickable(enabled = isClickable) {
                isExpanded = !isExpanded
                onExpandedChange(isExpanded)
            }
            .animateContentSize()
            .padding(6.sdp),
    )
}*/

@Composable
fun ExpandableText(
    text: String,
    modifier: Modifier = Modifier,
    collapsedMaxLines: Int = 2,
    onReadMore: () -> Unit
) {
    val annotatedText = buildAnnotatedString {
        append(text)
        append(" ")
        withStyle(style = SpanStyle(color = Color.Blue, fontWeight = FontWeight.SemiBold)) {
            append("more...")
        }
        addStringAnnotation(
            tag = "MORE_TAG",
            annotation = "read_more",
            start = this.length - 10,
            end = this.length
        )
    }

    ClickableText(
        text = annotatedText,
        modifier = modifier,
        maxLines = collapsedMaxLines,
        overflow = TextOverflow.Ellipsis,
        style = MaterialTheme.typography.labelMedium.copy(
            fontWeight = FontWeight.Normal,
            color = Color.Gray
        ),
        onClick = { offset ->
            annotatedText.getStringAnnotations("MORE_TAG", start = offset, end = offset)
                .firstOrNull()?.let {
                    onReadMore()
                }
        }
    )
}