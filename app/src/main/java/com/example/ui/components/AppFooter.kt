package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

private const val PRODUCTION_URL = "https://notbtguy.vercel.app"
private const val INSTAGRAM_URL = "https://instagram.com/thatbtmedico"

/**
 * Quiet end-of-content credit: "a bt production" on the left, the Instagram glyph on the right.
 * Both open in the system browser. Sits inside the scroll, never floating over content.
 */
@Composable
fun AppFooter(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.58f)

    fun openInBrowser(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        runCatching { context.startActivity(intent) }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 30.dp, bottom = 16.dp, start = 2.dp, end = 2.dp)
            .testTag("app_footer"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = "a bt production",
            style = MaterialTheme.typography.bodySmall,
            color = tint,
            modifier = Modifier
                .clickable { openInBrowser(PRODUCTION_URL) }
                .padding(vertical = 6.dp, horizontal = 2.dp)
                .testTag("footer_production_link"),
        )
        InstagramGlyph(
            tint = tint,
            modifier = Modifier
                .clickable { openInBrowser(INSTAGRAM_URL) }
                .padding(8.dp)
                .semantics { contentDescription = "Instagram, thatbtmedico" }
                .testTag("footer_instagram_link"),
        )
    }
}

/**
 * Instagram mark drawn as vector paths so it stays crisp at any density without an icon dependency.
 */
@Composable
private fun InstagramGlyph(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.size(17.dp)) {
        val stroke = size.minDimension * 0.088f
        val inset = stroke / 2f
        drawRoundRect(
            color = tint,
            topLeft = Offset(inset, inset),
            size = Size(size.width - stroke, size.height - stroke),
            cornerRadius = CornerRadius(size.minDimension * 0.29f, size.minDimension * 0.29f),
            style = Stroke(width = stroke),
        )
        drawCircle(
            color = tint,
            radius = size.minDimension * 0.21f,
            center = Offset(size.width / 2f, size.height / 2f),
            style = Stroke(width = stroke),
        )
        drawCircle(
            color = tint,
            radius = size.minDimension * 0.062f,
            center = Offset(size.width * 0.748f, size.height * 0.252f),
        )
    }
}
