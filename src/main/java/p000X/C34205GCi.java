package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.GCi */
/* loaded from: classes7.dex */
public final class C34205GCi {
    public final C273418w A02 = C273518x.A00(81927);
    public final C82823sl A03 = (C82823sl) C272118f.A01(82986);
    public final C273418w A00 = C273518x.A00(49272);
    public final C273418w A01 = C273518x.A00(67118);

    public final void A00(FbUserSession fbUserSession, C126345wz c126345wz, PushProperty pushProperty, String str) {
        this.A03.A0O(pushProperty, "d1_invalid_playload", str);
        ((C5JV) C273418w.A0D(this.A00)).A07(fbUserSession, pushProperty, "NotificationPushDataLoggingUtil", "d1_invalid_playload");
        c126345wz.A02("d1_invalid_playload", str);
    }

    public final void A01(PushProperty pushProperty, String str) {
        ((C110905Ic) C273418w.A0D(this.A02)).A09(pushProperty, str);
    }
}
