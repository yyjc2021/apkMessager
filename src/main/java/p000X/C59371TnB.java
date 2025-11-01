package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.TnB */
/* loaded from: classes11.dex */
public final class C59371TnB implements InterfaceC60209UDo, InterfaceC60114U8p, U74 {
    public static final TGQ A05 = new TGQ("proto");
    public InterfaceC60112U8n A00;
    public T88 A01;
    public C56347S2c A02;
    public InterfaceC60115U8q A03;
    public InterfaceC60115U8q A04;

    public static SQLiteDatabase A00(C59371TnB c59371TnB) {
        C56347S2c c56347S2c = c59371TnB.A02;
        c56347S2c.getClass();
        InterfaceC60115U8q interfaceC60115U8q = c59371TnB.A03;
        long jBJb = interfaceC60115U8q.BJb();
        while (true) {
            try {
                return c56347S2c.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (interfaceC60115U8q.BJb() >= ((SRG) c59371TnB.A01).A00 + jBJb) {
                    throw new C59883TzF("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public static Long A01(SQLiteDatabase sQLiteDatabase, AbstractC57228SjF abstractC57228SjF) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        SRC src = (SRC) abstractC57228SjF;
        ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(src.A01, String.valueOf(TKU.A00(src.A00))));
        byte[] bArr = src.A02;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayListA0v.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayListA0v.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String A02(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((SRH) ((AbstractC57719Stt) it.next())).A00);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        return C18P.A0o(sb);
    }

    public static void A03(SQLiteDatabase sQLiteDatabase, C59371TnB c59371TnB) {
        InterfaceC60115U8q interfaceC60115U8q = c59371TnB.A03;
        long jBJb = interfaceC60115U8q.BJb();
        while (true) {
            try {
                AbstractC058503g.A01(sQLiteDatabase, -1888240604);
                return;
            } catch (SQLiteDatabaseLockedException e) {
                if (interfaceC60115U8q.BJb() >= ((SRG) c59371TnB.A01).A00 + jBJb) {
                    throw new C59883TzF("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // p000X.InterfaceC60114U8p
    public void ClS(SYX syx, String str, long j) {
        int i;
        SQLiteDatabase sQLiteDatabaseA00 = A00(this);
        AbstractC058503g.A01(sQLiteDatabaseA00, -1684447961);
        try {
            Cursor cursorRawQuery = sQLiteDatabaseA00.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(syx.number_)});
            try {
                boolean zA1T = C18O.A1T(cursorRawQuery.getCount());
                cursorRawQuery.close();
                if (zA1T) {
                    String strA0X = AbstractC10760Rg.A0X("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", j, " WHERE log_source = ? AND reason = ?");
                    String[] strArr = {str, Integer.toString(syx.number_)};
                    AbstractC058503g.A00(-776868755);
                    sQLiteDatabaseA00.execSQL(strA0X, strArr);
                    i = -195764110;
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("log_source", str);
                    contentValues.put("reason", Integer.valueOf(syx.number_));
                    AbstractC93744aC.A15(contentValues, "events_dropped_count", j);
                    AbstractC058503g.A00(-1871575072);
                    sQLiteDatabaseA00.insert("log_event_dropped", null, contentValues);
                    i = 1157403685;
                }
                AbstractC058503g.A00(i);
                sQLiteDatabaseA00.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseA00, 1571926387);
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        } catch (Throwable th2) {
            AbstractC058503g.A03(sQLiteDatabaseA00, -1029534431);
            throw th2;
        }
    }

    @Override // p000X.InterfaceC60209UDo
    public void ClW(AbstractC57228SjF abstractC57228SjF, long j) {
        SQLiteDatabase sQLiteDatabaseA00 = A00(this);
        AbstractC058503g.A01(sQLiteDatabaseA00, -1684447961);
        try {
            ContentValues contentValues = new ContentValues();
            AbstractC93744aC.A15(contentValues, "next_request_ms", j);
            SRC src = (SRC) abstractC57228SjF;
            String str = src.A01;
            SU6 su6 = src.A00;
            if (sQLiteDatabaseA00.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(TKU.A00(su6))}) < 1) {
                contentValues.put("backend_name", str);
                contentValues.put("priority", Integer.valueOf(TKU.A00(su6)));
                AbstractC058503g.A00(498492685);
                sQLiteDatabaseA00.insert("transport_contexts", null, contentValues);
                AbstractC058503g.A00(1077678408);
            }
            sQLiteDatabaseA00.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA00, 1571926387);
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA00, -1029534431);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A02.close();
    }
}
