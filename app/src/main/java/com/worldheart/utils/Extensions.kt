package com.worldheart.utils

import android.content.Context
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar

// Toast Extensions
fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

fun Fragment.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    requireContext().showToast(message, duration)
}

// Snackbar Extensions
fun View.showSnackbar(
    message: String,
    duration: Int = Snackbar.LENGTH_SHORT,
    action: String? = null,
    actionListener: (() -> Unit)? = null
) {
    val snackbar = Snackbar.make(this, message, duration)
    
    if (action != null && actionListener != null) {
        snackbar.setAction(action) { actionListener() }
    }
    
    snackbar.show()
}

// View Extensions
fun View.show() {
    visibility = View.VISIBLE
}

fun View.hide() {
    visibility = View.GONE
}

fun View.invisible() {
    visibility = View.INVISIBLE
}

// String Extensions
fun String.isValidEmail(): Boolean {
    return android.util.Patterns.EMAIL_ADDRESS.matcher(this).matches()
}

fun String.isValidPassword(): Boolean {
    return this.length >= 6
}

// Number Extensions
fun Int.toBoolean(): Boolean {
    return this == 1
}

fun Boolean.toInt(): Int {
    return if (this) 1 else 0
}

// Date Extensions
fun java.util.Date.toFormattedString(): String {
    val formatter = java.text.SimpleDateFormat("MMM dd, yyyy HH:mm", java.util.Locale.getDefault())
    return formatter.format(this)
}

// Network Extensions
fun Context.isNetworkAvailable(): Boolean {
    val connectivityManager = getSystemService(Context.CONNECTIVITY_SERVICE) as android.net.ConnectivityManager
    val networkInfo = connectivityManager.activeNetworkInfo
    return networkInfo != null && networkInfo.isConnected
}

// Color Extensions
fun Context.getColorCompat(colorRes: Int): Int {
    return androidx.core.content.ContextCompat.getColor(this, colorRes)
}

// Animation Extensions
fun View.fadeIn(duration: Long = 300) {
    this.alpha = 0f
    this.visibility = View.VISIBLE
    this.animate()
        .alpha(1f)
        .setDuration(duration)
        .setListener(null)
}

fun View.fadeOut(duration: Long = 300, onComplete: (() -> Unit)? = null) {
    this.animate()
        .alpha(0f)
        .setDuration(duration)
        .setListener(object : android.animation.Animator.AnimatorListener {
            override fun onAnimationStart(animation: android.animation.Animator) {}
            override fun onAnimationEnd(animation: android.animation.Animator) {
                visibility = View.GONE
                onComplete?.invoke()
            }
            override fun onAnimationCancel(animation: android.animation.Animator) {}
            override fun onAnimationRepeat(animation: android.animation.Animator) {}
        })
}