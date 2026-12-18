package repositori

import modeldata.Siswa

interface RepositorySisswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSatuSiswa(id: Long): Siswa?
    suspend fun editSatuSiswa(id: Long, siswa: Siswa)
    suspend fun hapusSatuSiswa(id: Long)
}
class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection(collectionPath="siswa")

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            collection.get().await().documents.map { doc ->
                Siswa(
                    id = doc.getLong(field = "id") ?: 0,
                    nama = doc.getString(field = "nama") ?: "",
                    alamat = doc.getString(field = "alamat") ?: "",
                    telpon = doc.getString(field = "telpon") ?: ""
                )
            }
        } catch (e: Exception) {}
        emptyList()
    }
}