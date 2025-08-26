package com.github.fixedyangsir.mvp

import com.android.tools.idea.wizard.template.Category
import com.android.tools.idea.wizard.template.Constraint
import com.android.tools.idea.wizard.template.EnumWidget
import com.android.tools.idea.wizard.template.FormFactor
import com.android.tools.idea.wizard.template.ModuleTemplateData
import com.android.tools.idea.wizard.template.PackageNameWidget
import com.android.tools.idea.wizard.template.TemplateData
import com.android.tools.idea.wizard.template.TextFieldWidget
import com.android.tools.idea.wizard.template.WizardUiContext
import com.android.tools.idea.wizard.template.activityToLayout
import com.android.tools.idea.wizard.template.enumParameter
import com.android.tools.idea.wizard.template.fragmentToLayout
import com.android.tools.idea.wizard.template.impl.activities.common.MIN_API
import com.android.tools.idea.wizard.template.stringParameter
import com.android.tools.idea.wizard.template.template
import com.github.fixedyangsir.mvvm.activity.defaultPackageNameParameter
import java.io.File
import com.android.tools.idea.wizard.template.AssetNameConverter.Type

val mvpActivityTemplate
    get() = template {
        name = "AA-UX-MVP 一键生成框架"
        description = "快速构建MVP框架的模板页面"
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

        val type = enumParameter<TemplateType> {
            name = "模板类型"
            default = TemplateType.BaseMVPActivity
            help = "选择模板类型"
        }


        val activityClass = stringParameter {
            name = "类名(不用填写后缀)"
            default = "Main"
            help = "只输入名字，不要包含Activity和fragment"
            constraints = listOf(Constraint.NONEMPTY)
        }

        val layoutName = stringParameter {
            name = "Layout Name"
            default = "activity_main"
            help = "请输入布局的名字"
            constraints = listOf(Constraint.LAYOUT, Constraint.UNIQUE, Constraint.NONEMPTY)
            suggest = {

                when (type.value) {
                    TemplateType.BaseMVPActivity -> "${activityToLayout(activityClass.value)}"
                    TemplateType.BaseMVPFragment -> "${fragmentToLayout(activityClass.value)}"
                    else -> "${dialogToLayout(type.value,activityClass.value)}"

                }

            }
        }

        val packageName = defaultPackageNameParameter



        thumb { File("template_empty_activity.png") }
        widgets(
            EnumWidget(type),
            TextFieldWidget(activityClass),
            TextFieldWidget(layoutName),
            PackageNameWidget(packageName)

        )
        var hasExecuted = false
        println("mvpActivityTemplate")
//        thumb { File("logo.png") }
        recipe = { data: TemplateData ->
            mvpActivityRecipe(
                data as ModuleTemplateData,
                activityClass.value,
                layoutName.value,
                packageName.value,
                type.value
            )

        }
    }

fun dialogToLayout(type: TemplateType, dialogName: String): String =
    if (dialogName.isNotEmpty()) {
        MyAssetNameConverter( dialogName)
            .overrideLayoutPrefix("dialog")
            .getValue(type)
    } else
        ""
