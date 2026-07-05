package com.example.texttemplateapp

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class Template (
    val name: String,
    val text: String
)

class TemplateRepository(
    private val context: Context
) {
    fun saveTemplates(
        templates: List<Template>
    ) {
        val prefs = context.getSharedPreferences(
            "templates",
            Context.MODE_PRIVATE
        )

        val json = Gson().toJson(templates)

        prefs.edit()
            .putString("templates", json)
            .apply()
    }

    fun saveTemplate(template: Template) {
        val templates = loadTemplates().toMutableList()
        val index = templates.indexOfFirst {
            it.name == template.name
        }

        if (index != -1) {
            templates[index] = template
        } else {
            templates.add(template)
        }

        saveTemplates(templates)
    }

    fun deleteTemplate(name: String) {
        val templates = loadTemplates().toMutableList()

        templates.removeIf {
            it.name == name
        }

        saveTemplates(templates)
    }

    fun loadTemplates(): List<Template> {
        val prefs  =
            context.getSharedPreferences (
                "templates",
                Context.MODE_PRIVATE
            )

        val json = prefs.getString(
            "templates",
            null
        ) ?: return emptyList()

        val type =
            object: TypeToken<List<Template>>() {}.type

        return Gson().fromJson(json, type)
    }
}
