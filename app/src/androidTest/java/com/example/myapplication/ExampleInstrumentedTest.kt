package com.example.myapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*
import org.junit.Rule

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()
    @Test
    fun todoList_showsAllItems() {
        composeRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkbox_togglesState() {
        val checkbox = composeRule.onNodeWithTag("checkbox_1")

        checkbox.performClick()
        checkbox.assertIsOn()

        checkbox.performClick()
        checkbox.assertIsOff()
    }

    @Test
    fun navigation_list_to_detail_and_back() {
        composeRule.onNodeWithText("Купить молоко").performClick()

        composeRule.onNodeWithText("2 литра, обезжиренное")
            .assertIsDisplayed()

        composeRule.onNodeWithText("Назад").performClick()

        composeRule.onNodeWithText("Купить молоко")
            .assertIsDisplayed()
    }
}