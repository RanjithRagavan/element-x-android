/*
 * Copyright (c) 2026 Element Creations Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.features.messages.impl.attachments.preview

import androidx.compose.ui.unit.dp

/**
 * Shared by the crop and markup screens so their controls land at the same height as each other and
 * as the preview's composer. The design gives all three bottom regions 98dp, of which the last 28dp
 * is the home indicator — that part comes from the navigation bar inset at runtime, leaving this.
 */
internal val MediaEditorBottomBarHeight = 70.dp

/** The horizontal inset of the controls, which the design sets per screen. */
internal val MarkupBottomBarHorizontalPadding = 16.dp
internal val CropBottomBarHorizontalPadding = 24.dp
