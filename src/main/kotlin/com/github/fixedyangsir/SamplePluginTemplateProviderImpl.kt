package com.github.fixedyangsir

import com.android.tools.idea.wizard.template.Template
import com.android.tools.idea.wizard.template.WizardTemplateProvider
import com.android.tools.idea.wizard.template.impl.other.customView.customViewTemplate
import com.github.fixedyangsir.adapter.myAdapterTemplate
import com.github.fixedyangsir.customview.myCustomTemplate
import com.github.fixedyangsir.mvvm.activity.mvvmActivityTemplate
import com.github.fixedyangsir.mvvm.adapter.adapterTemplate
import com.github.fixedyangsir.mvi.mviActivityTemplate
import com.github.fixedyangsir.mvp.mvpActivityTemplate
import org.jetbrains.plugins.groovy.lang.psi.impl.signatures.curry

/**
 * Created by yzy on 2022/2/21.
 */
class SamplePluginTemplateProviderImpl: WizardTemplateProvider() {
    override fun getTemplates(): List<Template> = listOf(
        mviActivityTemplate,
        mvpActivityTemplate,
        myCustomTemplate,
        myAdapterTemplate
    )
}