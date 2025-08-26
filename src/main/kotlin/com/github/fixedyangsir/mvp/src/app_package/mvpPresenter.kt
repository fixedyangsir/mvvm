package com.github.fixedyangsir.mvp.src.app_package

import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener

fun mvpPresenter(
    packageName: String,
    activityClass: String
): String {
    val sb = StringBuffer()
    sb.append(
        """
package ${packageName}
import com.uxin.base.baseclass.mvp.BasePresenter

"""
    )
    sb.append(MyProjectManagerListener.getDocComment())
    sb.append("class ${activityClass}Presenter : BasePresenter<${activityClass}UI>() {")
    sb.append(
        """
    companion object {
        private const val TAG = "${activityClass}Presenter"
    }
}

    """
    )
    return sb.toString()
}
