package com.github.fixedyangsir.adapter.src

import com.github.fixedyangsir.customview.CustomViewType
import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener

fun adapterKt(
    applicationPackage: String?,
    dataClass: String,
    activityClass: String,
    layoutName: String,
    packageName: String,
    useViewBinding: Boolean
): String {
    val sb = StringBuffer()
    sb.append(
        """
package ${packageName}
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.uxin.base.baseclass.mvp.BaseListRecyclerAdapter


"""
    )

    sb.append(MyProjectManagerListener.getDocComment())
    sb.append(
        "class ${activityClass}Adapter : BaseListRecyclerAdapter<$dataClass>() {"
    )

    if (useViewBinding) {
        sb.append(
            """
    override fun onCreateViewHolder(
        inflater: LayoutInflater, parent: ViewGroup, viewType: Int
    ): RecyclerView.ViewHolder {
        val binding = ${layoutToViewBindName(layoutName)}.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ${activityClass}ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder, itemPosition: Int, dataPosition: Int
    ) {
        super.onBindViewHolder(holder, itemPosition, dataPosition)
        if (holder is ${activityClass}ViewHolder) {
            holder.bindData(getItem(itemPosition))
        }
    }
            
         
    inner class ${activityClass}ViewHolder(private val binding: ${layoutToViewBindName(layoutName)}) : RecyclerView.ViewHolder(binding.root) {
        fun bindData(data: $dataClass?) {
        
        }
    }    
                   
            """
        )

    } else {
        sb.append(
            """
    override fun onCreateViewHolder(
        inflater: LayoutInflater,
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        return ${activityClass}ViewHolder(inflater.inflate(R.layout.$layoutName, parent, false))
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder?,
        itemPosition: Int,
        dataPosition: Int
    ) {
        super.onBindViewHolder(holder, itemPosition, dataPosition)
        if (holder is ${activityClass}ViewHolder) {
            holder.bindData(getItem(itemPosition))
        }

    }


    inner class ${activityClass}ViewHolder(private val itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bindData(data: $dataClass?) {
        
        }
    }    
            
            
        """
        )
    }







    sb.append("}")
    return sb.toString()
}

fun layoutToViewBindName(layoutName: String): String{
    //去掉下划线，每个单词首字母大写

    return layoutName.split("_").joinToString("") { it.replaceFirstChar { it.uppercase() } } + "Binding"
}

