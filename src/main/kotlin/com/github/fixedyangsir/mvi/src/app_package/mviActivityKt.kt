package com.github.fixedyangsir.mvi.src.app_package

import com.github.fixedyangsir.temp.listeners.MyProjectManagerListener

fun mviActivityKt(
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

"""
    )
    val typeName = if (isActivity) "Activity" else "Fragment"

    if (isActivity) {
        sb.append("import androidx.activity.viewModels\n")
    } else {
        sb.append("import androidx.fragment.app.viewModels\n")
    }
    sb.append("import ${packageName}.viewmodel.${activityClass}ViewModel\n")
    sb.append("import ${applicationPackage}.databinding.${typeName}${activityClass}Binding\n")
    sb.append(MyProjectManagerListener.getDocComment())
    sb.append("class ${activityClass}${typeName} : BaseMVI${typeName}<${typeName}${activityClass}Binding>(){")

    if (isActivity){
        sb.append(
            """
              companion object {
                  fun launch(context: Context) {
                      context.startActivity(Intent(context, ${activityClass}${typeName}::class.java))
                  }
              }   
                
            """
        )
    }


    sb.append(
        """
            
   
    private val viewModel: ${activityClass}ViewModel by viewModels()       
            
    override fun initView() {

    }
    
    override fun initListener() {
       
    }

    override fun initData() {

    }


    override fun createObserver() {
        viewModel.container.singleEventFlow.collectSingleEvent(this) {
            //处理一次性事件
            
        }
        viewModel.container.uiStateFlow.collectState(this) {
            //处理状态
          

        }

    }

    override fun bindLoadingContainer(loadingContainer: MutableContainer<LoadingViewModel.ILoadingState, IUIEvent>) {
        //绑定loading
        viewModel.bindLoadingContainer(loadingContainer)
    }
  
    """
    )
    if (isActivity) {
        sb.append(
            """
            override fun onCreateViewBinding() = ${typeName}${activityClass}Binding.inflate(layoutInflater) 
            
            """
        )
    }else{
        sb.append(
            """
            override fun onCreateViewExecute(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = ${typeName}${activityClass}Binding.inflate(inflater, container, false) 
 
            
            """)
    }
    sb.append("}")
    return sb.toString()
}
