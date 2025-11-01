package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.8BH, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8BH {
    public static final String A00(int i) {
        return i != 1 ? i != 2 ? i != 3 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "DISCONNECTED" : "CONNECTED" : "CONNECTING";
    }

    public static final String A01(long j) {
        if (j == 0) {
            return "NA";
        }
        String str = new SimpleDateFormat("[MM-dd-yyyy HH:mm:ss]", Locale.US).format(Long.valueOf(j));
        C24750yX.A0C(str);
        return str;
    }
}
