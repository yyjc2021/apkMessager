package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IPh */
/* loaded from: classes8.dex */
public final class C38540IPh extends C1H4 {
    public final int A00;
    public final int A01;
    public final C1GB A02;
    public final C29X A03;
    public final InterfaceC44472KxE A04;
    public final String A05;

    public C38540IPh(C1GB c1gb, C29X c29x, InterfaceC44472KxE interfaceC44472KxE, String str, int i, int i2) {
        C24750yX.A0J(str, interfaceC44472KxE);
        this.A02 = c1gb;
        this.A05 = str;
        this.A04 = interfaceC44472KxE;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A03;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C38615ISh c38615ISh = new C38615ISh();
        IJC ijc = new IJC(c38615ISh, c41681s62, 0, 0);
        ijc.A03 = new String[]{"cornerRadius"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        ijc.A02 = bitSetA1D;
        ijc.A01 = c38615ISh;
        ijc.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i = this.A00;
        c38615ISh.A00 = i;
        bitSetA1D.set(0);
        ijc.A0R();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        ijc.A22(anonymousClass277, 0);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        ijc.A22(anonymousClass2772, 0);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.BOTTOM;
        int i2 = this.A01;
        ijc.A22(anonymousClass2773, i2);
        AbstractC88894Cm.A05(ijc.A02, ijc.A03, 1);
        ijc.A0D();
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(ijc.A01, c41681s62, c2h4A0V);
        C41681s6 c41681s63 = c2h4A0P.A00;
        ITI iti = new ITI();
        IJA ija = new IJA(iti, c41681s63, 0, 0);
        ija.A03 = new String[]{"cornerRadius", "fireEffectsCoordinator", "instanceId"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
        ija.A02 = bitSetA1D2;
        ija.A01 = iti;
        ija.A00 = c41681s63;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iti.A00 = i;
        bitSetA1D2.set(0);
        iti.A02 = this.A05;
        bitSetA1D2.set(2);
        iti.A01 = this.A04;
        bitSetA1D2.set(1);
        ija.A0R();
        ija.A0Q();
        AbstractC88894Cm.A05(ija.A02, ija.A03, 3);
        ija.A0D();
        c2h4A0P.A00(ija.A01);
        AbstractC165627oS.A1G(this.A02, c41681s62, c2h4A0P, c2h4A0V);
        C38614ISg c38614ISg = new C38614ISg();
        IJB ijb = new IJB(c38614ISg, c41681s62, 0, 0);
        ijb.A03 = new String[]{"cornerRadius"};
        BitSet bitSetA1D3 = AbstractC93734aB.A1D(1);
        ijb.A02 = bitSetA1D3;
        ijb.A01 = c38614ISg;
        ijb.A00 = c41681s62;
        bitSetA1D3.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38614ISg.A00 = i;
        bitSetA1D3.set(0);
        ijb.A0R();
        ijb.A22(anonymousClass277, 0);
        ijb.A22(anonymousClass2772, 0);
        ijb.A22(anonymousClass2773, i2);
        AbstractC88894Cm.A05(ijb.A02, ijb.A03, 1);
        ijb.A0D();
        c2h4A0V.A00(ijb.A01);
        return C2H5.A05(c41681s6, c2h4A0V, c29x);
    }
}
