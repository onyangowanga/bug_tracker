@Entity(tableName = "issues")
data class IssueEntity(
    @PrimaryKey
    val localId: String,
    val serverId: String?,
    val title: String,
    val description: String,
    val priority: String,
    val status: String,
    val createdAt: Long,
    val updatedAt: Long,
    val syncStatus: String,
    val isDeleted: Boolean = false
)
