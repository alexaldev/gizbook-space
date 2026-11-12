package io.gizmolab.gizbookspace.feature.libraries.presentation

/**
 * Click listeners for library contact detail actions.
 */
data class LibraryContactActions(
    val onAddressClick: ((address: String, mapIntentUri: String) -> Unit)? = null,
    val onPhoneClick: ((phoneHref: String) -> Unit)? = null,
    val onEmailClick: ((emailHref: String) -> Unit)? = null,
    val onWebsiteClick: ((websiteHref: String) -> Unit)? = null,
)

/**
 * View item model representing details of a library.
 *
 * @property name The name of the library.
 * @property description Optional description of the library.
 * @property address Optional physical address (can be multi-line).
 * @property phone Optional phone display string.
 * @property phoneHref Optional tel URI for launching dialer action.
 * @property email Optional email address.
 * @property emailHref Optional mailto URI for email action.
 * @property website Optional website display text or URL.
 * @property websiteHref Optional website URL for browser or Custom Tab action.
 */
data class LibraryDetailsViewItem(
    val name: String = "",
    val description: String? = null,
    val address: String? = null,
    val phone: String? = null,
    val phoneHref: String? = phone?.takeIf { it.isNotBlank() }?.let {
        if (it.startsWith("tel:")) it else "tel:$it"
    },
    val email: String? = null,
    val emailHref: String? = email?.takeIf { it.isNotBlank() }?.let {
        if (it.startsWith("mailto:")) it else "mailto:$it"
    },
    val website: String? = null,
    val websiteHref: String? = website?.takeIf { it.isNotBlank() },
) {
    /**
     * Map intent URI string formatted as `geo:0,0?q=<address>`.
     */
    val mapIntentUri: String?
        get() = address?.takeIf { it.isNotBlank() }?.let { "geo:0,0?q=$it" }

    fun hasContactInfo(): Boolean {
        return listOf(address, phone, email, website).any { !it.isNullOrBlank() }
    }
}
