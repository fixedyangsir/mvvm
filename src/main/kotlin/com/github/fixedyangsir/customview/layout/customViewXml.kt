package com.github.fixedyangsir.customview.layout

import com.github.fixedyangsir.customview.CustomViewType

fun customViewXml(type: CustomViewType): String {
    val layout = when (type){
        CustomViewType.ConstraintLayout -> "androidx.constraintlayout.widget.ConstraintLayout"
        CustomViewType.FrameLayout -> "android.widget.FrameLayout"
        CustomViewType.LinearLayout -> "android.widget.LinearLayout"
    }


    return """
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    tools:parentTag="$layout">


</merge>
"""

}

