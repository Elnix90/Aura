package org.elnix.aura.ui.helpers.settings

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.elnix90.shared.ui.dragon.components.DragonGroupScope
import io.github.elnix90.shared.ui.dragon.text.TextWithDescription
import org.elnix.aura.base.utils.CopyPasteUtils.copyToClipboard
import org.elnix.aura.i18n.R

@Composable
fun DragonGroupScope.ContributorItem(
    name: String,
    @DrawableRes imageRes: Int,
    description: String? = null,
    githubUrl: String
) {
    val ctx = LocalContext.current
    val uriHandler = LocalUriHandler.current
    Row(
        modifier = Modifier
            .dragonSettingGroup {
                combinedClickable(
                    onLongClick = { ctx.copyToClipboard(githubUrl) },
                    onClick = { uriHandler.openUri(githubUrl) }
                )
            },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = stringResource(R.string.profile_picture, name),
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Fit
        )

        TextWithDescription(
            text = name,
            description = description,
            modifier = Modifier
                .weight(1f)
        )

        Icon(
            painter = painterResource(R.drawable.open_in_new),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
    }
}
