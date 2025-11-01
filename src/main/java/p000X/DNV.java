package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DNV implements E9V {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ AnonymousClass655 A01;
    public final /* synthetic */ C22833AsR A02;
    public final /* synthetic */ C24730BkV A03;

    public DNV(FbUserSession fbUserSession, AnonymousClass655 anonymousClass655, C22833AsR c22833AsR, C24730BkV c24730BkV) {
        this.A03 = c24730BkV;
        this.A02 = c22833AsR;
        this.A00 = fbUserSession;
        this.A01 = anonymousClass655;
    }

    @Override // p000X.E9V
    public void CA3() {
    }

    @Override // p000X.E9V
    public void CeR(C22614AoY c22614AoY) {
        C24750yX.A0G(c22614AoY, 0);
        C24730BkV c24730BkV = this.A03;
        this.A02.A03(Long.parseLong(c22614AoY.A06), "pymk_messenger", c24730BkV.A04.indexOf(c22614AoY), AbstractC22355AkG.A0s(c24730BkV.A02));
        if (c24730BkV.A06) {
            C22710AqA c22710AqAA00 = ((C22711AqC) C272118f.A01(83094)).A00(this.A01.A00.A0C);
            CO2 co2 = CO2.A0J;
            synchronized (c22710AqAA00) {
                C22710AqA.A08(c22710AqAA00, C22383Akj.A0B(co2, c22710AqAA00, 25), 0, 22, C22710AqA.A00(c22710AqAA00));
            }
        }
    }
}
