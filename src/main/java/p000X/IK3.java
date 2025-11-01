package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01914;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IK3 extends C1H4 {
    public Function0 A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Configuration configuration;
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA00 = C271918d.A00(68513);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        c271918dA00.get();
        boolean zA00 = C157607aJ.A00(fbUserSessionA0G);
        int i = C01914.avatar_sticker_upsell_avatar_banner_sp;
        if (zA00) {
            i = C01914.msgr_avatars_style_2_no_avatar_convergence_half_body;
        }
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context context = c41681s62.A0C;
        Resources resources = context.getResources();
        ContextThemeWrapper contextThemeWrapperA02 = (resources == null || (configuration = resources.getConfiguration()) == null || 32 != (configuration.uiMode & 48)) ? AbstractC41929Jru.A02(context) : AbstractC41929Jru.A01(context);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A0M();
        c49312FhA05.A0q(60.0f);
        c49312FhA05.A2R(i);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        I14 i14 = new I14(c41681s62);
        i14.A06 = AbstractC480029j.A08(c2h4A0V, 2132022577);
        i14.A04 = EnumC40022Iym.A08;
        i14.AUx(0.0f);
        i14.A0s(AnonymousClass277.ALL, 6.0f);
        AbstractC37931I1b.A02(i14).A0q(60.0f);
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A04(AbstractC22353AkE.A03(contextThemeWrapperA02, EnumC41571rt.A20));
        AbstractC42040JuP.A0N(i14, c41921JrmA00);
        CallerContext callerContext = JJ8.A00;
        AbstractC42040JuP.A0C(callerContext, i14, c2h4A0V);
        I0O i0o = new I0O(c41681s62);
        i0o.A0t(AbstractC480029j.A08(c2h4A0V, 2132022576));
        ((I1C) i0o).A04 = EnumC39912Iwv.A02;
        ((I1C) i0o).A03 = EnumC39945IxS.A02;
        i0o.A0e(AnonymousClass277.TOP, 4.0f);
        AbstractC42040JuP.A0H(i0o, new C187868si(this, 37));
        AbstractC42040JuP.A0C(callerContext, i0o, c2h4A0V);
        return C2H5.A0K(c41681s6, c2h4A0V, null, c28u, c28u, enumC49622Gn);
    }
}
