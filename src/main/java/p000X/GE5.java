package p000X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

/* loaded from: classes7.dex */
public final class GE5 {
    public static final String[] A02 = {"value"};
    public ContentResolver A00;
    public Uri A01;

    public long A00(C4JC c4jc) throws NumberFormatException {
        long j = -1;
        String strA01 = A01(c4jc);
        if (strA01 == null) {
            return -1L;
        }
        try {
            j = Long.parseLong(strA01);
            return j;
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    public String A01(C4JC c4jc) {
        Cursor cursorA01 = C09J.A01(this.A00, this.A01, "key=?", null, A02, new String[]{c4jc.A01()}, -324011147);
        if (cursorA01 != null) {
            try {
                if (cursorA01.moveToNext()) {
                    return cursorA01.getString(0);
                }
            } finally {
                cursorA01.close();
            }
        }
        return cursorA01 != null ? null : null;
    }

    public void A02(C4JC c4jc) {
        this.A00.delete(this.A01, "key = ?", new String[]{c4jc.A01()});
    }

    public void A03(C4JC c4jc, String str) {
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.put("key", c4jc.A01());
        contentValuesA0A.put("value", str);
        this.A00.insert(this.A01, contentValuesA0A);
    }

    public boolean A04(C4JC c4jc, boolean z) {
        String strA01 = A01(c4jc);
        if (strA01 == null) {
            return z;
        }
        try {
            return Long.parseLong(strA01) != 0;
        } catch (NumberFormatException unused) {
            return z;
        }
    }
}
