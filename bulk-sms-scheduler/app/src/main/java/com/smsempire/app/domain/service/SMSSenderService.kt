package com.smsempire.app.domain.service

import android.app.Activity
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.telephony.SmsManager
import com.smsempire.app.data.local.SMSLogDao
import com.smsempire.app.data.model.SMSLog
import com.smsempire.app.data.model.SMSStatus
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SMSSenderService @Inject constructor(
    private val context: Context,
    private val smsLogDao: SMSLogDao
) {
    /**
     * Send single SMS
     */
    fun sendSMS(phoneNumber: String, message: String): Result<String> {
        return try {
            val smsManager = context.getSystemService(SmsManager::class.java)
            
            // Split message if too long
            val parts = smsManager.divideMessage(message)
            
            if (parts.size == 1) {
                smsManager.sendTextMessage(phoneNumber, null, message, null, null)
            } else {
                smsManager.sendMultipartTextMessage(phoneNumber, null, parts, null, null)
            }
            
            // Log success
            smsLogDao.insert(SMSLog(phoneNumber = phoneNumber, message = message, status = SMSStatus.SENT, sentAt = System.currentTimeMillis()))
            
            Result.success("SMS sent successfully")
        } catch (e: Exception) {
            // Log failure
            smsLogDao.insert(SMSLog(phoneNumber = phoneNumber, message = message, status = SMSStatus.FAILED, errorMessage = e.message))
            Result.failure(e)
        }
    }
    
    /**
     * Send bulk SMS with delay
     */
    suspend fun sendBulkSMS(contacts: List<Pair<String, String>>, delayMs: Long = 1000) {
        contacts.forEach { (phone, message) ->
            sendSMS(phone, message)
            kotlinx.coroutines.delay(delayMs)
        }
    }
    
    /**
     * Calculate SMS segments
     */
    fun getSegmentCount(message: String): Int {
        return if (message.any { it.code > 0xFFF }) {
            // Unicode - 70 chars per segment
            (message.length / 70) + 1
        } else {
            // GSM - 160 chars per segment
            (message.length / 160) + 1
        }
    }
}
