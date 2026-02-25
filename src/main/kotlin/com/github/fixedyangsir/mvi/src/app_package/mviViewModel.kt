package com.github.fixedyangsir.mvi.src.app_package

import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener

fun mviViewModel(
    packageName: String,
    activityClass: String
): String {
    val sb = StringBuffer()
    sb.append(
        """
package ${packageName}.viewmodel
import com.common.base.mvi.BaseMVIViewModel
import com.common.base.mvi.internal.IIntent
import com.common.base.mvi.mvi.extension.containers
import com.common.base.mvi.mvi.internal.Container
import com.common.base.mvi.mvi.internal.IUIEvent
import com.common.base.mvi.mvi.internal.IUIState    
        """
    )

    sb.append(MyProjectManagerListener.getDocComment())
    sb.append("class ${activityClass}ViewModel : BaseMVIViewModel() {")
    sb.append(
        """


   
    private val _container by containers<${activityClass}UIState>(${activityClass}UIState(null))

    val container: Container<${activityClass}UIState, IUIEvent> = _container


    override fun processIntent(intent: IIntent) {
         //处理 Intent 

    }
   
} 

/**
 * UI状态
 */
data class ${activityClass}UIState(val anything: Any?) : IUIState 

/**
 * UI一次性事件
 */
sealed class ${activityClass}UIEvent : IUIEvent {

}

/**
 * 处理意图      
 */
sealed class ${activityClass}Intent() : IIntent {
   

}


"""
    )

    return sb.toString()
}