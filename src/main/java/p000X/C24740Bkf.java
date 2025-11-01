package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bkf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24740Bkf extends C1H4 {
    public FbUserSession A00;
    public BQJ A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC22362AkN.A0P(AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0), AbstractC22353AkE.A02(), zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        c2h4A0V2.A00(new C79043ls(EnumC34141dR.A16, C2JK.SIZE_36, AbstractC165607oQ.A0b(new C190528y9(this, 1)), null, null, C29V.A09, null, EnumC45781zm.A0J, EnumC79033lr.A04, null, this.A02, "", true));
        c2h4A0V.A00(C2H5.A0n(c41681s62, c2h4A0V2, c29xA00, enumC49622Gn));
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        BQJ bqj = this.A01;
        boolean z = bqj.A03;
        MigColorScheme migColorScheme = this.A02;
        if (z) {
            C24750yX.A0H(fbUserSession, 1, migColorScheme);
            C24132Bar c24132Bar = new C24132Bar();
            c24132Bar.A00 = fbUserSession;
            c24132Bar.A01 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V3.A00(c24132Bar);
        } else {
            Function1 function1 = this.A07;
            AbstractC165637oT.A11(1, fbUserSession, migColorScheme, function1);
            C24418BfT c24418BfT = new C24418BfT();
            c24418BfT.A00 = fbUserSession;
            c24418BfT.A02 = migColorScheme;
            c24418BfT.A01 = bqj;
            c24418BfT.A03 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V3.A00(c24418BfT);
        }
        AbstractC22353AkE.A1J(c41681s62, c2h4A0V3, c2h4A0V, c29xA002);
        C29X c29xA003 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        if (!z) {
            Function0 function0 = this.A05;
            Function0 function02 = this.A03;
            Function0 function03 = this.A06;
            C24750yX.A0G(function0, 4);
            AbstractC93754aD.A1M(function02, function03);
            C24637Bj0 c24637Bj0 = new C24637Bj0();
            c24637Bj0.A00 = fbUserSession;
            c24637Bj0.A02 = migColorScheme;
            c24637Bj0.A01 = bqj;
            c24637Bj0.A04 = function0;
            c24637Bj0.A03 = function02;
            c24637Bj0.A05 = function03;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V4.A00(c24637Bj0);
        }
        AbstractC22353AkE.A1J(c41681s62, c2h4A0V4, c2h4A0V, c29xA003);
        return C2H5.A0A(c41681s6, c2h4A0V, c29xA0P);
    }
}
