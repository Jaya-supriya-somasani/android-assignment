package com.example.sampleproject

import android.content.Context
import android.text.Html
import android.view.LayoutInflater
import android.view.WindowManager
import androidx.appcompat.app.AlertDialog
import androidx.databinding.DataBindingUtil
import com.example.sampleproject.databinding.AlertDialogBinding

class QuoteAlertDialog(private val context: Context) {

    private var dialog: AlertDialog? = null

    fun show(message: String) {
        val dialogBinding: AlertDialogBinding = DataBindingUtil.inflate(
            LayoutInflater.from(context),
            R.layout.alert_dialog,
            null,
            false
        )

        dialogBinding.title = parsedMessage(message)

        dialog = AlertDialog.Builder(context)
            .setView(dialogBinding.root)
            .setCancelable(true)
            .create()

        dialogBinding.btnClose.setOnClickListener { dismiss() }
        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog?.show()
        dialog?.window?.setLayout(
            (context.resources.displayMetrics.widthPixels * 0.90).toInt(),
            WindowManager.LayoutParams.WRAP_CONTENT
        )
    }

    fun dismiss() {
        dialog?.dismiss()
        dialog = null
    }

    private fun parsedMessage(msg: String): String {
        var result = msg

        result = result.replace(Regex("\\\\u([0-9a-fA-F]{4})")) { match ->
            match.groupValues[1].toInt(16).toChar().toString()
        }

        result = Html.fromHtml(result, Html.FROM_HTML_MODE_LEGACY).toString()

        result = result.trim()

        return result
    }
}