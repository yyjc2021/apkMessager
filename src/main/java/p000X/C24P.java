package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.24P */
/* loaded from: classes2.dex */
public final class C24P {
    public final C0M4 A00 = new C271818c(16618);
    public final C0M4 A01 = new C271918d(16425);

    public static void A00(Activity activity, C24P c24p, FbUserSession fbUserSession) {
        C02M.A05("AnalyticsActivityListener#onResume", -358694584);
        try {
            C0M4 c0m4 = c24p.A00;
            ((C1SJ) c0m4.get()).A07(activity, fbUserSession);
            if (!(activity instanceof InterfaceC55632eC)) {
                ((C1SJ) c0m4.get()).A0C(fbUserSession, null);
            }
            C02M.A00(1646146244);
        } catch (Throwable th) {
            C02M.A00(1106794545);
            throw th;
        }
    }

    public static void A01(C24P c24p, FbUserSession fbUserSession) {
        C0M4 c0m4 = c24p.A00;
        if (((C1SJ) c0m4.get()).A05() == null) {
            ((C1SJ) c0m4.get()).A0C(fbUserSession, "tap_back_button");
        }
    }
}
