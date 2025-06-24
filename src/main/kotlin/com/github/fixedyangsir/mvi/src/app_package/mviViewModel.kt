package com.github.fixedyangsir.mvi.src.app_package

fun mviViewModel(
        packageName:String,
        activityClass:String
)="""
package ${packageName}.viewmodel
import com.uxin.base.baseclass.mvi.BaseMVIViewModel
import com.uxin.base.baseclass.mvi.IIntent
import com.uxin.base.baseclass.mvi.extension.containers
import com.uxin.base.baseclass.mvi.internal.Container
import com.uxin.base.baseclass.mvi.internal.IUIEvent
import com.uxin.base.baseclass.mvi.internal.IUIState


class ${activityClass}ViewModel : BaseMVIViewModel() {
   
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