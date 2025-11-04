package com.ne.samplenewars.FavNameModule
import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import kotlinx.coroutines.launch

/*
  Ye ViewModel direct AppDatabase se kaam karta hai.
  Yahan se hum Suff aur Fav dono table ka data load, add aur delete karte hain.
*/

class SharedNamesViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).appDao()

    private val _suffNames = MutableLiveData<List<SuffName>>()
    val suffNames: LiveData<List<SuffName>> = _suffNames

    private val _favNames = MutableLiveData<List<FavName>>()
    val favNames: LiveData<List<FavName>> = _favNames

    fun loadSuffNames() {
        viewModelScope.launch {
            // Agar pehli dafa app khuli hai to kuch static data insert kar dete hain
            if (dao.getAllSuffNames().isEmpty()) {
                val list = listOf(
                    SuffName(name = "Aiden"),
                    SuffName(name = "Ethan"),
                    SuffName(name = "Liam"),
                    SuffName(name = "Noah"),
                    SuffName(name = "Lucas")
                )
                list.forEach { dao.insertSuffName(it) }
                Log.d("VM_LOG", "Static Suff Names insert kar diye ✅")
            }
            _suffNames.postValue(dao.getAllSuffNames())
            Log.d("VM_LOG", "Suff names load ho gaye ✅")
        }
    }

    fun loadFavNames() {
        viewModelScope.launch {
            _favNames.postValue(dao.getAllFavNames())
            Log.d("VM_LOG", "Fav names load ho gaye ✅")
        }
    }

    fun addToFav(name: String) {
        viewModelScope.launch {
            dao.insertFavName(FavName(name = name))
            _favNames.postValue(dao.getAllFavNames())
            Log.d("VM_LOG", "$name fav table me add ho gaya ❤️")
        }
    }

    fun deleteFromFav(id: Long) {
        viewModelScope.launch {
            dao.deleteFavById(id)
            _favNames.postValue(dao.getAllFavNames())
            Log.d("VM_LOG", "Fav table se item delete hua ❌")
        }
    }
}
