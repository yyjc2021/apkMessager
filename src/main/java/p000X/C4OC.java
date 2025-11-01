package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.4OC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4OC extends SQLiteOpenHelper {
    public SQLiteDatabase A00;
    public U82 A01;
    public C4ZZ A02;
    public C4LC A03;
    public C47Y A04;
    public C4ZU A05;

    private void A00(SQLiteDatabase sQLiteDatabase) throws SQLException {
        AbstractC058503g.A00(1030865728);
        sQLiteDatabase.execSQL("PRAGMA defer_foreign_keys = ON");
        AbstractC058503g.A00(876326482);
        Iterator it = C4I2.A01(new C883749u(this.A01)).iterator();
        while (it.hasNext()) {
            String strA0Z = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", AnonymousClass001.A0h(it));
            AbstractC058503g.A00(-965982083);
            sQLiteDatabase.execSQL(strA0Z);
            AbstractC058503g.A00(-594913825);
        }
        AbstractC058503g.A00(1976812883);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS sqliteproc_metadata");
        AbstractC058503g.A00(-712954275);
        AbstractC058503g.A00(1166523650);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS sqliteproc_schema");
        AbstractC058503g.A00(-1932114081);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.A00 = sQLiteDatabase;
        C24750yX.A0F(C4VW.A00);
        C24750yX.A0G(sQLiteDatabase, 0);
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (this.A00 == null) {
            onConfigure(sQLiteDatabase);
        }
        AbstractC11170Te.A02("onCreate", 1958808839);
        try {
            C90644Kw.A03(sQLiteDatabase, "sqliteproc_metadata", InterfaceC101174nv.A00, InterfaceC101174nv.A01);
            C90644Kw.A03(sQLiteDatabase, "sqliteproc_schema", InterfaceC101204ny.A00, InterfaceC101204ny.A01);
            AbstractC11170Te.A00(102040505);
        } catch (Throwable th) {
            AbstractC11170Te.A00(895824256);
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (this.A00 == null) {
            onConfigure(sQLiteDatabase);
        }
        A00(sQLiteDatabase);
        onCreate(sQLiteDatabase);
        C4ZZ c4zz = this.A02;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add("metadata_version_downgrade");
        c4zz.BoS(hashSetA0x);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.A00 == null) {
            onConfigure(sQLiteDatabase);
        }
        U82 u82 = this.A01;
        String strA00 = C4I2.A00(new C883749u(u82), "__database__");
        AbstractC11170Te.A02("migrate", 1731506034);
        try {
            C4VW c4vw = C4VW.A00;
            C24750yX.A0F(c4vw);
            C4LC c4lc = this.A03;
            C24750yX.A0G(sQLiteDatabase, 0);
            sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
            new C90644Kw(u82, c4lc, this.A05, strA00 == null).A0A(this.A02);
            C24750yX.A0F(c4vw);
            sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
            AbstractC11170Te.A00(-1080327695);
        } catch (Throwable th) {
            AbstractC11170Te.A00(1309693588);
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (this.A00 == null) {
            onConfigure(sQLiteDatabase);
        }
        if (i < 3) {
            A00(sQLiteDatabase);
            onCreate(sQLiteDatabase);
            C4ZZ c4zz = this.A02;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            hashSetA0x.add("metadata_version_upgrade_old");
            c4zz.BoS(hashSetA0x);
            return;
        }
        AbstractC11170Te.A02("upgrade_metadata", -1719321993);
        C4VT.A00(sQLiteDatabase, "update_metadata_savepoint");
        AbstractC058503g.A00(-295715942);
        sQLiteDatabase.execSQL("PRAGMA defer_foreign_keys = ON");
        AbstractC058503g.A00(774941575);
        if (i == 3) {
            try {
                try {
                    AbstractC058503g.A00(-134207813);
                    sQLiteDatabase.execSQL("ALTER TABLE sqliteproc_metadata ADD COLUMN index_hash TEXT;");
                    AbstractC058503g.A00(-1409265254);
                    String strA0k = AbstractC10760Rg.A0k("CREATE TABLE _temp_sqliteproc_schema (", "_id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, table_name TEXT NOT NULL, name TEXT NOT NULL, type_name TEXT NOT NULL, default_value TEXT, is_nullable INTEGER NOT NULL, is_primary INTEGER NOT NULL, is_autoincrement INTEGER NOT NULL, is_deleted INTEGER NOT NULL, is_added INTEGER NOT NULL, foreign_table TEXT, foreign_column TEXT, on_foreign_key_update TEXT, on_foreign_key_delete TEXT", ")");
                    AbstractC058503g.A00(788577765);
                    sQLiteDatabase.execSQL(strA0k);
                    AbstractC058503g.A00(228951583);
                    String strA12 = AbstractC10760Rg.A12("INSERT OR IGNORE INTO _temp_sqliteproc_schema (", "_id, table_name, name, type_name, default_value, is_nullable, is_primary, is_autoincrement, is_deleted, is_added, foreign_table, foreign_column, on_foreign_key_update, on_foreign_key_delete", ")SELECT ", "_id, table_name, name, type_name, default_value, is_nullable, is_primary, is_autoincrement, is_deleted, is_added, foreign_table, foreign_column, on_foreign_key_update, on_foreign_key_delete", " FROM sqliteproc_schema;");
                    AbstractC058503g.A00(-176873696);
                    sQLiteDatabase.execSQL(strA12);
                    AbstractC058503g.A00(1393872108);
                    AbstractC058503g.A00(1728415561);
                    sQLiteDatabase.execSQL("DROP TABLE sqliteproc_schema;");
                    AbstractC058503g.A00(-1817531416);
                    String strA0k2 = AbstractC10760Rg.A0k("CREATE TABLE sqliteproc_schema (", "_id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, table_name TEXT NOT NULL, name TEXT NOT NULL, type_name TEXT NOT NULL, default_value TEXT, is_nullable INTEGER NOT NULL, is_primary INTEGER NOT NULL, is_autoincrement INTEGER NOT NULL, is_deleted INTEGER NOT NULL, is_added INTEGER NOT NULL, foreign_table TEXT, foreign_column TEXT, on_foreign_key_update TEXT, on_foreign_key_delete TEXT", ")");
                    AbstractC058503g.A00(-564102168);
                    sQLiteDatabase.execSQL(strA0k2);
                    AbstractC058503g.A00(-1398834549);
                    AbstractC058503g.A00(-1008897924);
                    sQLiteDatabase.execSQL("CREATE UNIQUE INDEX sqliteproc_schema_name_table_name ON sqliteproc_schema(name, table_name)");
                    AbstractC058503g.A00(-581202494);
                    String strA122 = AbstractC10760Rg.A12("INSERT OR IGNORE INTO sqliteproc_schema (", "_id, table_name, name, type_name, default_value, is_nullable, is_primary, is_autoincrement, is_deleted, is_added, foreign_table, foreign_column, on_foreign_key_update, on_foreign_key_delete", ")SELECT ", "_id, table_name, name, type_name, default_value, is_nullable, is_primary, is_autoincrement, is_deleted, is_added, foreign_table, foreign_column, on_foreign_key_update, on_foreign_key_delete", " FROM _temp_sqliteproc_schema;");
                    AbstractC058503g.A00(-1977747350);
                    sQLiteDatabase.execSQL(strA122);
                    AbstractC058503g.A00(1503411433);
                    AbstractC058503g.A00(-736911587);
                    sQLiteDatabase.execSQL("DROP TABLE _temp_sqliteproc_schema");
                    AbstractC058503g.A00(-1718174911);
                } catch (SQLException e) {
                    C4VT.A02(sQLiteDatabase, "update_metadata_savepoint");
                    C4VT.A01(sQLiteDatabase, "update_metadata_savepoint");
                    C4ZZ c4zz2 = this.A02;
                    c4zz2.BzX(e, "Failed to migrate table metadata, so dropping all tables");
                    A00(sQLiteDatabase);
                    onCreate(sQLiteDatabase);
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    hashSetA0x2.add("metadata_version_upgrade_error");
                    c4zz2.BoS(hashSetA0x2);
                }
            } finally {
                C4VT.A01(sQLiteDatabase, "update_metadata_savepoint");
            }
        }
        AbstractC11170Te.A00(-813160151);
    }
}
