package com.example.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class PekuaUiState(
    val repositorySlug: String = "mahmudulhasantanjil12-spec/Pekua-",
    val rawReadmeContent: String = DEFAULT_README_CONTENT,
    val isReadmeExpanded: Boolean = false
) {
    companion object {
        private const val DEFAULT_README_CONTENT =
            "<div align=\"center\">\n" +
                "  <img width=\"1200\" height=\"475\" alt=\"GHBanner\" src=\"https://github.com/user-attachments/assets/0aa67016-6eaf-458a-adb2-6e31a0763ed6\" />\n" +
                "  <h1>Built with AI Studio</h1>\n" +
                "  <p>The fastest path from prompt to production with Gemini.</p>\n" +
                "  <a href=\"https://aistudio.google.com/apps\">Start building</a>\n" +
                "</div>"
    }
}

class PekuaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PekuaUiState())
    val uiState: StateFlow<PekuaUiState> = _uiState.asStateFlow()

    fun toggleReadmeExpanded() {
        _uiState.update { current ->
            current.copy(isReadmeExpanded = !current.isReadmeExpanded)
        }
    }
}
