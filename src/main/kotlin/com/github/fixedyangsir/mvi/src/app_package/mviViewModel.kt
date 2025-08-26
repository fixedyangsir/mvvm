package com.github.fixedyangsir.mvi.src.app_package

import com.android.tools.r8.internal.ab
import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener
import org.jetbrains.kotlin.psi.psiUtil.MESSAGE_FOR_YIELD_BEFORE_LAMBDA

fun mviViewModel(
    packageName: String,
    activityClass: String
): String {
    val sb = StringBuffer()
    sb.append(
        """
package ${packageName}.viewmodel
import com.uxin.base.baseclass.mvi.BaseMVIViewModel
import com.uxin.base.baseclass.mvi.IIntent
import com.uxin.base.baseclass.mvi.extension.containers
import com.uxin.base.baseclass.mvi.internal.Container
import com.uxin.base.baseclass.mvi.internal.IUIEvent
import com.uxin.base.baseclass.mvi.internal.IUIState    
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