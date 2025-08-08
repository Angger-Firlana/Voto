package com.gerr.voto.ViewModell

import android.graphics.Bitmap
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerr.voto.data.APIRequest
import com.gerr.voto.data.Cart
import com.gerr.voto.data.User
import com.gerr.voto.data.Util
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject

class VotoViewModel : ViewModel(){
    private val _loginState = MutableStateFlow<Boolean?>(null)
    val loginState = _loginState.asStateFlow()

    private val _listProduct = MutableStateFlow(JSONArray())
    val listProduct = _listProduct.asStateFlow()

    private val _detailCamera = MutableStateFlow(JSONObject())
    val detailCamera = _detailCamera.asStateFlow()

    private val _postState = MutableStateFlow<Boolean?>(null)
    val postState = _postState.asStateFlow()

    private val _listHistory = MutableStateFlow(JSONArray())
    val listHistory = _listHistory.asStateFlow()

    private val _updateState = MutableStateFlow<Boolean?>(null)
    val updateState = _updateState.asStateFlow()

    fun login(email: String, password: String){
        viewModelScope.launch {
            try {
                val body = JSONObject().apply {
                    put("email", email)
                    put("password", password)
                }.toString()
                val req = APIRequest("api/auth", "POST").execute(body)
                if (req.code in 200 until 300){
                    val token = req.data
                    Util.token.value = token
                    getDataMe(token)
                    _loginState.value = true
                }else{
                    _loginState.value = false
                }
            }catch (e:Exception){
                Log.e("Error", "Error : $e")
            }
        }
    }

    fun getAllProduct(search: String? =null, categoryId: String? = null){
        viewModelScope.launch {
            try {
                val url = if(search!= null && categoryId!= null) "api/camera?categoryId=$categoryId&search=$search" else "api/camera"
                val req = APIRequest(url).execute()
                _listProduct.value = JSONArray(req.data)
            }catch (e:Exception){
                Log.e("Error", "Error : $e")
            }
        }
    }

    fun getImage(imagePath: String, callback: (Bitmap?) -> Unit){
        viewModelScope.launch {
            val req = APIRequest("images/$imagePath").getImage()
            callback(req)
        }
    }

    fun getDataMe(token: String){
        viewModelScope.launch {
            try{
                val req = APIRequest("api/me", token = token).execute()
                if(req.code in 200 until 300){
                    val dataUser = JSONObject(req.data)
                    Util.user.value = User(dataUser.getString("name"), dataUser.getString("username"), dataUser.getString("email"), dataUser.getString("phoneNumber"), dataUser.getString("address"), dataUser.getInt("votoken"))
                    Log.d("response", dataUser.toString())
                }else{
                    Log.d("Error", "")
                }
            }catch(e: Exception){
                Log.d("Error", "error: $e")
            }

        }
    }

    fun getDetailCamera(cameraId: Int){
        viewModelScope.launch {
            val req = APIRequest("api/camera/$cameraId").execute()
            _detailCamera.value = JSONObject(req.data)
        }
    }

    fun addToCart(cartItem: Cart){
        if(Util.cart.any{it.cameraId == cartItem.cameraId}){
            Util.cart.find{
                it.cameraId == cartItem.cameraId
            }!!.qty += cartItem.qty

        }else{
            Util.cart.add(
                cartItem
            )
        }
    }

    fun decreaseQtyCart(cameraId: Int) {
        val index = Util.cart.indexOfFirst { it.cameraId == cameraId }
        if (index != -1 && Util.cart[index].qty > 1) {
            Util.cart[index].qty--
        } else if (index != -1) {
            Util.cart.removeAt(index)  // Hapus item jika qty jadi 0
        }
    }

    fun plusQtyCart(cameraId: Int) {
        val index = Util.cart.indexOfFirst { it.cameraId == cameraId }
        if (index != -1) {
            Util.cart[index].qty++
        }
    }

    fun postTransaction(recipientName: String, recipientPhoneNumber: String,recipientAddress: String,totalPrice:Int, cartItem: List<Cart>){
        viewModelScope.launch {
            try {
                val body = JSONObject().apply {
                    put("recipientName", recipientName)
                    put("recipientPhoneNumber", recipientPhoneNumber)
                    put("shippingAddress", recipientAddress)
                    put("totalPrice", totalPrice)
                    put("items", JSONArray().apply {
                        cartItem.forEach {
                            put(JSONObject().apply {
                                put("cameraId", it.cameraId)
                                put("qty", it.qty)
                                put("subTotal", it.subTotal())
                            })
                        }
                    })
                }.toString()

                val req = APIRequest("api/transaction","POST", token = Util.token.value).execute(body)
                if(req.code in 200..300){
                    _postState.value = true
                }else{
                    _postState.value = false
                    Log.e("Error", "${req.code} : ${req.data}")
                }
            }catch (e: Exception){
                Log.e("Error", e.toString())
            }

        }
    }

    suspend fun getHistory(){
        viewModelScope.launch {
            val req = APIRequest("api/me/transaction", token = Util.token.value).execute()
            _listHistory.value = JSONArray(req.data)
        }
    }

    fun updateToken(token: Int){
        viewModelScope.launch {
            try {

                val req = APIRequest("api/me/votoken/update?value=$token", "PUT", token = Util.token.value).execute()
                if(req.code in 200 until 300){
                    _updateState.value = true
                    Log.d("updateResponse", "Update success")
                }else{
                    _updateState.value = true
                    Log.d("updateResponse", "Update failed")
                }
            }catch (e: Exception){
                Log.e("Error", "Failed to update : $e")
            }

        }
    }


}