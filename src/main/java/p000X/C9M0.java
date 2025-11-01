package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9M0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9M0 extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public InterfaceC187048r6 A02;
    public C181488gO A03;
    public String A04;
    public List A05;
    public Function1 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C181488gO c181488gO = this.A03;
        Integer num = c181488gO.A0F;
        C24750yX.A0B(num);
        C178458aD c178458aD = new C178458aD(c181488gO.A03.A0V, num, 0, false, this.A03.A0a, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        MigColorScheme migColorSchemeA02 = ((C135306Wa) AbstractC272018e.A05(68314)).A02(this.A02);
        int iB2I = this.A02.B2I(this.A03.A0a ? C0RG.A00 : C0RG.A01);
        ThreadThemeInfo threadThemeInfoBIk = this.A02.BIk();
        AbstractC272018e.A05(67372);
        C169397vs c169397vsA02 = this.A03.A0a ? C84583wT.A02(threadThemeInfoBIk) : C84583wT.A01(threadThemeInfoBIk);
        C178478aF c178478aFA05 = C178468aE.A05(c479229a.A06);
        FbUserSession fbUserSession = this.A01;
        c178478aFA05.A2P(fbUserSession);
        String str = this.A04;
        int i = this.A00;
        List list = this.A05;
        C18O.A1O(fbUserSession, 1, list);
        C195999Lu c195999Lu = new C195999Lu();
        c195999Lu.A02 = fbUserSession;
        c195999Lu.A03 = migColorSchemeA02;
        c195999Lu.A04 = str;
        c195999Lu.A01 = iB2I;
        c195999Lu.A00 = i;
        c195999Lu.A05 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c178478aFA05.A2Q(c195999Lu);
        c178478aFA05.A2S(c178458aD);
        c178478aFA05.A2R(this.A02);
        c178478aFA05.A01.A06 = c169397vsA02;
        Function1 function1 = this.A06;
        if (function1 != null) {
            AbstractC165617oR.A1L(c178478aFA05, new ECa(function1, 36));
        }
        return c178478aFA05.A2N();
    }
}
