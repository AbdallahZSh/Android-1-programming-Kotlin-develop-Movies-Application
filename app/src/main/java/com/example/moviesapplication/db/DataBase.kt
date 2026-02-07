package com.example.moviesapplication.db
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.moviesapplication.model.Movie
import com.example.moviesapplication.model.Movie.Companion.COL_CATEGORY
import com.example.moviesapplication.model.Movie.Companion.COL_DETAILS
import com.example.moviesapplication.model.Movie.Companion.COL_IMAGE
import com.example.moviesapplication.model.Movie.Companion.COL_NAME
import com.example.moviesapplication.model.Movie.Companion.TABLE_NAME

class DataBase(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    private var db: SQLiteDatabase

    init {
        db = this.writableDatabase
    }

    override fun onCreate(p0: SQLiteDatabase?) {
        p0!!.execSQL(Movie.TABLE_CREATE)
        // جدول المستخدمين
//        p0.execSQL(TABLE_ACTIONMOVIES)
//        p0.execSQL(TABLE_CARTOONMOVIES)

    }

    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
        p0!!.execSQL("DROP TABLE IF EXISTS ${Movie.TABLE_NAME}")
//        p0.execSQL("DROP TABLE IF EXISTS $TABLE_ACTIONMOVIES")
//        p0.execSQL("DROP TABLE IF EXISTS $TABLE_CARTOONMOVIES")

        onCreate(p0)
    }

    companion object {
        const val DATABASE_NAME = "moviesdb"
        const val DATABASE_VERSION = 6

    }
    //*****************************************************************

    fun insertMovie(name: String, details: String, category: String, image: String): Boolean {
        val cv = ContentValues()
        cv.put(COL_NAME, name)
        cv.put(COL_DETAILS, details)
        cv.put(COL_CATEGORY, category)
        cv.put(COL_IMAGE, image)
        return db.insert(TABLE_NAME, null, cv) > 0
    }

    fun getViewMovie(): ArrayList<Movie> {
        val movieView = kotlin.collections.ArrayList<Movie>()
        val curser = db.rawQuery("select * from ${Movie.TABLE_NAME}", null)
        // curser عبارة عن نسخة من الجدول
        curser.moveToFirst()
        while (!curser.isAfterLast) {

            val mObject = Movie(
                curser.getString(curser.getColumnIndexOrThrow(Movie.COL_IMAGE)),
                curser.getString(curser.getColumnIndexOrThrow(Movie.COL_NAME)),
                curser.getString(curser.getColumnIndexOrThrow(Movie.COL_DETAILS)),
                curser.getString(curser.getColumnIndexOrThrow(Movie.COL_CATEGORY))
            )
//            )  //THIS w => object
            //لذلك انا بدي اخزن هذا الاوبجكت داخل المصفوفة
            movieView.add(mObject)
            curser.moveToNext() //يعني امشي على السطر الي بعده
        }
        curser.close() //lock to curser
        return movieView
    }

    fun deleteMovie(name: String): Boolean {
        return db.delete(TABLE_NAME, "$COL_NAME = ?", arrayOf(name)) > 0
    }
    fun searchMovie(searchName: String): ArrayList<Movie> {
        val list = ArrayList<Movie>()

        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_NAME WHERE $COL_NAME LIKE ?",
            arrayOf("%$searchName%") //this the word exsist of sentaxt
        )

        cursor.moveToFirst()
        while (!cursor.isAfterLast) {
            val movie = Movie(
                cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_DETAILS)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY))
            )
            list.add(movie)
            cursor.moveToNext()
        }

        cursor.close()
        return list
    }
//oldName
    fun updateMovie(oldName: String?, newName: String, newDetails: String, newCategory: String, newImage: String?): Boolean {
        val cv = ContentValues()
        cv.put(COL_NAME, newName)
        cv.put(COL_DETAILS, newDetails)
        cv.put(COL_CATEGORY, newCategory)
        cv.put(COL_IMAGE, newImage)
        return db.update(TABLE_NAME, cv, "$COL_NAME = ?", arrayOf(oldName)) > 0
    }
    fun getMoviesByCategory(category: String): ArrayList<Movie> {
        //جلبنا كل الأفلام من قاعدة البيانات حسب التصنيف، وحطيناها في القائمة اللي رح نعرضها في RecyclerView.
        val list = ArrayList<Movie>()
        val cursor = db.rawQuery(
            "SELECT * FROM listFilm WHERE $COL_CATEGORY = ?",
            arrayOf(category)
        )

        while (cursor.moveToNext()) {
            list.add(
                Movie(
                    cursor.getString(cursor.getColumnIndexOrThrow(Movie.COL_IMAGE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Movie.COL_NAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Movie.COL_DETAILS)),
                    cursor.getString(cursor.getColumnIndexOrThrow(Movie.COL_CATEGORY))
                )
            )
        }
        //curser => it about table copy
        //.moveToNext() => example loop
        //Movie => object
        // list.add => add object to list
        //list => array
        cursor.close()
        return list
    }
}

