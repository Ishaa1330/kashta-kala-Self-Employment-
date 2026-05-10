package com.example.kashta_kala

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.ComponentActivity
import android.widget.Toast
import com.itextpdf.text.Document
import com.itextpdf.text.Paragraph
import com.itextpdf.text.pdf.PdfWriter
import java.io.FileOutputStream
import android.widget.Button

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val customerNameInput =
            findViewById<EditText>(R.id.customerNameInput)

        val furnitureSpinner =
            findViewById<Spinner>(R.id.furnitureSpinner)

        val furnitureImage =
            findViewById<ImageView>(R.id.furnitureImage)

        val aiFurnitureImage =
            findViewById<ImageView>(R.id.aiFurnitureImage)

        val aiSuggestionText =
            findViewById<TextView>(R.id.aiSuggestionText)

        val lengthInput =
            findViewById<EditText>(R.id.lengthInput)

        val widthInput =
            findViewById<EditText>(R.id.widthInput)

        val materialSpinner =
            findViewById<Spinner>(R.id.materialSpinner)

        val calculateButton =
            findViewById<Button>(R.id.calculateButton)

        val resetButton =
            findViewById<Button>(R.id.resetButton)

        val saveButton =
            findViewById<Button>(R.id.saveButton)

        val pdfButton =
            findViewById<Button>(R.id.pdfButton)

        val resultText =
            findViewById<TextView>(R.id.resultText)

        val sharedPreferences =
            getSharedPreferences(
                "KashtaKalaData",
                Context.MODE_PRIVATE
            )

        val materials = arrayOf(
            "Plywood",
            "Teak Wood",
            "Oak Wood"
        )

        val materialAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            materials
        )

        materialSpinner.adapter = materialAdapter

        val furnitureItems = arrayOf(
            "Sofa",
            "Bed",
            "Chair",
            "Dining Table"
        )

        val furnitureAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            furnitureItems
        )

        furnitureSpinner.adapter = furnitureAdapter

        val sofaImages = arrayOf(
            R.drawable.sofa1,
            R.drawable.sofa2,
            R.drawable.sofa3
        )

        val bedImages = arrayOf(
            R.drawable.bed1,
            R.drawable.bed2,
            R.drawable.bed3
        )

        val chairImages = arrayOf(
            R.drawable.chair1,
            R.drawable.chair2,
            R.drawable.chair3
        )

        val tableImages = arrayOf(
            R.drawable.table1,
            R.drawable.table2,
            R.drawable.table3
        )

        furnitureSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    when (position) {

                        0 -> {

                            furnitureImage.setImageResource(R.drawable.sofa)

                            val randomImage =
                                sofaImages[(0..2).random()]

                            aiFurnitureImage.setImageResource(randomImage)

                            aiFurnitureImage.setOnClickListener {

                                Toast.makeText(
                                    this@MainActivity,
                                    "Selected Sofa Design",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            aiSuggestionText.text =
                                "AI Suggestion: Teak Wood gives premium sofa finish."
                        }

                        1 -> {

                            furnitureImage.setImageResource(R.drawable.bed)

                            val randomImage =
                                bedImages[(0..2).random()]

                            aiFurnitureImage.setImageResource(randomImage)
                            aiFurnitureImage.setOnClickListener {

                                Toast.makeText(
                                    this@MainActivity,
                                    "Selected Bed Design",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            aiSuggestionText.text =
                                "AI Suggestion: Plywood is durable and budget friendly for beds."
                        }

                        2 -> {

                            furnitureImage.setImageResource(R.drawable.chair)

                            val randomImage =
                                chairImages[(0..2).random()]

                            aiFurnitureImage.setImageResource(randomImage)
                            aiFurnitureImage.setOnClickListener {

                                Toast.makeText(
                                    this@MainActivity,
                                    "Selected Chair Design",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            aiSuggestionText.text =
                                "AI Suggestion: Oak wood chairs are stylish and strong."
                        }

                        3 -> {

                            furnitureImage.setImageResource(R.drawable.table)

                            val randomImage =
                                tableImages[(0..2).random()]

                            aiFurnitureImage.setImageResource(randomImage)
                            aiFurnitureImage.setOnClickListener {

                                Toast.makeText(
                                    this@MainActivity,
                                    "Selected Table Design",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            aiSuggestionText.text =
                                "AI Suggestion: Dining tables look elegant with teak finish."

                        }
                    }
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {

                }
            }

        calculateButton.setOnClickListener {

            try {

                val customerName =
                    customerNameInput.text.toString()

                val length =
                    lengthInput.text.toString().toDouble()

                val width =
                    widthInput.text.toString().toDouble()

                val area = length * width

                val selectedFurniture =
                    furnitureSpinner.selectedItem.toString()

                val selectedMaterial =
                    materialSpinner.selectedItem.toString()

                var pricePerSqFt = 500

                if (selectedMaterial == "Teak Wood") {
                    pricePerSqFt = 900
                }

                if (selectedMaterial == "Oak Wood") {
                    pricePerSqFt = 1200
                }

                val totalCost = area * pricePerSqFt

                resultText.text =

                    "=========== QUOTATION ===========\n\n" +

                            "Customer Name : $customerName\n\n" +

                            "Furniture Type : $selectedFurniture\n\n" +

                            "Material Type : $selectedMaterial\n\n" +

                            "Length : $length ft\n\n" +

                            "Width : $width ft\n\n" +

                            "Total Area : $area sq.ft\n\n" +

                            "Estimated Cost : ₹$totalCost\n\n" +

                            "Thank You For Visiting Kashta-Kala 🙏\n\n" +
                            "    ... do visit again 😊..."

            } catch (e: Exception) {

                Toast.makeText(
                    this,
                    "Please Enter Valid Inputs",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        resetButton.setOnClickListener {

            customerNameInput.text.clear()

            lengthInput.text.clear()

            widthInput.text.clear()

            resultText.text = "Result"

            materialSpinner.setSelection(0)

            furnitureSpinner.setSelection(0)
        }

        saveButton.setOnClickListener {

            val editor = sharedPreferences.edit()

            editor.putString(
                "savedQuotation",
                resultText.text.toString()
            )

            editor.apply()

            Toast.makeText(
                this,
                "Quotation Saved Successfully",
                Toast.LENGTH_SHORT
            ).show()
        }

        val savedData = sharedPreferences.getString(
            "savedQuotation",
            ""
        )

        pdfButton.setOnClickListener {

            try {

                val document = Document()

                val downloadsPath =
                    android.os.Environment
                        .getExternalStoragePublicDirectory(
                            android.os.Environment.DIRECTORY_DOWNLOADS
                        )

                val file =
                    java.io.File(
                        downloadsPath,
                        "KashtaKalaQuotation.pdf"
                    )

                PdfWriter.getInstance(
                    document,
                    FileOutputStream(file)
                )

                document.open()

                document.add(
                    Paragraph(resultText.text.toString())
                )

                document.close()

                Toast.makeText(
                    this@MainActivity,
                    "PDF Saved in Downloads",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: Exception) {

                Toast.makeText(
                    this@MainActivity,
                    e.toString(),
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        resultText.text = savedData
    }
}