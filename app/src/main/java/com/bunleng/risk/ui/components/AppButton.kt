package com.bunleng.risk.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bunleng.risk.R
import com.bunleng.risk.ui.theme.RiskTheme
import com.bunleng.risk.ui.theme.Sizes
import com.bunleng.risk.ui.theme.Spacing

/* -------------------------------------------------------------------------- */
/*  Variants, sizes, colors (colors come from RiskTheme, so light/dark aware)  */
/* -------------------------------------------------------------------------- */

enum class AppButtonVariant { Filled, Tonal, Outlined, Inverse }

enum class AppButtonSize(
    val minHeight: Dp,
    val horizontalPadding: Dp,
    val iconSize: Dp,
    val gap: Dp,
    val fontSize: TextUnit,
) {
    Small(minHeight = Sizes.buttonSm, horizontalPadding = Spacing.md, iconSize = Sizes.iconSm, gap = 6.dp, fontSize = 14.sp),
    Medium(minHeight = Sizes.buttonMd, horizontalPadding = 20.dp, iconSize = Sizes.iconMd, gap = Spacing.xs, fontSize = 14.sp),
    Large(minHeight = Sizes.buttonLg, horizontalPadding = Spacing.lg, iconSize = Sizes.iconLg, gap = Spacing.xs, fontSize = 16.sp), // Figma default
}

@Immutable
data class AppButtonColors(
    val container: Color,
    val content: Color,
    val border: Color? = null,
) {
    val disabledContainer: Color get() = container.copy(alpha = 0.4f)
    val disabledContent: Color get() = content.copy(alpha = 0.5f)
    val disabledBorder: Color? get() = border?.copy(alpha = 0.5f)
}

object AppButtonDefaults {
    val Shape: Shape = CircleShape
    val BorderWidth: Dp = Sizes.borderThick

    @Composable
    fun colors(variant: AppButtonVariant): AppButtonColors {
        val scheme = MaterialTheme.colorScheme
        return when (variant) {
            AppButtonVariant.Filled -> AppButtonColors(scheme.primary, scheme.onPrimary)
            AppButtonVariant.Tonal -> AppButtonColors(scheme.surfaceContainerHigh, scheme.onSurface)
            AppButtonVariant.Outlined -> AppButtonColors(scheme.surface, scheme.onSurface, scheme.outline)
            AppButtonVariant.Inverse -> AppButtonColors(scheme.inverseSurface, scheme.inverseOnSurface)
        }
    }

    /** Figma "Label" style: DM Sans SemiBold, 16.sp on Large buttons. */
    @Composable
    fun textStyle(size: AppButtonSize): TextStyle =
        MaterialTheme.typography.labelLarge.copy(fontSize = size.fontSize, lineHeight = size.fontSize * 1.4f)
}

/* -------------------------------------------------------------------------- */
/*  1) Core button: any content in a slot                                      */
/* -------------------------------------------------------------------------- */

@Composable
fun AppButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AppButtonVariant = AppButtonVariant.Filled,
    size: AppButtonSize = AppButtonSize.Large,
    enabled: Boolean = true,
    loading: Boolean = false,
    colors: AppButtonColors = AppButtonDefaults.colors(variant),
    shape: Shape = AppButtonDefaults.Shape,
    contentPadding: PaddingValues = PaddingValues(horizontal = size.horizontalPadding),
    content: @Composable RowScope.() -> Unit,
) {
    val borderColor = if (enabled) colors.border else colors.disabledBorder

    Button(
        onClick = { if (!loading) onClick() },
        modifier = modifier.heightIn(min = size.minHeight),
        enabled = enabled,
        shape = shape,
        border = borderColor?.let { BorderStroke(AppButtonDefaults.BorderWidth, it) },
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.container,
            contentColor = colors.content,
            disabledContainerColor = colors.disabledContainer,
            disabledContentColor = colors.disabledContent,
        ),
        elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp, 0.dp, 0.dp, 0.dp), // flat, like Figma
        contentPadding = contentPadding,
    ) {
        // Content stays in the layout while loading, so the button never changes size.
        Box(contentAlignment = Alignment.Center) {
            Row(
                modifier = Modifier.alpha(if (loading) 0f else 1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(size.gap, Alignment.CenterHorizontally),
                content = content,
            )
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(size.iconSize - Spacing.xxs),
                    strokeWidth = 2.dp,
                    color = LocalContentColor.current,
                )
            }
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  2) Text with optional icons from res/drawable                              */
/* -------------------------------------------------------------------------- */

/**
 * AppButton(text = "Start my day", onClick = { }, trailingIcon = painterResource(R.drawable.ic_arrow_right))
 */
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AppButtonVariant = AppButtonVariant.Filled,
    size: AppButtonSize = AppButtonSize.Large,
    enabled: Boolean = true,
    loading: Boolean = false,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
    textStyle: TextStyle = AppButtonDefaults.textStyle(size),
    colors: AppButtonColors = AppButtonDefaults.colors(variant),
    shape: Shape = AppButtonDefaults.Shape,
    fullWidth: Boolean = false,
) {
    AppButton(
        onClick = onClick,
        modifier = if (fullWidth) modifier.fillMaxWidth() else modifier,
        variant = variant,
        size = size,
        enabled = enabled,
        loading = loading,
        colors = colors,
        shape = shape,
    ) {
        leadingIcon?.let { AppButtonIcon(it, size) }
        Text(text = text, style = textStyle, maxLines = 1, overflow = TextOverflow.Ellipsis)
        trailingIcon?.let { AppButtonIcon(it, size) }
    }
}

/* -------------------------------------------------------------------------- */
/*  3) Icon-only button (circle)                                               */
/* -------------------------------------------------------------------------- */

@Composable
fun AppIconButton(
    icon: Painter,
    contentDescription: String?, // null only if decorative
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AppButtonVariant = AppButtonVariant.Filled,
    size: AppButtonSize = AppButtonSize.Large,
    enabled: Boolean = true,
    loading: Boolean = false,
    colors: AppButtonColors = AppButtonDefaults.colors(variant),
) {
    AppButton(
        onClick = onClick,
        modifier = modifier.size(size.minHeight),
        variant = variant,
        size = size,
        enabled = enabled,
        loading = loading,
        colors = colors,
        contentPadding = PaddingValues(0.dp),
    ) {
        Icon(painter = icon, contentDescription = contentDescription, modifier = Modifier.size(size.iconSize))
    }
}

@Composable
private fun AppButtonIcon(icon: Painter, size: AppButtonSize) {
    Icon(painter = icon, contentDescription = null, modifier = Modifier.size(size.iconSize))
}

/* -------------------------------------------------------------------------- */
/*  Previews                                                                   */
/* -------------------------------------------------------------------------- */

@Preview(showBackground = true, widthDp = 420, name = "Light", backgroundColor = 0xFFFBF8F3)
@Composable
private fun AppButtonPreviewLight() = AppButtonPreviewContent(darkTheme = false)

@Preview(showBackground = true, widthDp = 420, name = "Dark", backgroundColor = 0xFF14120E)
@Composable
private fun AppButtonPreviewDark() = AppButtonPreviewContent(darkTheme = true)

@Composable
private fun AppButtonPreviewContent(darkTheme: Boolean) {
    RiskTheme(darkTheme = darkTheme) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                AppButtonVariant.entries.forEach {
                    AppButton(text = "Button", onClick = {}, variant = it, size = AppButtonSize.Small)
                }
            }
            AppButton("Add task", onClick = {}, leadingIcon = painterResource(R.drawable.ic_plus))
            AppButton(
                "Continue",
                onClick = {},
                variant = AppButtonVariant.Inverse,
                trailingIcon = painterResource(R.drawable.ic_arrow_right),
            )
            AppButton("Saving", onClick = {}, fullWidth = true, loading = true)
            AppButton("Disabled", onClick = {}, variant = AppButtonVariant.Outlined, enabled = false, fullWidth = true)
            AppIconButton(
                icon = painterResource(R.drawable.ic_plus),
                contentDescription = "Add",
                onClick = {},
                variant = AppButtonVariant.Tonal,
            )
        }
    }
}
