package p000X;

import android.util.Log;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Locale;

/* renamed from: X.Mzw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48358Mzw {
    public final String A00;
    public final String A01;
    public final C47865Mpa A02;

    public C48358Mzw(String str, String... strArr) {
        String strA0e;
        if (strArr.length == 0) {
            strA0e = "";
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('[');
            String str2 = strArr[0];
            if (sbA0k.length() > 1) {
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append(str2);
            strA0e = AnonymousClass001.A0e("] ", sbA0k);
        }
        this.A01 = strA0e;
        this.A00 = str;
        this.A02 = new C47865Mpa(str, null);
        int i = 2;
        while (!Log.isLoggable(str, i) && (i = i + 1) <= 7) {
        }
    }

    public void A00(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        Log.w("Auth", this.A01.concat(str));
    }
}
