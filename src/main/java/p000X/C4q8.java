package p000X;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

/* renamed from: X.4q8 */
/* loaded from: classes4.dex */
public final class C4q8 {
    public final int A00;
    public final /* synthetic */ C4q7 A01;

    public C4q8(C4q7 c4q7, int i) {
        this.A01 = c4q7;
        this.A00 = i;
    }

    public static final void A00(String str) {
        if (str == null || !str.equalsIgnoreCase(":memory:")) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean zA1K = AbstractC93764aE.A1K(str, i2);
                if (z) {
                    if (!zA1K) {
                        break;
                    } else {
                        length--;
                    }
                } else if (zA1K) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (AbstractC93754aD.A0o(length, i, str).length() != 0) {
                Log.w("SupportSQLite", AbstractC10760Rg.A0Z("deleting the database file: ", str));
                try {
                    SQLiteDatabase.deleteDatabase(AnonymousClass001.A0G(str));
                } catch (Exception e) {
                    Log.w("SupportSQLite", "delete failed: ", e);
                }
            }
        }
    }
}
