package com.github.fixedyangsir.mvp.src.app_package

import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener
import org.jetbrains.kotlin.idea.api.applicator.applicator

fun mvpIUI(
    packageName: String,
    activityClass: String
): String {
    val sb = StringBuffer()
    sb.append(
        """
package ${packageName}
import com.uxin.base.baseclass.IUI

"""
    )
    sb.append(MyProjectManagerListener.getDocComment())
    sb.append("interface ${activityClass}UI : IUI {")
    sb.append(
        """
   
}

    """
    )
    return sb.toString()
}
