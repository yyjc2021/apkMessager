package p000X;

import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* renamed from: X.Myp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48297Myp {
    public final String A00;

    public C48297Myp(String str) {
        this.A00 = AbstractC44813L6s.A0f(str);
    }

    public final void A00(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            String str2 = this.A00;
            if (objArr.length > 0) {
                try {
                    str = String.format(Locale.US, str, objArr);
                } catch (IllegalFormatException e) {
                    str = AbstractC44813L6s.A0h(str, e, objArr);
                }
            }
            AbstractC10760Rg.A0k(str2, " : ", str);
        }
    }
}
