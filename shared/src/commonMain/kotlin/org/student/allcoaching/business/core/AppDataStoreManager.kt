package org.student.allcoaching.business.core

import org.student.allcoaching.common.Context
import org.student.allcoaching.common.getData
import org.student.allcoaching.common.putData

const val APP_DATASTORE = "com.student.allcoaching"

class AppDataStoreManager(val context: Context) : AppDataStore {

    override suspend fun setValue(
        key: String,
        value: String
    ) {
        context.putData(key, value)
    }

    override suspend fun readValue(
        key: String,
    ): String? {
        return context.getData(key)
    }
}