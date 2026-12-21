package com.socialtap.android

internal fun oauthDeviceName(model: String?): String {
    val label = model.orEmpty().replace(Regex("[^A-Za-z0-9._()-]+"), " ").trim().take(64).trimEnd()
    return label.takeIf { it.any(Char::isLetterOrDigit) && !it.equals("unknown", true) }
        ?: "Android device"
}
