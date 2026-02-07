package com.example.moviesapplication.moviesAdapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.moviesapplication.R
import com.example.moviesapplication.db.DataBase
import com.example.moviesapplication.model.Movie

// var data: ArrayList<Movie>) :
class MovieAdapter(
    private val context: Context,
    private var data: ArrayList<Movie>,
    private val onItemClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.abdellah>() {
    //كل عنصر الآن مرتبط مباشرة بالـ  item_movie
    class abdellah(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivImage = itemView.findViewById<ImageView>(R.id.ivImage)
        val tvName = itemView.findViewById<TextView>(R.id.tvName)
        val tvDetails = itemView.findViewById<TextView>(R.id.tvDetails)
    }

    fun setList(newList: ArrayList<Movie>) {
        data = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): abdellah {
        val root = LayoutInflater.from(parent.context)
            .inflate(R.layout.move_item, parent, false)
        return abdellah(root)
    }

    //عرض كل بيانات الفيلمonBindViewHolder
    override fun onBindViewHolder(holder: abdellah, position: Int) {
        val movie = data[position]

//        val imageResId = holder.itemView.context.resources.getIdentifier(
//            movie.image,   // الاسم المخزن في DB
//            "drawable",
//            holder.itemView.context.packageName
//        )


        val context = holder.itemView.context
        val imageResId = context.resources.getIdentifier(movie.image, "drawable", context.packageName)

        holder.ivImage.load(
            if (imageResId != 0) imageResId else R.drawable.action2
        ) {
            placeholder(R.drawable.action)
            error(R.drawable.action1)
        }


        //       holder.ivImage.setImageResource(movie.image)
        holder.tvName.text = movie.name
        holder.tvDetails.text = movie.details
        //this holder display list movies
        holder.itemView.setOnClickListener { onItemClick(movie) }
        //------------------------------------------------------------------------------------------------------------------
        //this holder to road press long item, display popup_menu(edit , delete)
        holder.itemView.setOnLongClickListener {
            val popup = PopupMenu(context, holder.itemView) //عند الضغط مطول فهذا السطر ينشأ popup
            popup.menuInflater.inflate(R.menu.popup_card, popup.menu) //طبعا هذه للربط المينو
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    /*This code is about:
                    Click on the Edit option from the PopupMenu to modify the movie data (name, details, classification), and update it directly in the database and RecyclerView.*/
                    R.id.menu_edit -> {
                        Toast.makeText(context, "Edit ${movie.name}", Toast.LENGTH_SHORT).show()
                        // إنشاء Dialog لتعديل البيانات
                        val dialogView = LayoutInflater.from(context).inflate(R.layout.activity_alert_dialog_edit_film, null) // هذا السطر فقط لتحويل واجهة xml الي فيو لعرضها ك dialog
                        //هذول عرفتهم لتعنديل البيانات الفيلم المدخلة طبعا
                        val etName = dialogView.findViewById<EditText>(R.id.etName)
                        val etDetails = dialogView.findViewById<EditText>(R.id.etDetails)
                        val etCategory = dialogView.findViewById<EditText>(R.id.etCategory)

                        // تخزين داخل الحقول بالقيم الحالية للعرض
                        etName.setText(movie.name)
                        etDetails.setText(movie.details)
                        etCategory.setText(movie.category)
                        val oldName = movie.name

                        val builder = AlertDialog.Builder(context)
                        builder.setTitle(" Edit Film")
                        builder.setView(dialogView)
                        builder.setPositiveButton("save") { _, _ ->
                                val newName = etName.text.toString()
                                val newDetails = etDetails.text.toString()
                                val newCategory = etCategory.text.toString()

                                // تحديث قاعدة البيانات
                                val db = DataBase(context)
                                val updated = db.updateMovie(
                                    oldName =oldName,
                                    newName = newName,
                                    newDetails = newDetails,
                                    newCategory = newCategory,
                                    newImage = movie.image
                                )

                                if (updated) {
                                    // تحديث القائمة والـ RecyclerView مباشرة
                                    movie.name = newName
                                    movie.details = newDetails
                                    movie.category = newCategory
                                    notifyItemChanged(holder.adapterPosition)

                                    Toast.makeText(context, "Edit ${movie.name} Successfully", Toast.LENGTH_SHORT).show()
                                } else {
                                    Toast.makeText(context, "Failed Edit", Toast.LENGTH_SHORT).show()
                                }
                            }
                            .setNegativeButton("cancel", null).show()

                        true
                    }
//--------------------------------------------------------------------------------------------------------------------------------------------------------
                    R.id.menu_delete -> {
                        val db = DataBase(context)
                        val deleted = db.deleteMovie(movie.name.toString()) // حسب الاسم

                        if (deleted) {
                            val position = holder.adapterPosition
                            data.removeAt(position)
                            notifyItemRemoved(position)
                            Toast.makeText(context, "Delete ${movie.name} Successfully", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "Failed to Delete", Toast.LENGTH_SHORT).show()
                        }
                        true //بمعنى انهي لا يوجد ولا اي اجراء
                    }

                    else -> false
                }
            }
            popup.show()
            true
        }
    }

    override fun getItemCount() = data.size
}