package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DNU implements E9V {

    /* renamed from: $t */
    public final int f1256$t;
    public final Object A00;
    public final Object A01;

    public DNU(FbUserSession fbUserSession, C24813Blq c24813Blq, int i) {
        this.f1256$t = i;
        this.A01 = c24813Blq;
        this.A00 = fbUserSession;
    }

    @Override // p000X.E9V
    public void CA3() {
    }

    @Override // p000X.E9V
    public void CeR(C22614AoY c22614AoY) throws NumberFormatException {
        C24750yX.A0G(c22614AoY, 0);
        C24813Blq c24813Blq = (C24813Blq) this.A01;
        c24813Blq.A02.A03(Long.parseLong(c22614AoY.A06), "pymk_messenger_onboarding_app_launch", c24813Blq.A07.indexOf(c22614AoY), AbstractC22355AkG.A0s(c24813Blq.A05));
    }
}
