package com.example.data_core.firebase
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseFuncService (
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
){
    private val collection = firestore.collection("users")

  /*
  *  suspend fun uploadContacto(contacto:Contacto){
  *  collection.document(contacto.id).set(contacto.toMap()).await
  *
  *
  *
  * */
}