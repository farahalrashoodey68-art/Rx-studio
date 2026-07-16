package com.example.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GeminiViewModel : ViewModel() {
    private val _result = MutableStateFlow("Music will be generated here.")
    val result: StateFlow<String> = _result

    fun generateMusic(prompt: String) {
        viewModelScope.launch {
            _result.value = "Generating..."
            try {
                val request = GenerateContentRequest(
                    contents = listOf(Content(parts = listOf(Part(text = "Generate a 30-second music track description based on this: $prompt"))))
                )
                val response = RetrofitClient.service.generateContent(BuildConfig.GEMINI_API_KEY, request)
                _result.value = response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: "No response"
            } catch (e: Exception) {
                _result.value = "Error: ${e.message}"
            }
        }
    }
}
