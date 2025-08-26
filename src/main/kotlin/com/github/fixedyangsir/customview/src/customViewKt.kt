package com.github.fixedyangsir.customview.src

import com.github.fixedyangsir.adapter.src.layoutToViewBindName
import com.github.fixedyangsir.customview.CustomViewType
import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener

fun customView(
    type: CustomViewType,
    applicationPackage: String?,
    activityClass: String,
    layoutName: String,
    packageName: String,
    useViewBinding: Boolean
): String {
    val sb = StringBuffer()
    sb.append(
        """
package ${packageName}
import android.content.Context
import android.util.AttributeSet


"""
    )

    when (type) {
        CustomViewType.FrameLayout -> {
            sb.append("import android.widget.FrameLayout\n")
        }

        CustomViewType.ConstraintLayout -> {
            sb.append("import androidx.constraintlayout.widget.ConstraintLayout\n")
        }

        CustomViewType.LinearLayout -> {
            sb.append("import android.widget.LinearLayout\n")
        }
    }

    if (useViewBinding){
        sb.append("import android.view.LayoutInflater\n")
    }
    sb.append(MyProjectManagerListener.getDocComment())
    sb.append(
        "class ${activityClass}View  @JvmOverloads constructor(\n" + "    context: Context, attrs: AttributeSet? = null\n" + ") : ${type.name}(context, attrs) {"
    )

    if (useViewBinding) {
        sb.append(
            """
            private var binding: ${layoutToViewBindName(layoutName)}? = null

            init {
                 binding = ${layoutToViewBindName(layoutName)}.inflate(LayoutInflater.from(context), this)
                 initView()
            }
            
            private fun initView() {
                
            }    
            
            """
        )

    } else {
        sb.append(
            """
            
            init {
                inflate(context, R.layout.$layoutName, this)
                initView()
            }
            
            private fun initView() {
                
            }
            
        """
        )
    }







    sb.append("}")
    return sb.toString()
}

