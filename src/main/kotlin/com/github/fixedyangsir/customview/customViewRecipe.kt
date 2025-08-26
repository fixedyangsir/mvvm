package com.github.fixedyangsir.customview

import com.android.tools.idea.wizard.template.ModuleTemplateData
import com.android.tools.idea.wizard.template.RecipeExecutor
import com.github.fixedyangsir.customview.layout.customViewXml
import com.github.fixedyangsir.customview.src.customView
import com.github.fixedyangsir.mvp.TemplateType
import com.github.fixedyangsir.mvp.res.layout.mvpActivityXml

fun RecipeExecutor.customViewRecipe(
    moduleData: ModuleTemplateData,
    activityClass: String,
    layoutName: String,
    packageName: String,
    type: CustomViewType,
    useViewBinding: Boolean
) {
    val (projectData, srcOut, resOut) = moduleData
    val ktOrJavaExt = "kt"

    val view = customView(
        type,
        projectData.applicationPackage,
        activityClass,
        layoutName,
        packageName,
        useViewBinding
    )
    save(view, srcOut.resolve("${activityClass}View.${ktOrJavaExt}"))
    // 保存xml
    save(customViewXml(type), resOut.resolve("layout/${layoutName}.xml"))

}