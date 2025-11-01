package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.4VT, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4VT {
    public static void A00(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        String strA0Z = AbstractC10760Rg.A0Z("SAVEPOINT ", str);
        AbstractC058503g.A00(2024048005);
        sQLiteDatabase.execSQL(strA0Z);
        AbstractC058503g.A00(-409600105);
    }

    public static void A01(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        String strA0Z = AbstractC10760Rg.A0Z("RELEASE SAVEPOINT ", str);
        AbstractC058503g.A00(-340401824);
        sQLiteDatabase.execSQL(strA0Z);
        AbstractC058503g.A00(-641267135);
    }

    public static void A02(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        String strA0Z = AbstractC10760Rg.A0Z(";ROLLBACK TRANSACTION TO SAVEPOINT ", str);
        AbstractC058503g.A00(884432524);
        sQLiteDatabase.execSQL(strA0Z);
        AbstractC058503g.A00(-1777013282);
    }
}
