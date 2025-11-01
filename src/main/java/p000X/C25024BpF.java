package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BpF */
/* loaded from: classes6.dex */
public final class C25024BpF extends C1H4 {
    public final MigColorScheme A00;
    public final String A01;
    public final Function0 A02;
    public final Function0 A03;
    public final FbUserSession A04;
    public final String A05;

    public C25024BpF(FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, String str2, Function0 function0, Function0 function02) {
        AbstractC165637oT.A1P(fbUserSession, migColorScheme, function0);
        this.A04 = fbUserSession;
        this.A00 = migColorScheme;
        this.A05 = str;
        this.A02 = function0;
        this.A01 = str2;
        this.A03 = function02;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Function0 function0;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        AnonymousClass271 anonymousClass271A0J = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A00;
        c2h4A0V.A00(new C25080Bq9(AbstractC165607oQ.A0b(C22690Apq.A01(this, 3)), C61672qw.A00(C61672qw.A00(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), C0RG.A01, 1.0f, 1), C0RG.A0C, 0.0f, 1), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, this.A05, null, true));
        FbUserSession fbUserSession = this.A04;
        String str = this.A01;
        if (str != null && (function0 = this.A03) != null) {
            C29X c29xA00 = C61672qw.A00(AbstractC22363AkO.A0K(null, EnumC45451zD.A05, zA1b ? 1 : 0), num, 100.0f, zA1b ? 1 : 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c2h4A0V2.A00);
            c24068BZpA06.A2T(str);
            c24068BZpA06.A2R(migColorScheme);
            c24068BZpA06.A0K();
            c24068BZpA06.A0Z(0.0f);
            c24068BZpA06.A0q(100.0f);
            c24068BZpA06.A01.A03 = DFH.A01(function0, 99);
            C25458Bww c25458BwwA2N = c24068BZpA06.A2N();
            C24750yX.A0C(c25458BwwA2N);
            anonymousClass271A0J = AbstractC165617oR.A0J(c25458BwwA2N, c41681s62, c2h4A0V2, c29xA00);
        }
        return AbstractC165607oQ.A0Z(anonymousClass271A0J, c41681s6, c2h4A0V, c29xA0d);
    }
}
