package io.gizmolab.gizbookspace.core.testing

import io.gizmolab.gizbookspace.core.model.Author
import io.gizmolab.gizbookspace.core.model.AvailabilityStatus
import io.gizmolab.gizbookspace.core.model.Book
import io.gizmolab.gizbookspace.core.model.BookCopy
import io.gizmolab.gizbookspace.core.model.Library
import io.gizmolab.gizbookspace.core.model.PublicationType
import io.gizmolab.gizbookspace.core.model.SearchResultGroup
import io.gizmolab.gizbookspace.core.ui.PublicationViewItem

@Suppress("MagicNumber")
object TestData {
    val centralLibrary = Library(id = "central", name = "Central Library", address = "1 Main Square")

    val dune =
        Book(
            id = "dune",
            title = "Dune",
            authors = listOf(Author(id = "herbert", name = "Frank Herbert")),
            addedAtEpochMillis = 2_000L,
        )

    val odyssey =
        Book(
            id = "odyssey",
            title = "The Odyssey",
            authors = listOf(Author(id = "homer", name = "Homer")),
            addedAtEpochMillis = 1_000L,
        )

    val duneCopy = BookCopy(library = centralLibrary, shelf = "SF-HER-2", isAvailable = true)

    val publicationViewItems = listOf(
        PublicationViewItem(
            id = "pub-1",
            title = "Dune",
            publicationType = PublicationType.Book,
            coverUrl = "https://images.unsplash.com/photo-1544947950-fa07a98d237f",
            searchResultGroup = SearchResultGroup.Catalogue,
            availabilityStatus = AvailabilityStatus.Available(3)
        ),
        PublicationViewItem(
            id = "pub-2",
            title = "National Geographic Vol. 102",
            publicationType = PublicationType.Magazine,
            coverUrl = "https://images.unsplash.com/photo-1512820790803-83ca734da794",
            searchResultGroup = SearchResultGroup.Library,
            availabilityStatus = AvailabilityStatus.Available(1)
        ),
        PublicationViewItem(
            id = "pub-3",
            title = "1984",
            publicationType = PublicationType.Book,
            coverUrl = "https://images.unsplash.com/photo-1543002588-bfa74002ed7e",
            searchResultGroup = SearchResultGroup.Person,
            availabilityStatus = AvailabilityStatus.AllRented
        ),
        PublicationViewItem(
            id = "pub-4",
            title = "The Great Gatsby",
            publicationType = PublicationType.Book,
            coverUrl = "",
            searchResultGroup = SearchResultGroup.Catalogue,
            availabilityStatus = AvailabilityStatus.Available(5)
        ),
        PublicationViewItem(
            id = "pub-5",
            title = "City Library Guide 2025",
            publicationType = PublicationType.Brochure,
            coverUrl = "",
            searchResultGroup = SearchResultGroup.Catalogue,
            availabilityStatus = AvailabilityStatus.Nowhere
        ),
        PublicationViewItem(
            id = "pub-6",
            title = "Scientific American",
            publicationType = PublicationType.Magazine,
            coverUrl = "https://images.unsplash.com/photo-1532012197267-da84d127e765",
            searchResultGroup = SearchResultGroup.Library,
            availabilityStatus = AvailabilityStatus.Available(2)
        ),
        PublicationViewItem(
            id = "pub-7",
            title = "Brave New World",
            publicationType = PublicationType.Book,
            coverUrl = "https://images.unsplash.com/photo-1497633762265-9d179a990aa6",
            searchResultGroup = SearchResultGroup.Person,
            availabilityStatus = AvailabilityStatus.Available(1)
        ),
        PublicationViewItem(
            id = "pub-8",
            title = "To Kill a Mockingbird",
            publicationType = PublicationType.Book,
            coverUrl = "",
            searchResultGroup = SearchResultGroup.Catalogue,
            availabilityStatus = AvailabilityStatus.AllRented
        ),
        PublicationViewItem(
            id = "pub-9",
            title = "Modern Architecture Digest",
            publicationType = PublicationType.Brochure,
            coverUrl = "https://images.unsplash.com/photo-1495446815901-a7297e633e8d",
            searchResultGroup = SearchResultGroup.Library,
            availabilityStatus = AvailabilityStatus.Available(4)
        ),
        PublicationViewItem(
            id = "pub-10",
            title = "The Hobbit",
            publicationType = PublicationType.Book,
            coverUrl = "https://images.unsplash.com/photo-1516979187457-637abb4f9353",
            searchResultGroup = SearchResultGroup.Person,
            availabilityStatus = AvailabilityStatus.Available(2)
        )
    )
}

