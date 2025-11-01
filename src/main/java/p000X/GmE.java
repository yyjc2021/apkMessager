package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GmE implements HPA {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34820Gfu A01;
    public final /* synthetic */ HN3 A02;
    public final /* synthetic */ C32996Fgv A03;

    public GmE(FbUserSession fbUserSession, C34820Gfu c34820Gfu, HN3 hn3, C32996Fgv c32996Fgv) {
        this.A01 = c34820Gfu;
        this.A02 = hn3;
        this.A03 = c32996Fgv;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HPA
    public void C4O(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A01.DDQ();
        ECH.A1T(ECH.A0e(this.A03.A09), 2132027121);
    }

    @Override // p000X.HPA
    public void CYS(Integer num) {
        this.A01.DDQ();
        this.A02.Bpx(num);
    }
}
