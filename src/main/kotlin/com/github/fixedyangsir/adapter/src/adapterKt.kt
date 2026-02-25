package com.github.fixedyangsir.adapter.src

import com.github.fixedyangsir.customview.CustomViewType
import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener

fun adapterKt(
    applicationPackage: String?,
    dataClass: String,
    activityClass: String,
    layoutName: String,
    packageName: String,

): String {
    val sb = StringBuffer()
    sb.append(
        """
package $packageName
import android.content.Context
import android.view.ViewGroup
"""
    )

    sb.append(MyProjectManagerListener.getDocComment())
    sb.append("import com.chad.library.adapter4.BaseQuickAdapter")
    sb.append("class ${activityClass}Adapter : BaseQuickAdapter<$dataClass, ${activityClass}Adapter.${activityClass}VH>() {")
    sb.append(
        """
    override fun onCreateViewHolder(context: Context, parent: ViewGroup, viewType: Int): ${activityClass}VH {
        return ${activityClass}VH(parent)
    }
    
    override fun onBindViewHolder(holder: ${activityClass}VH, position: Int, item: $dataClass?) {

    }
    
    inner class ${activityClass}VH(
        parent: ViewGroup,
        binding: ${layoutToViewBindName(layoutName)} = ${layoutToViewBindName(layoutName)}.inflate(
            LayoutInflater.from(parent.context), parent, false
        ),
    ) : RecyclerView.ViewHolder(binding.root)  
                   
            """
    )

    sb.append("}")
    return sb.toString()
}

fun layoutToViewBindName(layoutName: String): String {
    //去掉下划线，每个单词首字母大写

    return layoutName.split("_")
        .joinToString("") { it.replaceFirstChar { it.uppercase() } } + "Binding"
}

