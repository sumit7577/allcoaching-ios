package org.student.allcoaching.common.htmlViewer

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun HtmlRenderer(htmlContent:String,modifier: Modifier = Modifier)