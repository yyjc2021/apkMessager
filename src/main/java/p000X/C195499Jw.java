package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.9Jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195499Jw extends C1H4 {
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
        int[] iArr = {AbstractC480329m.A00(c2h4A0V).getColor(C01872._name_removed__res_0x7f1802e3), AbstractC480329m.A00(c2h4A0V).getColor(C01872._name_removed__res_0x7f1802e4)};
        C41681s6 c41681s62 = c2h4A0V.A00;
        C179548cE c179548cEA07 = C179548cE.A07(c41681s62, iArr, zA1b ? 1 : 0);
        c179548cEA07.A2Q(this.A01);
        c179548cEA07.A25(c2gd);
        c179548cEA07.A0Q();
        c2h4A0V.A00(c179548cEA07.A2N());
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, zA1b ? 1 : 0);
        AbstractC165627oS.A1B(new CG9(c6x7, this.A01.A02), c49312FhA05, c2gd);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
