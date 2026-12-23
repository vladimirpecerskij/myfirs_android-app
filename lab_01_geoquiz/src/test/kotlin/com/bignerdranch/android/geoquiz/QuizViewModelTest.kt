package com.bignerdranch.android.geoquiz

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizViewModelTest {
    @Test
    fun tracksCheatingPerQuestionAndLimitsHints() {
        val vm = QuizViewModel()
        assertEquals(3, vm.remainingHints)
        assertFalse(vm.isCurrentQuestionCheated)

        assertTrue(vm.useHint())
        assertEquals(2, vm.remainingHints)
        assertTrue(vm.isCurrentQuestionCheated)

        vm.moveToNext()
        assertFalse(vm.isCurrentQuestionCheated)
    }
}
