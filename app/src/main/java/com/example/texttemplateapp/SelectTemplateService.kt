package com.example.texttemplateapp

import android.content.Intent
import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class SelectTemplateService : InputMethodService() {
    override fun onCreateInputView(): View {
        val view = layoutInflater.inflate(
            R.layout.select_template_service,
            null,
            false
        )
        val container = view.findViewById<LinearLayout>(R.id.buttonContainer)

        val repository = TemplateRepository(this)

        for (template in repository.loadTemplates()) {
            val button = Button(this)

            button.text = template.name

            container.addView(button)

            button.setOnClickListener {
                val intent = Intent(this, UseTemplateActivity::class.java)

                intent.putExtra(
                    "template_text",
                    template.text
                )

                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                switchToNextInputMethod(false)
            }
        }

        return view
    }
}