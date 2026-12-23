package com.bignerdranch.android.geoquiz

class QuizViewModel {
    var currentIndex = 0
    var remainingHints = 3

    private val questionBank = listOf(
        Question(textResId = 1001, answer = true),   // Canberra is the capital of Australia
        Question(textResId = 1002, answer = true),   // The Pacific Ocean is larger than the Atlantic
        Question(textResId = 1003, answer = false),  // The Suez Canal connects the Red Sea and Indian Ocean
        Question(textResId = 1004, answer = false),  // The source of the Nile River is in Egypt
        Question(textResId = 1005, answer = true)    // Lake Baikal is the world's oldest freshwater lake
    )

    val currentQuestionAnswer: Boolean
        get() = questionBank[currentIndex].answer

    val currentQuestionText: Int
        get() = questionBank[currentIndex].textResId

    var isCurrentQuestionCheated: Boolean
        get() = questionBank[currentIndex].isCheated
        set(value) {
            questionBank[currentIndex].isCheated = value
        }

    fun moveToNext() {
        currentIndex = (currentIndex + 1) % questionBank.size
    }

    fun moveToPrev() {
        currentIndex = if (currentIndex - 1 < 0) questionBank.size - 1 else currentIndex - 1
    }

    fun useHint(): Boolean {
        if (remainingHints <= 0) return false
        remainingHints--
        isCurrentQuestionCheated = true
        return true
    }
}
