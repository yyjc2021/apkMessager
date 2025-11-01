package p000X;

import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;

/* renamed from: X.LNm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45069LNm extends C44U {
    public static volatile C45069LNm A00;

    public static C45069LNm A00(PaymentsPreferenceActivity paymentsPreferenceActivity) {
        C35291fi c35291fi = (C35291fi) paymentsPreferenceActivity.A0A.get();
        if (A00 == null) {
            synchronized (C45069LNm.class) {
                if (A00 == null) {
                    A00 = new C45069LNm(c35291fi);
                }
            }
        }
        return A00;
    }
}
