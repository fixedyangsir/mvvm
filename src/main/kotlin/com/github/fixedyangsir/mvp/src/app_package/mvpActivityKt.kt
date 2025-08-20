package com.github.fixedyangsir.mvp.src.app_package

fun mvpActivityKt(
    isActivity: Boolean,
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
"""
    )
    if (isActivity){
        sb.append("import com.uxin.base.baseclass.mvp.BaseMVPActivity")
        sb.append("import android.content.Context")
    }else{
        sb.append("import com.uxin.base.baseclass.mvp.BaseMVPFragment")
        sb.append("import androidx.fragment.app.FragmentManager")
        sb.append("import android.view.LayoutInflater")
        sb.append("import android.view.View")
        sb.append("import android.view.ViewGroup")
    }

    val typeName = if (isActivity) "Activity" else "Fragment"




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
                     val fragment = ${activityClass}Fragment()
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