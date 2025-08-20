package com.github.fixedyangsir.mvp

import com.android.tools.idea.wizard.template.Category
import com.android.tools.idea.wizard.template.CheckBoxWidget
import com.android.tools.idea.wizard.template.Constraint
import com.android.tools.idea.wizard.template.FormFactor
import com.android.tools.idea.wizard.template.ModuleTemplateData
import com.android.tools.idea.wizard.template.PackageNameWidget
import com.android.tools.idea.wizard.template.TemplateData
import com.android.tools.idea.wizard.template.TextFieldWidget
import com.android.tools.idea.wizard.template.WizardUiContext
import com.android.tools.idea.wizard.template.activityToLayout
import com.android.tools.idea.wizard.template.booleanParameter
import com.android.tools.idea.wizard.template.fragmentToLayout
import com.android.tools.idea.wizard.template.impl.activities.common.MIN_API
import com.android.tools.idea.wizard.template.stringParameter
import com.android.tools.idea.wizard.template.template
import com.github.fixedyangsir.mvi.mviActivityRecipe
import com.github.fixedyangsir.mvvm.activity.defaultPackageNameParameter
import java.io.File

val mvpActivityTemplate
    get() = template {
        name = "AA-UX-MVP 一键生成框架"
        description = "适用于生成MVP框架的模板页面"
        minApi = MIN_API

        category = Category.Other
        formFactor = FormFactor.Mobile
        screens = listOf(
            WizardUiContext.ActivityGallery,
            WizardUiContext.MenuEntry,
            WizardUiContext.NewProject,
            WizardUiContext.NewModule
        )
        //选择是生成activity/fragment/Dialog

        var isActivity = booleanParameter {
            name = "是否是activity(否则创建Fragment)"
            default = true
            help = "勾选为activity，不勾选为fragment"
//            constraints = listOf(Constraint.LAYOUT, Constraint.UNIQUE, Constraint.NONEMPTY)
//            suggest = { "${activityToLayout(activityClass.value.toLowerCase())}" }
        }

        val activityClass = stringParameter {
            name = "类名"
            default = "Main"
            help = "只输入名字，不要包含Activity和fragment"
            constraints = listOf(Constraint.NONEMPTY)
        }

        var layoutName = stringParameter {
            name = "Layout Name"
            default = "activity_main"
            help = "请输入布局的名字"
            constraints = listOf(Constraint.LAYOUT, Constraint.UNIQUE, Constraint.NONEMPTY)
            suggest = {
                if (isActivity.value) {
                    "${activityToLayout(activityClass.value)}"
                } else {
                    "${fragmentToLayout(activityClass.value)}"
                }
            }
        }

        val packageName = defaultPackageNameParameter



        thumb { File("template_empty_activity.png") }
        widgets(
            CheckBoxWidget((isActivity)),
            TextFieldWidget(activityClass),
            TextFieldWidget(layoutName),
            PackageNameWidget(packageName)

        )
//        thumb { File("logo.png") }
        recipe = { data: TemplateData ->
            mvpActivityRecipe(
                data as ModuleTemplateData,
                activityClass.value,
                layoutName.value,
                packageName.value,
                isActivity.value
            )
        }
    }