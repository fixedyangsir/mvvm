package com.github.fixedyangsir.mvp.src.app_package

fun mvpIUI(
    packageName: String,
    activityClass: String
) = """
package ${packageName}
import com.uxin.base.baseclass.IUI


interface ${activityClass}UI : IUI {
   
}

"""