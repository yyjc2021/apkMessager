package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.9MO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MO extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C1GB A03;
    public MigColorScheme A04;
    public InterfaceC21908AcS A05;
    public InterfaceC22072Af8 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0q;
        C24750yX.A0G(c479229a, 0);
        InterfaceC21908AcS interfaceC21908AcS = this.A05;
        EnumC49622Gn enumC49622Gn = AbstractC165607oQ.A0w(interfaceC21908AcS).A0F ? EnumC49622Gn.SPACE_BETWEEN : EnumC49622Gn.FLEX_START;
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.STRETCH;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(AbstractC165637oT.A0P(C61672qw.A00(C61682qx.A00(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1)), C0RG.A0C, false, 2), C0RG.A09, 0, AbstractC480029j.A04(c479229a)), C0RG.A01, 1.0f, 1), num, 0), C0RG.A1G, C187118rD.A00(this, 21), 2), C0RG.A02, C21834Ab9.A00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A08) {
            c1gbA0q = C2H5.A0q(c2h4A0V.A00, C61682qx.A00(null, num, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19000b)));
        } else {
            FbUserSession fbUserSession = this.A02;
            boolean z = this.A07;
            MigColorScheme migColorScheme = this.A04;
            int i = this.A01;
            int i2 = this.A00;
            boolean z2 = this.A09;
            C24750yX.A0G(fbUserSession, 1);
            C18O.A1M(interfaceC21908AcS, 2, migColorScheme);
            C9MK c9mk = new C9MK();
            c9mk.A02 = fbUserSession;
            c9mk.A05 = interfaceC21908AcS;
            c9mk.A07 = z;
            c9mk.A03 = migColorScheme;
            c9mk.A06 = null;
            c9mk.A04 = null;
            c9mk.A01 = i;
            c9mk.A00 = i2;
            c9mk.A08 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0q = c9mk;
        }
        c2h4A0V.A00(c1gbA0q);
        c2h4A0V.A00(this.A03);
        return C2H5.A0n(c41681s6, c2h4A0V, c29xA01, enumC49622Gn);
    }
}
