package com.kin.easynotes.presentation.components.markdown

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink

private val mdLink = Regex("""\[([^\]]+)]\((https?://[^\s)]+)\)""")

fun linked(text: String, weight: FontWeight = FontWeight.Normal): AnnotatedString = buildAnnotatedString {
    var last = 0
    mdLink.findAll(text).forEach {
        append(buildString(text.substring(last, it.range.first), weight))
        val style = TextLinkStyles(SpanStyle(textDecoration = TextDecoration.Underline))
        withLink(LinkAnnotation.Url(it.groupValues[2], style)) { append(it.groupValues[1]) }
        last = it.range.last + 1
    }
    append(buildString(text.substring(last), weight))
}
