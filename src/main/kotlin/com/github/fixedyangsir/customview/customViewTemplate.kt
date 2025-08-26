package com.github.fixedyangsir.customview

import com.android.tools.idea.wizard.template.Category
import com.android.tools.idea.wizard.template.CheckBoxWidget
import com.android.tools.idea.wizard.template.Constraint
import com.android.tools.idea.wizard.template.EnumWidget
import com.android.tools.idea.wizard.template.FormFactor
import com.android.tools.idea.wizard.template.ModuleTemplateData
import com.android.tools.idea.wizard.template.PackageNameWidget
import com.android.tools.idea.wizard.template.TemplateData
import com.android.tools.idea.wizard.template.TextFieldWidget
import com.android.tools.idea.wizard.template.WizardUiContext
import com.android.tools.idea.wizard.template.activityToLayout
import com.android.tools.idea.wizard.template.booleanParameter
import com.android.tools.idea.wizard.template.enumParameter
import com.android.tools.idea.wizard.template.fragmentToLayout
import com.android.tools.idea.wizard.template.impl.activities.common.MIN_API
import com.android.tools.idea.wizard.template.stringParameter
import com.android.tools.idea.wizard.template.template
import com.github.fixedyangsir.mvvm.activity.defaultPackageNameParameter
import java.io.File
import com.github.fixedyangsir.mvp.MyAssetNameConverter
import com.github.fixedyangsir.mvp.TemplateType
import com.github.fixedyangsir.mvp.mvpActivityRecipe

val myCustomTemplate
    get() = template {
        name = "AA-UX-View 一键生成自定义View"
        description = "快速构建自定义View"
        minApi = MIN_API

        category = Category.Other
        formFactor = FormFactor.Mobile
        screens = listOf(
            WizardUiContext.ActivityGallery,
            WizardUiContext.MenuEntry,
            WizardUiContext.NewProject,
            WizardUiContext.NewModule
        )


        val type = enumParameter<CustomViewType> {
            name = "选择继承的类"
            default = CustomViewType.ConstraintLayout
            help = "选择继承的类"
        }


        val viewClass = stringParameter {
            name = "类名（不用输入View后缀）"
            default = "Custom"
            help = "请输入类名"
            constraints = listOf(Constraint.NONEMPTY)
        }

        val layoutName = stringParameter {
            name = "Layout Name (view_*.xml)"
            default = "view"
            help = "请输入布局的名字"
            constraints = listOf(Constraint.LAYOUT, Constraint.UNIQUE, Constraint.NONEMPTY)
            suggest = {

                viewToLayout(viewClass.value)

            }


        }

        val useViewBinding = booleanParameter {
            name = "是否使用ViewBinding"
            default = false
            help = "ture使用ViewBinding"
        }
        val packageName = defaultPackageNameParameter



        thumb { File("template_empty_activity.png") }
        widgets(
            EnumWidget(type),
            TextFieldWidget(viewClass),
            TextFieldWidget(layoutName),
            CheckBoxWidget(useViewBinding),
            PackageNameWidget(packageName)

        )
//        thumb { File("logo.png") }
        recipe = { data: TemplateData ->
            customViewRecipe(
                data as ModuleTemplateData,
                viewClass.value,
                layoutName.value,
                packageName.value,
                type.value,
                useViewBinding.value
            )
        }
    }


fun viewToLayout(viewName: String): String =
    if (viewName.isNotEmpty()) {
        MyAssetNameConverter(viewName)
            .overrideLayoutPrefix("view")
            .getViewName()
    } else
        ""
