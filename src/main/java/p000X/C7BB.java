package p000X;

import android.content.Context;
import android.telephony.TelephonyManager;

/* renamed from: X.7BB */
/* loaded from: classes4.dex */
public abstract class C7BB {
    public static void A00(Context context, C6NO c6no) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                AbstractC116205dI.A01(telephonyManager);
                throw C0RU.createAndThrow();
            }
            C64922wp c64922wp = new C64922wp(c6no);
            telephonyManager.registerTelephonyCallback(c6no.A04, c64922wp);
            telephonyManager.unregisterTelephonyCallback(c64922wp);
        } catch (RuntimeException unused) {
            C6NO.A03(c6no, 5);
        }
    }
}
