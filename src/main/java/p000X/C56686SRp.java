package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.Closeable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.SRp */
/* loaded from: classes11.dex */
public final class C56686SRp extends AbstractC56687SRq implements Closeable {
    public static final String A03 = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL, '%s' TEXT NOT NULL, '%s' INTEGER);", "hits2", "hit_id", "hit_time", "hit_url", "hit_string", "hit_app_id");
    public static final String A04 = String.format("SELECT MAX(%s) FROM %s WHERE 1;", "hit_time", "hits2");
    public C56348S2d A00;
    public C58422TEq A01;
    public C58422TEq A02;

    public static final long A00(C56686SRp c56686SRp) {
        C58400TDc.A00();
        c56686SRp.A0N();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = c56686SRp.A0O().rawQuery("SELECT COUNT(*) FROM hits2", null);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                TVA.A0E(c56686SRp, "SELECT COUNT(*) FROM hits2", e, null, "Database error", 6);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public static final long A01(C56686SRp c56686SRp, String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = c56686SRp.A0O().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return 0L;
                }
                long j = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                TVA.A0E(c56686SRp, str, e, null, "Database error", 6);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final SQLiteDatabase A0O() {
        try {
            return this.A00.getWritableDatabase();
        } catch (SQLiteException e) {
            A0J("Error opening database", e);
            throw e;
        }
    }

    public final ArrayList A0P(long j) throws Throwable {
        Map map;
        C1ZW.A07(C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1))));
        C58400TDc.A00();
        A0N();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = A0O().query("hits2", new String[]{"hit_id", "hit_time", "hit_string", "hit_url", "hit_app_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Long.toString(j));
                try {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (cursorQuery.moveToFirst()) {
                        do {
                            long j2 = cursorQuery.getLong(0);
                            long j3 = cursorQuery.getLong(1);
                            String string = cursorQuery.getString(2);
                            String string2 = cursorQuery.getString(3);
                            int i = cursorQuery.getInt(4);
                            if (TextUtils.isEmpty(string)) {
                                map = new HashMap(0);
                            } else {
                                try {
                                    if (!string.startsWith("?")) {
                                        string = C18Q.A0H("?", string);
                                    }
                                    map = AbstractC48604NBw.A00(new URI(string));
                                } catch (URISyntaxException e) {
                                    A0K("Error parsing hit parameters", e);
                                    map = new HashMap(0);
                                }
                            }
                            boolean z = true;
                            if (!TextUtils.isEmpty(string2) && string2.startsWith("http:")) {
                                z = false;
                            }
                            arrayListA0t.add(new TMI(this, null, map, i, j3, j2, z));
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                    return arrayListA0t;
                } catch (SQLiteException e2) {
                    e = e2;
                    A0K("Error loading hits from the database", e);
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void A0Q() {
        A0N();
        AbstractC058503g.A03(A0O(), 1331138944);
    }

    public final void A0R(List list) {
        C58400TDc.A00();
        A0N();
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("hit_id");
        sb.append(" in (");
        for (int i = 0; i < list.size(); i++) {
            Number number = (Number) list.get(i);
            if (number == null || number.longValue() == 0) {
                throw new SQLiteException("Invalid hit id");
            }
            if (i > 0) {
                sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sb.append(number);
        }
        String strA0e = AnonymousClass001.A0e(")", sb);
        try {
            SQLiteDatabase sQLiteDatabaseA0O = A0O();
            A0H("Deleting dispatched hits. count", Integer.valueOf(list.size()));
            int iDelete = sQLiteDatabaseA0O.delete("hits2", strA0e, null);
            if (iDelete != list.size()) {
                TVA.A0E(this, Integer.valueOf(list.size()), Integer.valueOf(iDelete), strA0e, "Deleted fewer hits then expected", 5);
            }
        } catch (SQLiteException e) {
            A0K("Error deleting hits", e);
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        String str;
        try {
            this.A00.close();
        } catch (SQLiteException e) {
            e = e;
            str = "Sql error closing database";
            A0K(str, e);
        } catch (IllegalStateException e2) {
            e = e2;
            str = "Error closing database";
            A0K(str, e);
        }
    }
}
