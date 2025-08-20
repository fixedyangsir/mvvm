package com.github.fixedyangsir.mvp.src.app_package

fun mvpPresenter(
        packageName:String,
        activityClass:String
)="""
package ${packageName}
import com.uxin.base.baseclass.mvp.BasePresenter


class ${activityClass}Presenter : BasePresenter<${activityClass}UI>() {
    companion object {
        private const val TAG = "${activityClass}Presenter"
    }
}

"""