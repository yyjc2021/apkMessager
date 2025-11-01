package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1z4 */
/* loaded from: classes2.dex */
public final class C45361z4 extends C4C0 {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;
    public final InterfaceC163637km A03;

    public C45361z4(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A03 = new InterfaceC163637km() { // from class: X.1z5
            public C45371z5() {
            }

            @Override // p000X.InterfaceC163637km
            public void BuS() {
                this.A00.A05(C42271tO.A02);
            }

            @Override // p000X.InterfaceC163637km
            public void CUM(int i) {
                C45361z4 c45361z4 = this.A00;
                c45361z4.A00.A00.get();
                c45361z4.A05(new C42271tO(i, "RED_DOT"));
            }
        };
        this.A00 = C273518x.A00(100111);
        this.A01 = C273518x.A00(67043);
    }

    @Override // p000X.C4C0
    public void A02() {
        C124005sf.A05(this.A02, (C124005sf) this.A01.A00.get(), "entered_tab");
    }

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        ((C124005sf) C273418w.A0D(this.A01)).A08(fbUserSession, this.A03);
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        ((C124005sf) C273418w.A0D(this.A01)).A07();
    }
}
