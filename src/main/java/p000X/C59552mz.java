package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.omnistore.OmnistoreIOException;

/* renamed from: X.2mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C59552mz {
    public final SQLiteDatabase A00;

    public C59552mz(SQLiteDatabase sQLiteDatabase) {
        this.A00 = sQLiteDatabase;
    }

    public SQLiteDatabase A00() throws OmnistoreIOException {
        SQLiteDatabase sQLiteDatabase = this.A00;
        if (sQLiteDatabase.isOpen()) {
            return sQLiteDatabase;
        }
        throw new OmnistoreIOException("SQLite database is closed");
    }
}
