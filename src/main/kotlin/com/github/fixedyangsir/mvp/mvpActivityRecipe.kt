package com.github.fixedyangsir.mvp

import com.android.tools.idea.wizard.template.ModuleTemplateData
import com.android.tools.idea.wizard.template.RecipeExecutor
import com.github.fixedyangsir.adapter.myAdapterTemplate
import com.github.fixedyangsir.mvp.res.layout.mvpActivityXml
import com.github.fixedyangsir.mvp.src.app_package.mvpActivityKt
import com.github.fixedyangsir.mvp.src.app_package.mvpIUI
import com.github.fixedyangsir.mvp.src.app_package.mvpPresenter
import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener
import com.intellij.openapi.vfs.VfsUtil

fun RecipeExecutor.mvpActivityRecipe(
    moduleData: ModuleTemplateData,
    activityClass: String,
    layoutName: String,
    packageName: String,
    type: TemplateType
) {
    val (projectData, srcOut, resOut) = moduleData
    val ktOrJavaExt = "kt"

    val mviActivity = mvpActivityKt(
        type,
        projectData.applicationPackage,
        activityClass,
        layoutName,
        packageName
    )

    when (type) {
        TemplateType.BaseMVPActivity -> {
            //  val manifest = com.android.tools.idea.npw.module.recipes.generateManifest(packageName)


//            //  val manifest = androidManifestXml(activityClass, packageName,"",false,false,false,"")
//            val manifest =
//                """
//                 <manifest xmlns:android="http://schemas.android.com/apk/res/android">
//
//                   <application>
//                   <activity android:name="${packageName}.${activityClass}Activity"
//                             android:screenOrientation="portrait"
//                             android:theme="@style/AppTheme"
//                             />
//
//                  </application>
//
//               </manifest>
//
//                 """
//
//            println(manifest)
//            mergeXml(manifest, moduleData.manifestDir.resolve("AndroidManifest.xml"))
            //开一个线程写
            MyProjectManagerListener.savaManifest(moduleData,packageName,activityClass)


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