package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class K9S implements L0J {
    public static final String __redex_internal_original_name = "DialtoneFUPController$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JXH A01;

    public K9S(FbUserSession fbUserSession, JXH jxh) {
        this.A01 = jxh;
        this.A00 = fbUserSession;
    }

    @Override // p000X.L0J
    public void Bt5() {
        JXH jxh = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (!C18N.A1X(C1CO.A03(), 72342659607438332L)) {
            ((C41771sF) jxh.A03.get()).A0K(fbUserSession, "zero_fup_interstitial_ack_action");
        }
        C40745JQo c40745JQo = (C40745JQo) jxh.A01.get();
        if (c40745JQo.A00 != 0) {
            AbstractC93744aC.A0O(c40745JQo.A01).flowEndSuccess(c40745JQo.A00);
        }
        c40745JQo.A00 = 0L;
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        JXH jxh = this.A01;
        ((C41771sF) jxh.A03.get()).A0K(this.A00, "zero_fup_interstitial_ack_action");
        C40745JQo c40745JQo = (C40745JQo) jxh.A01.get();
        if (c40745JQo.A00 != 0) {
            AbstractC93744aC.A0O(c40745JQo.A01).flowEndSuccess(c40745JQo.A00);
        }
        c40745JQo.A00 = 0L;
    }
}
