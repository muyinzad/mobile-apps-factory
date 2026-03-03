package com.smsempire.app.data.local

import androidx.room.*
import com.smsempire.app.data.model.*

@Dao
interface ContactDao {
    @Query("SELECT * FROM contacts") suspend fun getAll(): List<Contact>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(contact: Contact): Long
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAll(contacts: List<Contact>)
    @Delete suspend fun delete(contact: Contact)
}

@Dao
interface CampaignDao {
    @Query("SELECT * FROM campaigns ORDER BY createdAt DESC") suspend fun getAll(): List<Campaign>
    @Query("SELECT * FROM campaigns WHERE id = :id") suspend fun getCampaignById(id: Long): Campaign?
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(campaign: Campaign): Long
    @Update suspend fun update(campaign: Campaign)
    @Delete suspend fun delete(campaign: Campaign)
}

@Dao
interface SMSLogDao {
    @Query("SELECT * FROM sms_logs ORDER BY sentAt DESC") suspend fun getAll(): List<SMSLog>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(log: SMSLog): Long
}

@Dao
interface TemplateDao {
    @Query("SELECT * FROM message_templates") suspend fun getAll(): List<MessageTemplate>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(template: MessageTemplate): Long
}

@Database(entities = [Contact::class, ContactGroup::class, Campaign::class, SMSLog::class, MessageTemplate::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun contactDao(): ContactDao
    abstract fun campaignDao(): CampaignDao
    abstract fun smsLogDao(): SMSLogDao
    abstract fun templateDao(): TemplateDao
}
