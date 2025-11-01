package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R7G implements InterfaceC55936Rsn {
    public Context A00;
    public InterfaceC56142Rwh A01;
    public K4F A02;
    public C48168MvA A03;
    public AnonymousClass473 A04;

    @Override // p000X.InterfaceC55936Rsn
    public void Bdu(InterfaceC56103Rvt interfaceC56103Rvt, QND qnd) {
        C24750yX.A0I(interfaceC56103Rvt, qnd);
        qnd.A00(new C51769P2a(interfaceC56103Rvt));
        qnd.A00(new P2N(interfaceC56103Rvt));
        C51661OxE c51661OxE = new C51661OxE(interfaceC56103Rvt);
        this.A01 = c51661OxE;
        qnd.A00(c51661OxE);
        C51770P2b c51770P2b = new C51770P2b(interfaceC56103Rvt);
        c51770P2b.A00 = new C54463R6w(c51770P2b, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qnd.A00(c51770P2b);
        Context context = this.A00;
        C24750yX.A0G(context, 2);
        P2O p2o = new P2O(interfaceC56103Rvt);
        Integer num = C0RG.A0C;
        p2o.A00 = AnonymousClass016.A00(num, new C55321RfK(context, 15));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qnd.A00(p2o);
        AnonymousClass473 anonymousClass473 = this.A04;
        C24750yX.A0G(anonymousClass473, 0);
        K4F k4f = this.A02;
        C18O.A1N(anonymousClass473, 3, k4f);
        P2R p2r = new P2R(interfaceC56103Rvt);
        p2r.A01 = AnonymousClass016.A00(num, new HTR(8, context, anonymousClass473));
        p2r.A00 = AnonymousClass016.A00(num, new L9D(context, p2r, k4f, "", 0));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qnd.A00(p2r);
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdv(InterfaceC56103Rvt interfaceC56103Rvt, QNE qne) {
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdw(InterfaceC56103Rvt interfaceC56103Rvt, QNF qnf) {
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdx(InterfaceC56103Rvt interfaceC56103Rvt, QNG qng) {
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdy(InterfaceC56103Rvt interfaceC56103Rvt, C52870Puq c52870Puq) {
    }
}
