package com.example.texttemplateapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.activity.ComponentActivity

class ManageTemplateActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.manage_template_activity)

        val repository = TemplateRepository(this)
        val addButton = findViewById<Button>(R.id.addButton)
        val container =
            findViewById<LinearLayout>(
                R.id.templateContainer
            )

        addButton.setOnClickListener {
            val editorLayout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
            }
            val nameEdit = EditText(this).apply {
                hint = "テンプレート名"
            }
            val textEdit = EditText(this).apply {
                hint = "テンプレート本文"
            }
            editorLayout.addView(nameEdit)
            editorLayout.addView(textEdit)

            AlertDialog.Builder(this)
                .setTitle("テンプレート名")
                .setView(editorLayout)
                .setPositiveButton("OK") { _, _ ->
                    // テンプレートデータ作成
                    val name = nameEdit.text.toString()
                    val text = textEdit.text.toString()
                    repository.saveTemplate(
                        Template(
                            name = name,
                            text = text
                        )
                    )
                    refreshTemplateList(container, repository)
                }
                .setNegativeButton("キャンセル", null)
                .show()
        }

        val templates = repository.loadTemplates()
        for (template in templates) {
            val editButton = Button(this)
            editButton.text = template.name
            editButton.setOnClickListener {
                refreshTemplateList(container, repository)
            }
        }

        refreshTemplateList(container, repository)
    }

    private fun refreshTemplateList(
        container: LinearLayout,
        repository: TemplateRepository
    ) {
        container.removeAllViews()

        val templates = repository.loadTemplates()
        for (template in templates) {
            val editButton = Button(this)
            editButton.text = template.name

            editButton.setOnClickListener {
                val editorLayout = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                }
                val nameEdit = EditText(this).apply {
                    hint = "テンプレート名"
                }
                nameEdit.setText(template.name)
                val textEdit = EditText(this).apply {
                    hint = "テンプレート本文"
                }
                textEdit.setText(template.text)
                editorLayout.addView(nameEdit)
                editorLayout.addView(textEdit)

                AlertDialog.Builder(this)
                    .setTitle("テンプレート名")
                    .setView(editorLayout)
                    .setPositiveButton("OK") { _, _ ->
                        // テンプレートデータ更新
                        val name = nameEdit.text.toString()
                        val text = textEdit.text.toString()
                        if (template.name != name) {
                            // テンプレートの名前が変わる場合は変更前のテンプレートを削除する
                            repository.deleteTemplate(template.name)
                        } else {
                            // 何もしない
                        }
                        repository.saveTemplate(
                            Template(
                                name = name,
                                text = text
                            )
                        )
                        refreshTemplateList(container, repository)
                    }
                    .setNegativeButton("キャンセル", null)

                    .setNeutralButton("削除", ) { _, _ ->
                        repository.deleteTemplate(template.name)
                        refreshTemplateList(container, repository)
                    }
                    .show()
            }

            container.addView(editButton)
        }
    }
}
