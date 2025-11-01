package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ILZ extends C1H4 {
    public FbUserSession A00;
    public FKX A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 100.0f, zA1b ? 1 : 0);
        Integer num = C0RG.A00;
        C29X c29xA0f = AbstractC22362AkN.A0f(C61672qw.A00(c29xA0S, num, 100.0f, zA1b ? 1 : 0), num, AbstractC36435HSq.A0H(AbstractC480329m.A00(c479229a)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Function1 function1 = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021762);
        C24750yX.A0G(function1, 1);
        J30 j30 = new J30();
        j30.A01 = function1;
        j30.A00 = strA08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA082 = AbstractC480029j.A08(c2h4A0V, this.A01.ordinal() == zA1b ? 2132024924 : 2132021514);
        String strA083 = AbstractC480029j.A08(c2h4A0V, this.A01.ordinal() == zA1b ? 2132024923 : 2132021513);
        C24750yX.A0G(num, 1);
        C38462IMh c38462IMh = new C38462IMh();
        c38462IMh.A02 = num;
        c38462IMh.A00 = j30;
        c38462IMh.A01 = num;
        c38462IMh.A04 = strA082;
        c38462IMh.A03 = strA083;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC36439HSu.A0R(c38462IMh, c41681s6, c2h4A0V, c29xA0f);
    }
}
