package com.github.fixedyangsir.mvp.src.app_package

import com.github.fixedyangsir.mvp.MvpTemplateType
import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener

fun mvpActivityKt(
    type: MvpTemplateType,
    applicationPackage: String?,
    activityClass: String,
    layoutName: String,
    packageName: String,
): String {
    val sb = StringBuffer()
    sb.append(
        """
package ${packageName}
import android.os.Bundle 
import com.uxin.base.baseclass.IUI
"""
    )
    var isActivity = true
    val typeName= when (type) {
        MvpTemplateType.BaseMVPActivity -> {
            isActivity = true
            sb.append("import com.uxin.base.baseclass.mvp.BaseMVPActivity\n")
            sb.append("import android.content.Context\n")
            sb.append("import android.content.Intent\n")

            "Activity"
        }

        MvpTemplateType.BaseMVPFragment -> {
            isActivity = false
            sb.append("import com.uxin.base.baseclass.mvp.BaseMVPFragment\n")
            sb.append("import androidx.fragment.app.FragmentManager\n")
            sb.append("import android.view.LayoutInflater\n")
            sb.append("import android.view.View\n")
            sb.append("import android.view.ViewGroup\n")
            "Fragment"
        }

        MvpTemplateType.BaseMVPDialogFragment ->{
            isActivity = false
            sb.append("import com.uxin.base.baseclass.mvp.BaseMVPDialogFragment\n")
            sb.append("import androidx.fragment.app.FragmentManager\n")
            sb.append("import android.view.LayoutInflater\n")
            sb.append("import android.view.View\n")
            sb.append("import android.view.ViewGroup\n")
            "DialogFragment"
        }

    }

    sb.append(MyProjectManagerListener.getDocComment())
    sb.append("class ${activityClass}${typeName} : BaseMVP${typeName}<${activityClass}Presenter>(), ${activityClass}UI {")

    if (isActivity) {
        sb.append(
            """
            companion object {
                 private const val TAG = "${activityClass}${typeName}"
                 fun launch(context: Context) {
                     val intent = Intent(context, ${activityClass}Activity::class.java)
                     context.startActivity(intent)
                 }
            }

            override fun onCreateExecute(bundle: Bundle?) {
               setContentView(R.layout.${layoutName})
               initView()
               initData()
            }
            """
        )
    } else {
        sb.append(
            """
            companion object {
                 private const val TAG = "${activityClass}${typeName}"
                 fun show(manager: FragmentManager) {
                     val fragment = ${activityClass}${typeName}()
                     val ft = manager.beginTransaction()
                     manager.findFragmentByTag(TAG)?.let {
                         ft.remove(it)
                     }
                    ft.add(0, fragment, TAG)
                    ft.commitAllowingStateLoss()
                 } 
            }

            override fun onCreateViewExecute(
                inflater: LayoutInflater?,
                parent: ViewGroup?,
                bundle: Bundle?
            ): View? {
                val view = inflater?.inflate(R.layout.${layoutName}, parent, false)
                initView()
                initData()
                return view
            }
            """
        )
    }


    sb.append(
        """
            
        override fun createPresenter(): ${activityClass}Presenter? {
           return ${activityClass}Presenter()
        }

        override fun getUI(): IUI? {
           return this
        }

        private fun initView() {

        }

        private fun initData() {

        }        

  
    """
    )

    sb.append("}")
    return sb.toString()
}