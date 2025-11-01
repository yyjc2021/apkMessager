package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: X.4xq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105684xq extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        C24750yX.A0G(sQLiteDatabase, 0);
        AbstractC058503g.A00(-964877108);
        sQLiteDatabase.execSQL(" CREATE TABLE mutestatus (UserId INTEGER PRIMARY KEY,AppId INTEGER NOT NULL,MuteStatus TEXT NOT NULL,TimeStamp TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,AppVersion TEXT,DatabaseVersion INTEGER NOT NULL DEFAULT 3,IsAppActive INTEGER NOT NULL DEFAULT 0);");
        AbstractC058503g.A00(642207982);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        C24750yX.A0G(sQLiteDatabase, 0);
        C18960nH.A0F("DatabaseHelper", AbstractC10760Rg.A0q("Downgrading database from version ", " to ", ", recreating table", i, i2));
        AbstractC058503g.A00(1279974854);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS mutestatus");
        AbstractC058503g.A00(905277915);
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        C24750yX.A0G(sQLiteDatabase, 0);
        if (i < 3) {
            try {
                AbstractC058503g.A00(289012404);
                sQLiteDatabase.execSQL("ALTER TABLE mutestatus ADD COLUMN IsAppActive INTEGER NOT NULL DEFAULT 0");
                AbstractC058503g.A00(1935872081);
            } catch (SQLiteException e) {
                C18960nH.A0Q("DatabaseHelper", e, "Error adding COL_IS_APP_ACTIVE column during upgrade");
            }
        }
    }
}
