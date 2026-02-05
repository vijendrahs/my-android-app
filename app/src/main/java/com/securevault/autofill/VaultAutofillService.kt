package com.securevault.autofill

import android.app.assist.AssistStructure
import android.os.CancellationSignal
import android.service.autofill.*
import android.view.autofill.AutofillId
import android.view.autofill.AutofillValue
import android.widget.RemoteViews
import com.securevault.R

class VaultAutofillService : AutofillService() {
    
    override fun onFillRequest(
        request: FillRequest,
        cancellationSignal: CancellationSignal,
        callback: FillCallback
    ) {
        val context = request.fillContexts
        val structure = context.last().structure
        
        val autofillFields = parseStructure(structure)
        
        if (autofillFields.isEmpty()) {
            callback.onSuccess(null)
            return
        }
        
        val response = createFillResponse(autofillFields)
        callback.onSuccess(response)
    }
    
    override fun onSaveRequest(request: SaveRequest, callback: SaveCallback) {
        // Not implementing save functionality for security reasons
        callback.onSuccess()
    }
    
    private fun parseStructure(structure: AssistStructure): List<AutofillField> {
        val fields = mutableListOf<AutofillField>()
        
        for (i in 0 until structure.windowNodeCount) {
            val windowNode = structure.getWindowNodeAt(i)
            val rootNode = windowNode.rootViewNode
            traverseNode(rootNode, fields)
        }
        
        return fields
    }
    
    private fun traverseNode(node: AssistStructure.ViewNode, fields: MutableList<AutofillField>) {
        val autofillHints = node.autofillHints
        
        if (autofillHints != null && autofillHints.isNotEmpty()) {
            val hint = autofillHints[0]
            when (hint) {
                "creditCardNumber", "cc-number" -> {
                    fields.add(AutofillField(node.autofillId!!, FieldType.CARD_NUMBER))
                }
                "creditCardExpirationDate", "cc-exp" -> {
                    fields.add(AutofillField(node.autofillId!!, FieldType.CARD_EXPIRY))
                }
                "creditCardSecurityCode", "cc-csc" -> {
                    fields.add(AutofillField(node.autofillId!!, FieldType.CARD_CVV))
                }
                "name", "cc-name" -> {
                    fields.add(AutofillField(node.autofillId!!, FieldType.CARD_HOLDER_NAME))
                }
            }
        }
        
        for (i in 0 until node.childCount) {
            traverseNode(node.getChildAt(i), fields)
        }
    }
    
    private fun createFillResponse(fields: List<AutofillField>): FillResponse {
        val builder = FillResponse.Builder()
        
        // Create a dataset for manual selection
        val presentation = RemoteViews(packageName, android.R.layout.simple_list_item_1).apply {
            setTextViewText(android.R.id.text1, "Autofill from Secure Vault")
        }
        
        val datasetBuilder = Dataset.Builder(presentation)
        
        fields.forEach { field ->
            // For security, we don't auto-fill sensitive data
            // User must authenticate and manually select
            datasetBuilder.setValue(
                field.autofillId,
                AutofillValue.forText("****"),
                presentation
            )
        }
        
        builder.addDataset(datasetBuilder.build())
        return builder.build()
    }
    
    data class AutofillField(
        val autofillId: AutofillId,
        val fieldType: FieldType
    )
    
    enum class FieldType {
        CARD_NUMBER,
        CARD_EXPIRY,
        CARD_CVV,
        CARD_HOLDER_NAME
    }
}
