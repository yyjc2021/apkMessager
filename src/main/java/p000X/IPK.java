package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$drawable.C01925;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IPK extends C1H4 {
    public static final CallerContext A04;
    public static final Map A05;
    public FbUserSession A00;
    public String A01;
    public Function0 A02;
    public Function0 A03;

    static {
        Map map = C08O.A03;
        A04 = CallerContext.A0B(AbstractC069208n.A01(IPK.class));
        A05 = AbstractC93754aD.A0y("comments_sticker_nux", C18O.A0y(2132022561, 2132022559), C18N.A17("stories_stickers_picker", C18O.A0y(2132022560, 2132022558)));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Map map = A05;
        String str = this.A01;
        C03R c03r = (C03R) map.get(str);
        int iA04 = c03r != null ? AbstractC22357AkI.A04(c03r) : 2132022560;
        C03R c03r2 = (C03R) map.get(str);
        int iA042 = c03r2 != null ? AbstractC22356AkH.A04(c03r2) : 2132022558;
        boolean zA1X = C18N.A1X(C1CO.A03(), 72339992432676695L);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0D, 0, AbstractC22357AkI.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A0M();
        c49312FhA05.A0q(60.0f);
        int i = C01914.avatar_sticker_upsell_avatar_banner_sp;
        if (zA1X) {
            i = C01925.airbender_nux_assets_style2_avatar_section_null_state_half_body;
        }
        c49312FhA05.A2R(i);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        I14 i14A08 = AbstractC42040JuP.A08(c41681s62, 0);
        i14A08.A06 = AbstractC480029j.A08(c2h4A0V, iA04);
        i14A08.A04 = EnumC40022Iym.A0F;
        i14A08.A0o(true);
        i14A08.AUx(0.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        i14A08.A0s(anonymousClass277, 6.0f);
        AbstractC37931I1b.A02(i14A08).A0q(100.0f);
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        Context context = c41681s62.A0C;
        C41611rx c41611rx = C41601rw.A02;
        c41921JrmA00.A04(c41611rx.A02(context));
        AbstractC42040JuP.A0N(i14A08, c41921JrmA00);
        CallerContext callerContext = A04;
        AbstractC42040JuP.A0C(callerContext, i14A08, c2h4A0V);
        I14 i14 = new I14(c41681s62);
        i14.A06 = AbstractC480029j.A08(c2h4A0V, iA042);
        i14.A04 = EnumC40022Iym.A08;
        i14.AUx(0.0f);
        i14.A0s(anonymousClass277, 6.0f);
        AbstractC37931I1b.A02(i14).A0q(100.0f);
        C41921Jrm c41921JrmA002 = C41921Jrm.A00();
        c41921JrmA002.A04(c41611rx.A03(context, EnumC41571rt.A20));
        AbstractC42040JuP.A0N(i14, c41921JrmA002);
        AbstractC42040JuP.A0C(callerContext, i14, c2h4A0V);
        I0O i0o = new I0O(c41681s62);
        i0o.A0t(AbstractC480029j.A08(c2h4A0V, 2132022576));
        ((I1C) i0o).A04 = EnumC39912Iwv.A03;
        ((I1C) i0o).A03 = EnumC39945IxS.A02;
        i0o.A0e(AnonymousClass277.TOP, 4.0f);
        AbstractC42040JuP.A0H(i0o, new C187868si(this, 35));
        AbstractC42040JuP.A0C(callerContext, i0o, c2h4A0V);
        return C2H5.A07(c41681s6, c2h4A0V, c29xA0Q);
    }
}
