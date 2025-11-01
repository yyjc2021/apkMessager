package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;

/* renamed from: X.41J */
/* loaded from: classes3.dex */
public abstract class C41J {
    public static final C275219w A02 = new C275219w("key", "TEXT PRIMARY KEY");
    public static final C275219w A03 = new C275219w("value", "TEXT");
    public static final String[] A04 = {"value"};
    public final Supplier A00;
    public final String A01;

    public C41J(Supplier supplier, String str) {
        this.A00 = supplier;
        this.A01 = str;
    }

    public long A00(C4JC c4jc, long j) throws NumberFormatException {
        String strA01 = A01(c4jc);
        if (strA01 == null) {
            return j;
        }
        try {
            j = Long.parseLong(strA01);
            return j;
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    public String A01(C4JC c4jc) {
        Object obj = this.A00.get();
        if (obj == null) {
            Preconditions.checkNotNull(obj);
            throw C0RU.createAndThrow();
        }
        Cursor cursorQuery = ((SQLiteDatabase) obj).query(this.A01, A04, "key = ?", new String[]{c4jc.A01()}, null, null, null);
        try {
            if (cursorQuery.moveToNext()) {
                return cursorQuery.getString(0);
            }
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    public void A02(C4JC c4jc) {
        Object obj = this.A00.get();
        if (obj != null) {
            ((SQLiteDatabase) obj).delete(this.A01, "key = ?", new String[]{c4jc.A01()});
        } else {
            Preconditions.checkNotNull(obj);
            throw C0RU.createAndThrow();
        }
    }

    public void A03(C4JC c4jc, long j) throws SQLException {
        A04(c4jc, Long.toString(j));
    }

    public void A04(C4JC c4jc, String str) throws SQLException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("key", c4jc.A01());
        contentValues.put("value", str);
        Object obj = this.A00.get();
        if (obj == null) {
            Preconditions.checkNotNull(obj);
            throw C0RU.createAndThrow();
        }
        String str2 = this.A01;
        AbstractC058503g.A00(354932196);
        ((SQLiteDatabase) obj).replaceOrThrow(str2, null, contentValues);
        AbstractC058503g.A00(-1318522462);
    }

    public boolean A05(C4JC c4jc) {
        String strA01 = A01(c4jc);
        if (strA01 != null) {
            try {
                if (Long.parseLong(strA01) != 0) {
                    return true;
                }
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }
}
