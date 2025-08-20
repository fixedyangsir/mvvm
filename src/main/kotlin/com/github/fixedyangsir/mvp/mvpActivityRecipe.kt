package com.github.fixedyangsir.mvp

import com.android.tools.idea.wizard.template.ModuleTemplateData
import com.android.tools.idea.wizard.template.RecipeExecutor
import com.github.fixedyangsir.mvi.res.layout.mviActivityXml
import com.github.fixedyangsir.mvi.src.app_package.mviActivityKt
import com.github.fixedyangsir.mvi.src.app_package.mviViewModel
import com.github.fixedyangsir.mvp.res.layout.mvpActivityXml
import com.github.fixedyangsir.mvp.src.app_package.mvpActivityKt
import com.github.fixedyangsir.mvp.src.app_package.mvpIUI
import com.github.fixedyangsir.mvp.src.app_package.mvpPresenter

fun RecipeExecutor.mvpActivityRecipe(
    moduleData: ModuleTemplateData,
    activityClass: String,
    layoutName: String,
    packageName: String,
    isActivity: Boolean
) {
    val (projectData, srcOut, resOut) = moduleData
    val ktOrJavaExt = "kt"
//    generateManifest(
//            moduleData = moduleData,
//            activityClass = "${activityClass}Activity",
//            activityTitle = activityClass,
//            packageName = packageName,
//            isLauncher = false,
//            hasNoActionBar = false,
//            generateActivityTitle = true,
//            requireTheme = false,
//            useMaterial2 = false
//    )

    val mviActivity = mvpActivityKt(
        isActivity,
        projectData.applicationPackage,
        activityClass,
        layoutName,
        packageName
    )
    // 保存Activity
    if (isActivity) {

        /* generateManifest(
             moduleData = moduleData,
             activityClass = "${activityClass}Activity",
             packageName = packageName,
             isLauncher = false,
             hasNoActionBar = false,
             generateActivityTitle = false,
             )*/


        save(mviActivity, srcOut.resolve("${activityClass}Activity.${ktOrJavaExt}"))
    } else {
        save(mviActivity, srcOut.resolve("${activityClass}Fragment.${ktOrJavaExt}"))
    }
    // 保存xml
    save(mvpActivityXml(), resOut.resolve("layout/${layoutName}.xml"))
    // 保存Presenter
    save(
        mvpPresenter(packageName, activityClass),
        srcOut.resolve("${activityClass}Presenter.${ktOrJavaExt}")
    )
    // 保存IUI
    save(
        mvpIUI(packageName, activityClass),
        srcOut.resolve("${activityClass}UI.${ktOrJavaExt}")
    )
}