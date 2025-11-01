package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196019Lw extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public MigColorScheme A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0);
        long jA0G = AbstractC165627oS.A0G();
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A06, zA1b ? 1 : 0, jA0G), C0RG.A1O, zA1b ? 1 : 0, jA0G);
        Integer num3 = C0RG.A03;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(c29xA002, num3, zA1b ? 1 : 0, jA0B), num2, AbstractC165607oQ.A0f(this.A02.BHB()), 2);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA003 = C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0);
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA004 = C61682qx.A00(c29xA003, num3, zA1b ? 1 : 0, jA0F);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        C29X c29xA005 = C61672qw.A00(C61672qw.A00(C61682qx.A00(null, num3, zA1b ? 1 : 0, jA0F), num2, 100.0f, zA1b ? 1 : 0), num, 0.0f, 1);
        Integer num4 = C0RG.A0C;
        C29X c29xA006 = C61672qw.A00(c29xA005, num4, 0.0f, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        MigColorScheme migColorScheme = this.A02;
        String str = this.A06;
        String str2 = this.A05;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C9LF c9lf = new C9LF();
        c9lf.A00 = fbUserSession;
        c9lf.A01 = migColorScheme;
        c9lf.A03 = str;
        c9lf.A02 = str2;
        c9lf.A04 = zA1b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c9lf, c41681s63, c2h4A0V3, c2h4A0V2, c29xA006);
        AbstractC165627oS.A1I(this.A01, c41681s62, c2h4A0V2, c2h4A0V, c29xA004);
        C29X c29xA0Q = AbstractC165647oU.A0Q(C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0), num, num4, 0.0f, 1);
        AbstractC165627oS.A1H(new C24990Boh(fbUserSession, this.A02, this.A03, this.A04, zA1b), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA0Q);
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA01, enumC49622Gn);
    }
}
