package com.example.manajemenkeuanganku.utils

import android.graphics.drawable.Drawable
import android.view.MotionEvent
import android.widget.EditText

fun EditText.setOnDrawableClickListener(action: () -> Unit) {
    setOnTouchListener { _, event ->
        if (event.action == MotionEvent.ACTION_UP) {
            val drawableEnd: Drawable? = compoundDrawables[2]
            if (drawableEnd != null &&
                event.rawX >= (right - drawableEnd.bounds.width())
            ) {
                action()
                return@setOnTouchListener true
            }
        }
        false
    }
}
