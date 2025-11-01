package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Nyh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49778Nyh implements InterfaceC44459Kx1 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NFN A01;
    public final /* synthetic */ C46935MWz A02;
    public final /* synthetic */ InterfaceC50565OYz A03;
    public final /* synthetic */ String A04;

    public C49778Nyh(FbUserSession fbUserSession, NFN nfn, C46935MWz c46935MWz, InterfaceC50565OYz interfaceC50565OYz, String str) {
        this.A01 = nfn;
        this.A00 = fbUserSession;
        this.A02 = c46935MWz;
        this.A03 = interfaceC50565OYz;
        this.A04 = str;
    }

    @Override // p000X.InterfaceC44459Kx1
    public void CGx() {
        NFN nfn = this.A01;
        AbstractC44810L6p.A0Q(nfn.A02).A0A(EnumC46668MKu.A02);
        C48215Mw4 c48215Mw4 = nfn.A04.A09;
        if (c48215Mw4 != null) {
            this.A02.A00(this.A00, new C49796Nyz(this), c48215Mw4.A0f, "IN_GAME_POPUP_UP", false);
        }
        NFN.A00(nfn);
    }

    @Override // p000X.InterfaceC44459Kx1
    public void CLL() {
        NFN nfn = this.A01;
        C48215Mw4 c48215Mw4 = nfn.A04.A09;
        AbstractC44810L6p.A0Q(nfn.A02).A0A(EnumC46668MKu.A01);
        if (c48215Mw4 != null) {
            this.A02.A00(this.A00, new C49795Nyy(this), c48215Mw4.A0f, "IN_GAME_POPUP_UP", true);
        }
        NFN.A00(nfn);
    }
}
