package com.example.hhhh

import android.view.ViewGroup
import android.widget.TextView
import androidx.leanback.widget.Presenter
import androidx.core.content.ContextCompat

class ItemPresenter : Presenter() {

    override fun onCreateViewHolder(parent: ViewGroup): ViewHolder {
        val textView = TextView(parent.context).apply {
            layoutParams = ViewGroup.LayoutParams(800, 150)
            isFocusable = true
            isFocusableInTouchMode = true
            setBackgroundColor(ContextCompat.getColor(context, android.R.color.darker_gray))
            setTextColor(ContextCompat.getColor(context, android.R.color.white))
            textAlignment = TextView.TEXT_ALIGNMENT_CENTER
            textSize = 18f
        }
        return ViewHolder(textView)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, item: Any?) {
        if (item == null) return
        (viewHolder.view as TextView).text = (item as VideoItem).title
    }

    override fun onUnbindViewHolder(viewHolder: ViewHolder) {
        // No cleanup needed
    }
}