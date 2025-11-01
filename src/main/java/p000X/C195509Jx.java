package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195509Jx extends C1H4 {
    public FbUserSession A00;
    public C1290065y A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0V(C0RG.A0Y, c2gd, 1), C0RG.A01, 1, 9221401712017801216L);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C6X7 c6x7 = (C6X7) C272118f.A01(65813);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, zA1b ? 1 : 0);
        AbstractC165627oS.A1B(new CGC(AbstractC480329m.A00(c2h4A0V), c6x7, this.A01.A02), c49312FhA05, c2gd);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        int[] iArr = {AbstractC480329m.A00(c2h4A0V).getColor(C01872._name_removed__res_0x7f1802e7), AbstractC480329m.A00(c2h4A0V).getColor(C01872._name_removed__res_0x7f1802e8)};
        C179548cE c179548cE = new C179548cE(c41681s62, new C179538cD());
        c179548cE.A2P(zA1b ? 1 : 0);
        Integer num = C0RG.A00;
        C1290065y c1290065y = this.A01;
        C24750yX.A0G(num, 1);
        C21060A0n c21060A0n = new C21060A0n();
        c21060A0n.A01 = num;
        c21060A0n.A02 = iArr;
        c21060A0n.A00 = c1290065y.A02 * 0.5f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c179548cE.A01.A04 = c21060A0n;
        c179548cE.A2Q(c1290065y);
        c179548cE.A25(c2gd);
        c179548cE.A0Q();
        return AbstractC165617oR.A0J(c179548cE.A2N(), c41681s6, c2h4A0V, c29xA00);
    }
}
