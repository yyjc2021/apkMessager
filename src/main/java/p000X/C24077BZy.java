package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BZy */
/* loaded from: classes6.dex */
public final class C24077BZy extends C1H4 {
    public MigColorScheme A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA01 = AbstractC480029j.A01(c479229a);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0N = AbstractC22361AkM.A0N(AbstractC22363AkO.A0K(null, EnumC45451zD.A04, zA1b ? 1 : 0), c2h4A0V, num, C01882._name_removed__res_0x7f19001f, zA1b ? 1 : 0);
        long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190015);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA0N, num2, zA1b ? 1 : 0, jA05);
        int iAbF = this.A00.AbF();
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC22362AkN.A1O(c41681s62, c2h4A0V, C61692qy.A01(c29xA002, num2, AbstractC50172Iv.A05(AbstractC165607oQ.A09(c41681s62).getDimension(C01882._name_removed__res_0x7f190008), iAbF), 2));
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA00);
    }
}
