package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class ED0 extends AbstractC30205ECy {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public ED0(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = C273318u.A00(67718);
        this.A03 = C273318u.A00(164055);
        this.A05 = C273318u.A00(99085);
        this.A01 = AbstractC93734aB.A0d();
        C273418w c273418wA0a = ECF.A0a();
        this.A02 = c273418wA0a;
        ECH.A18(c273418wA0a).submit(new RunnableC30206ECz(this));
        A00();
    }

    public void A01() {
        ED4.A00(this.A00, new ED5(this, 0));
    }
}
