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
    type: TemplateType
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
        type,
        projectData.applicationPackage,
        activityClass,
        layoutName,
        packageName
    )

    when (type) {
        TemplateType.BaseMVPActivity -> {
            // 保存Activity
            save(mviActivity, srcOut.resolve("${activityClass}Activity.${ktOrJavaExt}"))
        }

        TemplateType.BaseMVPFragment -> {
            // 保存Fragment
            save(mviActivity, srcOut.resolve("${activityClass}Fragment.${ktOrJavaExt}"))
        }

        TemplateType.BaseMVPDialogFragment -> {
            // 保存DialogFragment
            save(mviActivity, srcOut.resolve("${activityClass}DialogFragment.${ktOrJavaExt}"))
        }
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