package cz.pid.litacka.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.setValue

object AppState {
    private var _startTime by mutableLongStateOf(0L)
    
    val startTime: Long
        get() = _startTime
    
    fun initializeStartTime() {
        if (_startTime == 0L) {
            _startTime = System.currentTimeMillis()
        }
    }
    
    fun resetStartTime() {
        _startTime = System.currentTimeMillis()
    }
}
