package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class MZR {
    public FbUserSession A00;
    public C273418w A01;
    public C2Vc A02;

    public void A00(boolean z) {
        C32391Zs c32391Zs = (C32391Zs) C273418w.A0D(this.A01);
        M1Y m1y = AbstractC47509MjV.A00;
        C24750yX.A0D(m1y);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        C06F c06fAQD = C32391Zs.A00(fbUserSession, c32391Zs, m1y.A00).AQD();
        c06fAQD.A0C("dcp_has_active_subscriptions", z);
        c06fAQD.A05();
    }

    public boolean A01() {
        C32391Zs c32391Zs = (C32391Zs) C273418w.A0D(this.A01);
        M1Y m1y = AbstractC47509MjV.A00;
        C24750yX.A0D(m1y);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        return C32391Zs.A00(fbUserSession, c32391Zs, m1y.A00).getBoolean("dcp_has_active_subscriptions", false);
    }

    public boolean A02() {
        Boolean bool = (Boolean) this.A02.A01(AbstractC93724aA.A00(1477)).orNull();
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
