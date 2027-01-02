package org.elnix.aura.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import io.github.elnix90.core.settings.SettingDao
import io.github.elnix90.core.settings.SettingEntity
import org.elnix.aura.database.daos.AddressDao
import org.elnix.aura.database.daos.BirthdateDao
import org.elnix.aura.database.daos.CustomNoteDetailDao
import org.elnix.aura.database.daos.EmailDao
import org.elnix.aura.database.daos.IdentityDao
import org.elnix.aura.database.daos.NameDao
import org.elnix.aura.database.daos.PhoneDao
import org.elnix.aura.database.daos.SurnameDao
import org.elnix.aura.database.entities.AddressEntity
import org.elnix.aura.database.entities.BirthdateEntity
import org.elnix.aura.database.entities.CustomNoteDetailEntity
import org.elnix.aura.database.entities.EmailEntity
import org.elnix.aura.database.entities.IdentityEntity
import org.elnix.aura.database.entities.NameEntity
import org.elnix.aura.database.entities.PhoneEntity
import org.elnix.aura.database.entities.SurnameEntity

@Database(
    entities = [
        EmailEntity::class,
        NameEntity::class,
        SurnameEntity::class,
        BirthdateEntity::class,
        AddressEntity::class,
        PhoneEntity::class,
        CustomNoteDetailEntity::class,
        IdentityEntity::class,
        SettingEntity::class,
    ],
    version = 4,
    exportSchema = true,
)
public abstract class AppDatabase : RoomDatabase() {
    public abstract fun emailDao(): EmailDao

    public abstract fun nameDao(): NameDao

    public abstract fun surnameDao(): SurnameDao

    public abstract fun birthdateDao(): BirthdateDao

    public abstract fun addressDao(): AddressDao

    public abstract fun phoneDao(): PhoneDao

    public abstract fun customNoteDetailDao(): CustomNoteDetailDao

    public abstract fun identityDao(): IdentityDao

    public abstract fun settingDao(): SettingDao

    public companion object {
        @Volatile
        private var sharedInstance: AppDatabase? = null

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE identities ADD COLUMN colorSecondary TEXT")
                db.execSQL("ALTER TABLE identities ADD COLUMN cardShape TEXT")
                db.execSQL("ALTER TABLE identities ADD COLUMN decorShape TEXT")
            }
        }

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE identities ADD COLUMN icon TEXT")
            }
        }

        public fun getInstance(context: Context): AppDatabase {
            val instance = sharedInstance
                ?: Room
                    .databaseBuilder(context.applicationContext, AppDatabase::class.java, "room")
                    .addMigrations(MIGRATION_2_3, MIGRATION_3_4)
                    .fallbackToDestructiveMigration(true)
                    .build()
            if (sharedInstance == null) sharedInstance = instance
            return instance
        }
    }
}
