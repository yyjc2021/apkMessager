package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9NJ */
/* loaded from: classes5.dex */
public final class C9NJ extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("AvatarButton");
    public int A00;
    public FbUserSession A01;
    public C89744Gn A02;
    public MigColorScheme A03;
    public C200079dA A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C41681s6 c41681s6 = c479229a.A06;
        int iA00 = C0CS.A00(C41681s6.A00(c41681s6), 22.0f);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C29675DwU(this, 22));
        C53F c53f = (C53F) C2J4.A00(c479229a, C21726AYn.A00, new Object[0]);
        C2JI.A00(c479229a, new C22688Apo(46, c2jgA00, this), new Object[]{C0Es.A00});
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0B, 0, Double.doubleToRawLongBits(r5.getResources().getDimension(C01882._name_removed__res_0x7f190004)));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A1A(C01882._name_removed__res_0x7f19005b);
        c49312FhA05.A1K(C01882._name_removed__res_0x7f19005b);
        c49312FhA05.A0R();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        c49312FhA05.A1v(anonymousClass277, 0.0f);
        c49312FhA05.A12(0.0f);
        float f = iA00;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A03;
        c49312FhA05.A2S(AbstractC50172Iv.A03(f, i, migColorScheme.AbE()));
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A2S(C5LL.A02((String) c2jgA00.A00(), null));
        c53eA06.A1A(C01882._name_removed__res_0x7f190057);
        c53eA06.A0R();
        c53eA06.A23(anonymousClass277, C01882._name_removed__res_0x7f19005a);
        c53eA06.A12(0.0f);
        c53eA06.A0G();
        c53eA06.A2R(c53f);
        c53eA06.A2T(A05);
        c53eA06.A2E(true);
        c53eA06.A1a(this.A02);
        c53eA06.A17(2132017753);
        c53eA06.A0D();
        c2h4A0V.A00(c53eA06.A00);
        C49312Fh c49312FhA052 = C49302Fg.A05(c41681s62, 0);
        c49312FhA052.A1K(C01882._name_removed__res_0x7f19002c);
        c49312FhA052.A1A(C01882._name_removed__res_0x7f19002c);
        c49312FhA052.A0R();
        c49312FhA052.A1v(anonymousClass277, 0.0f);
        c49312FhA052.A12(0.0f);
        c49312FhA052.A2S(AbstractC50172Iv.A03(f, migColorScheme.BHB(), migColorScheme.BHB()));
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA052);
        C49312Fh c49312FhA053 = C49302Fg.A05(c41681s62, 0);
        c49312FhA053.A1K(C01882._name_removed__res_0x7f19002c);
        c49312FhA053.A1A(C01882._name_removed__res_0x7f19002c);
        c49312FhA053.A0R();
        c49312FhA053.A1v(anonymousClass277, 0.0f);
        c49312FhA053.A12(0.0f);
        c49312FhA053.A2S(c45761zkA0O.A0A(EnumC34131dQ.A5n, i));
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA053);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
