package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IKZ extends C1H4 {
    public FbUserSession A00;
    public Function0 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        J74 j74 = (J74) AbstractC29061Hl.A06(fbUserSession, 115067);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context contextA00 = C41681s6.A00(c41681s62);
        ContextThemeWrapper contextThemeWrapperA01 = ((C33151bO) AbstractC29061Hl.A04(contextA00, fbUserSession, 68393)).A00() ? AbstractC41929Jru.A01(contextA00) : AbstractC41929Jru.A02(contextA00);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A0M();
        c49312FhA05.A0q(60.0f);
        c49312FhA05.A2R(j74.A00());
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        I14 i14 = new I14(c41681s62);
        i14.A06 = AbstractC480029j.A08(c2h4A0V, 2132018983);
        i14.A04 = EnumC40022Iym.A0G;
        i14.A0o(true);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        i14.A0s(anonymousClass277, 8.0f);
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        C41611rx c41611rx = C41601rw.A02;
        c41921JrmA00.A04(c41611rx.A02(contextThemeWrapperA01));
        AbstractC42040JuP.A0N(i14, c41921JrmA00);
        CallerContext callerContext = AbstractC40545JIm.A00;
        AbstractC42040JuP.A0C(callerContext, i14, c2h4A0V);
        I14 i14A08 = AbstractC42040JuP.A08(c41681s62, 0);
        i14A08.A06 = AbstractC480029j.A08(c2h4A0V, 2132018982);
        i14A08.A04 = EnumC40022Iym.A08;
        AbstractC37931I1b.A02(i14A08).A0q(70.0f);
        i14A08.A0s(anonymousClass277, 6.0f);
        C41921Jrm c41921JrmA002 = C41921Jrm.A00();
        c41921JrmA002.A04(c41611rx.A03(contextThemeWrapperA01, EnumC41571rt.A20));
        AbstractC42040JuP.A0N(i14A08, c41921JrmA002);
        AbstractC42040JuP.A0C(callerContext, i14A08, c2h4A0V);
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s62);
        i0oA04.A0t(AbstractC480029j.A08(c2h4A0V, 2132018984));
        ((I1C) i0oA04).A04 = EnumC39912Iwv.A02;
        i0oA04.A0e(anonymousClass277, 8.0f);
        i0oA04.A0Y(120.0f);
        AbstractC42040JuP.A0H(i0oA04, new C22557Anc(this, 14));
        AbstractC42040JuP.A0C(callerContext, i0oA04, c2h4A0V);
        return C2H5.A0K(c41681s6, c2h4A0V, null, c28u, c28u, enumC49622Gn);
    }
}
