package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.os.SystemClock;
import java.io.File;
import java.util.HashSet;

/* renamed from: X.S2d, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56348S2d extends SQLiteOpenHelper {
    public final /* synthetic */ C56686SRp A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C56348S2d(Context context, C56686SRp c56686SRp) {
        super(context, "google_analytics_v4.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.A00 = c56686SRp;
    }

    public static HashSet A00(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(str) + 22);
        sbA0l.append(AnonymousClass000.A00(185));
        sbA0l.append(str);
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(AnonymousClass001.A0e(" LIMIT 0", sbA0l), null);
        try {
            for (String str2 : cursorRawQuery.getColumnNames()) {
                hashSetA0x.add(str2);
            }
            return hashSetA0x;
        } finally {
            cursorRawQuery.close();
        }
    }

    private final boolean A01(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                boolean zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
                return zMoveToFirst;
            } catch (SQLiteException e) {
                this.A00.A0L("Error querying for table", str, e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        C56686SRp c56686SRp = this.A00;
        C58422TEq c58422TEq = c56686SRp.A02;
        if (!c58422TEq.A00(3600000L)) {
            throw new SQLiteException("Database open failed");
        }
        try {
            return super.getWritableDatabase();
        } catch (SQLiteException unused) {
            c58422TEq.A00 = SystemClock.elapsedRealtime();
            TVA.A0F(c56686SRp, "Opening the database failed, dropping the table and recreating it", 6);
            ((TVA) c56686SRp).A00.A00.getDatabasePath("google_analytics_v4.db").delete();
            try {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                c58422TEq.A00 = 0L;
                return writableDatabase;
            } catch (SQLiteException e) {
                c56686SRp.A0K("Failed to open freshly created database", e);
                throw e;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        String path = sQLiteDatabase.getPath();
        try {
            if (Integer.parseInt(Build.VERSION.SDK) >= 9) {
                File file = new File(path);
                file.setReadable(false, false);
                file.setWritable(false, false);
                file.setReadable(true, true);
                file.setWritable(true, true);
            }
        } catch (NumberFormatException unused) {
            AbstractC57720Stu.A00("Invalid version number", Build.VERSION.SDK);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onOpen(SQLiteDatabase sQLiteDatabase) throws SQLException {
        int i;
        int i2 = 0;
        if (A01(sQLiteDatabase, "hits2")) {
            HashSet hashSetA00 = A00(sQLiteDatabase, "hits2");
            String[] strArr = {"hit_id", "hit_string", "hit_time", "hit_url"};
            int i3 = 0;
            do {
                String str = strArr[i3];
                if (!hashSetA00.remove(str)) {
                    String strValueOf = String.valueOf(str);
                    throw new SQLiteException(AbstractC44812L6r.A10(strValueOf.length(), "Database hits2 is missing required column: ", strValueOf));
                }
                i3++;
            } while (i3 < 4);
            boolean zRemove = hashSetA00.remove("hit_app_id");
            if (!hashSetA00.isEmpty()) {
                throw new SQLiteException("Database hits2 has extra columns");
            }
            if (!zRemove) {
                AbstractC058503g.A00(1723904935);
                sQLiteDatabase.execSQL("ALTER TABLE hits2 ADD COLUMN hit_app_id INTEGER");
                i = -879796319;
            }
            if (A01(sQLiteDatabase, "properties")) {
                AbstractC058503g.A00(-704795070);
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS properties ( app_uid INTEGER NOT NULL, cid TEXT NOT NULL, tid TEXT NOT NULL, params TEXT NOT NULL, adid INTEGER NOT NULL, hits_count INTEGER NOT NULL, PRIMARY KEY (app_uid, cid, tid)) ;");
                AbstractC058503g.A00(-32037223);
                return;
            }
            HashSet hashSetA002 = A00(sQLiteDatabase, "properties");
            String[] strArr2 = {"app_uid", "cid", "tid", "params", "adid", "hits_count"};
            do {
                String str2 = strArr2[i2];
                if (!hashSetA002.remove(str2)) {
                    String strValueOf2 = String.valueOf(str2);
                    throw new SQLiteException(AbstractC44812L6r.A10(strValueOf2.length(), "Database properties is missing required column: ", strValueOf2));
                }
                i2++;
            } while (i2 < 6);
            if (!hashSetA002.isEmpty()) {
                throw new SQLiteException("Database properties table has extra columns");
            }
            return;
        }
        String str3 = C56686SRp.A03;
        AbstractC058503g.A00(1798324468);
        sQLiteDatabase.execSQL(str3);
        i = -1547315388;
        AbstractC058503g.A00(i);
        if (A01(sQLiteDatabase, "properties")) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
