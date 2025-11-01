package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;

/* renamed from: X.GBg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34183GBg {
    public Cursor A03(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return this instanceof EYK ? ((AbstractC34183GBg) ((EYK) this).A00.get()).A03(uri, strArr, str, strArr2, str2) : A04(uri, strArr, str, strArr2, str2);
    }

    public Cursor A04(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteDatabase sQLiteDatabaseAVx;
        String str3;
        if (this instanceof EYM) {
            sQLiteDatabaseAVx = ((C44A) ((EYM) this).A00.A00.get()).A00.AVx();
            str3 = "properties";
        } else {
            if (!(this instanceof EYL)) {
                throw AnonymousClass001.A0p();
            }
            sQLiteDatabaseAVx = ((EYL) this).A00.get();
            str3 = "metainfo";
        }
        return sQLiteDatabaseAVx.query(str3, strArr, str, strArr2, null, null, str2, null);
    }
}
