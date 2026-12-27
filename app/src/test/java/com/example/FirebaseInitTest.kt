package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.firebase.configureAppCheck
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class FirebaseInitTest {

    @Test
    fun `firebase initializes from google-services resources`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val options = FirebaseOptions.fromResource(context)
        assertNotNull("FirebaseOptions.fromResource(context) must not be null", options)
        assertEquals("gen-lang-client-0278186156", options!!.projectId)
        assertEquals("1:881736318310:android:b8c39bf7332a4995421ca7", options.applicationId)
        assertTrue(
            "API key must be a provisioned non-placeholder key",
            options.apiKey.isNotBlank() && options.apiKey != "remixed-api-key"
        )

        configureAppCheck(context, null)
        assertTrue("FirebaseApp must be initialized", FirebaseApp.getApps(context).isNotEmpty())
        assertEquals("com.academyai.app.vimqdm", context.packageName)
    }
}
