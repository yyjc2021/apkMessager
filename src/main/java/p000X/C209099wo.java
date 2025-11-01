package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9wo */
/* loaded from: classes5.dex */
public final class C209099wo {
    public int A00;
    public int A01;
    public EnumC131616Hn A02;
    public final C273418w A04 = C273318u.A00(65552);
    public final C273418w A03 = C273318u.A00(148128);

    public final void A00(Integer num) {
        C24750yX.A0G(num, 0);
        if (this.A02 != null) {
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(this.A04);
            C273418w.A0G(this.A03);
            EnumC131616Hn enumC131616Hn = this.A02;
            C24750yX.A0G(fbUserSessionA04, 0);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "pmv_interruptions_events");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("event", "counter_reset");
                c62112rgA0A.A5q(C9ZF.valueOf("SURFACE_CHANGE"), "reset_reason");
                c62112rgA0A.A7f("player_origin", C7VC.A00(enumC131616Hn));
                c62112rgA0A.Beo();
            }
        }
        this.A02 = null;
        this.A01 = 0;
        this.A00 = 0;
    }
}
