package fr.estiam.helpdesklite.model

object TicketRules {
    fun canTransition(from: Status, to: Status): Boolean =
        (from == Status.OPEN && to == Status.IN_PROGRESS) ||
            (from == Status.IN_PROGRESS && to == Status.RESOLVED)

    private fun rank(priority: Priority): Int = when (priority) {
        Priority.HIGH -> 0
        Priority.MEDIUM -> 1
        Priority.LOW -> 2
    }

    // sortedBy is stable: equal priorities keep their original order, and the input list is not modified.
    fun sortByPriority(tickets: List<SupportTicket>): List<SupportTicket> =
        tickets.sortedBy { rank(it.priority) }
}
