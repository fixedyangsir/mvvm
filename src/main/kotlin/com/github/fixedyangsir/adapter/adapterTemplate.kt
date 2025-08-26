package com.github.fixedyangsir.adapter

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
import com.android.tools.idea.wizard.template.booleanParameter
import com.android.tools.idea.wizard.template.enumParameter
import com.android.tools.idea.wizard.template.impl.activities.common.MIN_API
import com.android.tools.idea.wizard.template.stringParameter
import com.android.tools.idea.wizard.template.template
import com.github.fixedyangsir.customview.CustomViewType
import com.github.fixedyangsir.customview.viewToLayout
import com.github.fixedyangsir.mvp.MyAssetNameConverter
import com.github.fixedyangsir.mvvm.activity.defaultPackageNameParameter
import java.io.File

val myAdapterTemplate
    get() = template {
        name = "AA-UX-Adapter 一键生成Adapter"
        description = "快速构建Adapter"
        minApi = MIN_API

        category = Category.Other
        formFactor = FormFactor.Mobile
        screens = listOf(
            WizardUiContext.ActivityGallery,
            WizardUiContext.MenuEntry,
            WizardUiContext.NewProject,
            WizardUiContext.NewModule
        )


        val dataClass = stringParameter {
            name = "Data类名"
            default = "Data"
            help = "请输入类名"
            constraints = listOf(Constraint.CLASS,  Constraint.NONEMPTY)
        }

        val adapterName = stringParameter {
            name = "Adapter类名（不用输入后缀）"
            default = "List"
            help = "请输入类名"
            constraints = listOf(Constraint.CLASS,  Constraint.NONEMPTY)
        }

        val layoutName = stringParameter {
            name = "Layout Name"
            default = "item"
            help = "请输入布局的名字"
            constraints = listOf(Constraint.LAYOUT, Constraint.UNIQUE, Constraint.NONEMPTY)
            suggest = {

                viewToItem(adapterName.value)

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

            TextFieldWidget(dataClass),
            TextFieldWidget(adapterName),
            TextFieldWidget(layoutName),
            CheckBoxWidget(useViewBinding),
            PackageNameWidget(packageName)

        )
//        thumb { File("logo.png") }
        recipe = { data: TemplateData ->
            adapterRecipe(
                data as ModuleTemplateData,
                dataClass.value,
                adapterName.value,
                layoutName.value,
                packageName.value,
                useViewBinding.value
            )

        }
    }


fun viewToItem(viewName: String): String =
    if (viewName.isNotEmpty()) {
        MyAssetNameConverter(viewName)
            .overrideLayoutPrefix("item")
            .getItemName()
    } else
        ""