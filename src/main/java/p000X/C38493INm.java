package p000X;

import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.INm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38493INm extends C1H4 {
    public C29X A00;
    public AbstractC36490HVj A01;
    public C120905mt A02;
    public C27096Con A03;
    public ENZ A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new HTR(44, c479229a, this));
        C2JG c2jgA002 = C2JB.A00(c479229a, new HTR(43, C2JB.A00(c479229a, new HTR(42, c479229a, this)), c479229a));
        C2JG c2jgA003 = C2JB.A00(c479229a, new C36442HSy(c2jgA002, 15));
        C36943Hft c36943Hft = (C36943Hft) c2jgA00.A00();
        ENZ enz = this.A04;
        c36943Hft.A03((InterfaceC140006gt) c2jgA002.A00(), enz);
        EnumC36982HgW enumC36982HgWA00 = AbstractC41114JcN.A00(enz);
        C24750yX.A0C(enumC36982HgWA00);
        AbstractC52182Sx abstractC52182Sx = (AbstractC52182Sx) c2jgA003.A00();
        if (abstractC52182Sx != null && AbstractC45221yi.A00(abstractC52182Sx) && enumC36982HgWA00 != EnumC36982HgW.UNSET) {
            J36 j36A00 = C36943Hft.A00(enz.A03);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (j36A00 != null) {
                sbA0k.append(AbstractC10760Rg.A0M(j36A00.A00, '_'));
            }
            String strA0e = AnonymousClass001.A0e(enumC36982HgWA00 == EnumC36982HgW.FROM_NETWORK ? "nc" : "cc", sbA0k);
            C24750yX.A0G(strA0e, 0);
            abstractC52182Sx.A00 = strA0e;
            abstractC52182Sx.A01("_changeset", "_start", strA0e);
        }
        C44055Kps c44055Kps = new C44055Kps(c2jgA00, c2jgA002, this);
        return AbstractC22352AkD.A0V(new C120995n2(null, null, null, null, (AbstractC52182Sx) c2jgA003.A00(), this.A00, null, this.A01, this.A02, null, this.A03, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c44055Kps, this.A05, this.A07, this.A08, this.A09, this.A06, false, false), new C03R[]{C18N.A17(C36791HdL.class, enz.A03), C18N.A17(ViewerContext.class, enz.A00), C18N.A17(InterfaceC140006gt.class, c2jgA002.A00())}, null);
    }
}
