@Dao
interface IssueDao {

    @Query("SELECT * FROM issues WHERE isDeleted = 0")
    fun getAllIssues(): Flow<List<IssueEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIssue(issue: IssueEntity)

    @Update
    suspend fun updateIssue(issue: IssueEntity)

    @Query("""
        UPDATE issues
        SET isDeleted = 1, syncStatus = 'PENDING'
        WHERE localId = :id
    """)
    suspend fun deleteIssue(id: String)

    @Query("SELECT * FROM issues WHERE syncStatus != 'SYNCED'")
    suspend fun getPendingIssues(): List<IssueEntity>
}
