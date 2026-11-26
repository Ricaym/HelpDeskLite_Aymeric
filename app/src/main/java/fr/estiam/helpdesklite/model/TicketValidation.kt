package fr.estiam.helpdesklite.model

object TicketValidation {
    private const val MIN_DESCRIPTION_LENGTH = 10

    fun isTitleValid(title: String): Boolean = title.isNotBlank()

    fun isDescriptionValid(description: String): Boolean =
        description.trim().length >= MIN_DESCRIPTION_LENGTH

    fun create(
        id: String,
        title: String,
        description: String,
        priority: Priority,
        createdAt: Long,
    ): SupportTicket? {
        if (!isTitleValid(title) || !isDescriptionValid(description)) return null
        return SupportTicket(id, title.trim(), description.trim(), priority, Status.OPEN, createdAt)
    }
}
