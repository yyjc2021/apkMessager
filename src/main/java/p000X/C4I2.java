package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;

/* renamed from: X.4I2 */
/* loaded from: classes3.dex */
public abstract class C4I2 {
    public static String A00(C883749u c883749u, String str) {
        Object[] objArr = {"sqliteproc_metadata ", new String[]{"_id", "hash"}, "table_name = ?", new String[]{String.valueOf(str)}, null, null, null};
        Object obj = objArr[5];
        U82 u82 = c883749u.A00;
        Cursor cursorRawQuery = obj != null ? u82.AVx().rawQuery((String) objArr[5], (String[]) objArr[6]) : u82.AVx().query((String) objArr[0], (String[]) objArr[1], (String) objArr[2], (String[]) objArr[3], null, null, (String) objArr[4]);
        if (cursorRawQuery == null) {
            throw AnonymousClass001.A0L("cursor is null");
        }
        try {
            if (cursorRawQuery.isClosed()) {
                String stackTraceString = Log.getStackTraceString(null);
                C18960nH.A0E("AbstractDAOItem", stackTraceString);
                throw C18O.A0W("Can't access DAO when it is already closed: ", stackTraceString);
            }
            if (cursorRawQuery.moveToFirst()) {
                return cursorRawQuery.getString(1);
            }
            return null;
        } finally {
            cursorRawQuery.close();
        }
    }

    public static HashSet A01(C883749u c883749u) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        HashSet hashSet = new HashSet();
        Object[] objArr = {"sqliteproc_metadata ", new String[]{"_id", "table_name"}, null, null, null, null, null};
        Object obj = objArr[5];
        U82 u82 = c883749u.A00;
        Cursor cursorRawQuery = obj != null ? u82.AVx().rawQuery((String) objArr[5], (String[]) objArr[6]) : u82.AVx().query((String) objArr[0], (String[]) objArr[1], (String) objArr[2], (String[]) objArr[3], null, null, (String) objArr[4]);
        try {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    hashSet.add(cursorRawQuery.getString(1));
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
            hashSet.remove("__database__");
            return hashSet;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static void A02(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("table_name", str);
        contentValues.put("hash", str2);
        contentValues.put("index_hash", str3);
        AbstractC058503g.A00(318032543);
        sQLiteDatabase.insertWithOnConflict("sqliteproc_metadata", null, contentValues, 5);
        AbstractC058503g.A00(-1918534415);
    }

    public static void A03(SQLiteDatabase sQLiteDatabase, String str, C101184nw[] c101184nwArr) {
        sQLiteDatabase.delete("sqliteproc_schema", "table_name = ?", new String[]{str});
        ContentValues contentValues = new ContentValues();
        for (C101184nw c101184nw : c101184nwArr) {
            contentValues.put("table_name", str);
            contentValues.put("name", c101184nw.A05);
            contentValues.put("type_name", c101184nw.A09);
            contentValues.put("default_value", c101184nw.A01);
            contentValues.put("is_nullable", Boolean.valueOf(c101184nw.A0D));
            contentValues.put("is_primary", Boolean.valueOf(c101184nw.A0E));
            contentValues.put("is_autoincrement", Boolean.valueOf(c101184nw.A0B));
            contentValues.put("is_deleted", Boolean.valueOf(c101184nw.A0C));
            contentValues.put("is_added", Boolean.valueOf(c101184nw.A0A));
            contentValues.put("foreign_table", c101184nw.A04);
            contentValues.put("foreign_column", c101184nw.A03);
            contentValues.put("on_foreign_key_update", c101184nw.A07);
            contentValues.put("on_foreign_key_delete", c101184nw.A06);
            AbstractC058503g.A00(-497728300);
            sQLiteDatabase.insert("sqliteproc_schema", null, contentValues);
            AbstractC058503g.A00(1954988663);
        }
    }
}
