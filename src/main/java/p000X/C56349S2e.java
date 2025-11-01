package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: X.S2e, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56349S2e extends SQLiteOpenHelper implements UAW {
    public Object A00;

    @Override // p000X.UAW
    public void AFS() {
        getWritableDatabase().delete("contacts_upload_snapshot", null, null);
    }

    @Override // p000X.UAW
    public SQLiteDatabase AVx() {
        return getWritableDatabase();
    }

    @Override // p000X.UAW
    public void CpZ(SgB sgB) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (writableDatabase != null) {
            synchronized (this.A00) {
                try {
                    writableDatabase.delete("contacts_upload_snapshot", AbstractC10760Rg.A0k("local_contact_id", "= ", String.valueOf(sgB.A00)), null);
                } catch (SQLiteException unused) {
                }
            }
        }
    }

    @Override // p000X.UAW
    public void DJF(SgB sgB) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        AbstractC93744aC.A15(contentValues, "local_contact_id", sgB.A00);
        contentValues.put("contact_hash", sgB.A02);
        if (writableDatabase != null) {
            synchronized (this.A00) {
                try {
                    AbstractC058503g.A00(-176569947);
                    writableDatabase.replaceOrThrow("contacts_upload_snapshot", null, contentValues);
                    AbstractC058503g.A00(568650322);
                } catch (SQLiteException unused) {
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        AbstractC058503g.A00(1099882532);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS contacts_upload_snapshot (local_contact_id INTEGER PRIMARY KEY, contact_hash TEXT, contact_extra_fields_hash TEXT);");
        AbstractC058503g.A00(394701484);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i != 200) {
            AbstractC058503g.A00(-288956788);
            sQLiteDatabase.execSQL(AbstractC93724aA.A00(634));
            AbstractC058503g.A00(-638734661);
            onCreate(sQLiteDatabase);
            return;
        }
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(contacts_upload_snapshot)", null);
        while (cursorRawQuery.moveToNext()) {
            try {
                if ("contact_extra_fields_hash".equalsIgnoreCase(cursorRawQuery.getString(1))) {
                    return;
                }
            } finally {
                cursorRawQuery.close();
            }
        }
        cursorRawQuery.close();
        AbstractC058503g.A00(-1058174775);
        sQLiteDatabase.execSQL(AbstractC93724aA.A00(572));
        AbstractC058503g.A00(-945807519);
    }
}
