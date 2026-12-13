package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read app name and greeting string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    assertEquals("سلام", context.getString(R.string.app_name))
    assertEquals("سلام", context.getString(R.string.greeting_salam))
  }
}
