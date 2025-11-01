package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.profilo.provider.constants.ExternalProviders;

/* renamed from: X.03g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC058503g {
    public static final ThreadLocal A00 = new ThreadLocal() { // from class: X.03h
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return Boolean.FALSE;
        }
    };

    public static void A03(SQLiteDatabase sQLiteDatabase, int i) {
        try {
            sQLiteDatabase.endTransaction();
            if (!sQLiteDatabase.inTransaction()) {
                A00.set(Boolean.FALSE);
            }
            ExternalProviders.A07.A00().A01(6, 22, i, 0, 0L);
        } catch (Throwable th) {
            AbstractC24870yj.A02(ExternalProviders.A07, i);
            throw th;
        }
    }

    public static void A00(int i) {
        if (A00.get() == Boolean.FALSE) {
            ExternalProviders.A07.A00().A01(6, 20, i, 0, 0L);
        }
    }

    public static void A01(SQLiteDatabase sQLiteDatabase, int i) {
        ExternalProviders.A07.A00().A01(6, 21, i, 0, 0L);
        sQLiteDatabase.beginTransaction();
        A00.set(Boolean.TRUE);
    }

    public static void A02(SQLiteDatabase sQLiteDatabase, int i) {
        ExternalProviders.A07.A00().A01(6, 21, i, 0, 0L);
        sQLiteDatabase.beginTransactionNonExclusive();
        A00.set(Boolean.TRUE);
    }
}
