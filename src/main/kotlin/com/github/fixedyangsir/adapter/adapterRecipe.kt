package com.github.fixedyangsir.adapter

import com.android.tools.idea.wizard.template.ModuleTemplateData
import com.android.tools.idea.wizard.template.RecipeExecutor
import com.github.fixedyangsir.adapter.layout.adapterXml
import com.github.fixedyangsir.adapter.src.adapterKt
import com.github.fixedyangsir.customview.CustomViewType
import com.github.fixedyangsir.customview.layout.customViewXml
import com.github.fixedyangsir.customview.src.customView

fun RecipeExecutor.adapterRecipe(
    moduleData: ModuleTemplateData,
    dataClass: String,
    activityClass: String,
    layoutName: String,
    packageName: String,
    useViewBinding: Boolean
) {
    val (projectData, srcOut, resOut) = moduleData
    val ktOrJavaExt = "kt"

    val view = adapterKt(
        projectData.applicationPackage,
        dataClass,
        activityClass,
        layoutName,
        packageName,
        useViewBinding
    )
    save(view, srcOut.resolve("${activityClass}Adapter.${ktOrJavaExt}"))
    // 保存xml
    save(adapterXml(), resOut.resolve("layout/${layoutName}.xml"))

}