package com.smsempire.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val phoneNumber: String,
    val groupId: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "contact_groups")
data class ContactGroup(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val description: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "campaigns")
data class Campaign(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val message: String,
    val contactGroupId: Long? = null,
    val scheduledTime: Long? = null,
    val status: CampaignStatus = CampaignStatus.DRAFT,
    val isRecurring: Boolean = false,
    val recurrencePattern: String? = null,
    val sentCount: Int = 0,
    val totalCount: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

enum class CampaignStatus {
    DRAFT, SCHEDULED, RUNNING, PAUSED, COMPLETED, CANCELLED
}

@Entity(tableName = "sms_logs")
data class SMSLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val campaignId: Long? = null,
    val phoneNumber: String,
    val message: String,
    val status: SMSStatus = SMSStatus.PENDING,
    val sentAt: Long? = null,
    val errorMessage: String? = null
)

enum class SMSStatus {
    PENDING, SENT, DELIVERED, FAILED
}

@Entity(tableName = "message_templates")
data class MessageTemplate(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis()
)
