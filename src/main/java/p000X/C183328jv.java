package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8jv */
/* loaded from: classes5.dex */
public final class C183328jv extends C1H4 {
    public final String A00;
    public final Function0 A01;
    public final boolean A02;
    public final FbUserSession A03;

    public C183328jv(FbUserSession fbUserSession, String str, Function0 function0, boolean z) {
        this.A03 = fbUserSession;
        this.A00 = str;
        this.A02 = z;
        this.A01 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C123295rH c123295rH;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(AbstractC480329m.A00(c479229a), 66203);
        C4C8 c4c8 = (C4C8) AbstractC272018e.A05(16425);
        String strA08 = AbstractC480029j.A08(c479229a, 2132034159);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C183558kR(strA08));
        C2JG c2jgA002 = C2JB.A00(c479229a, C183568kS.A00);
        int iIntValue = ((Number) c2jgA002.A00()).intValue();
        RunnableC183578kT runnableC183578kT = new Runnable() { // from class: X.8kT
            public static final String __redex_internal_original_name = "BusinessChatAnimatedTitleBarSubtitleComponent$render$animationRunnable$1";

            public RunnableC183578kT() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                c2jg.A05(C21779AaG.A00);
            }
        };
        Integer numValueOf = Integer.valueOf(iIntValue);
        String str = this.A00;
        C2JI.A00(c479229a, new C183588kU(c4c8, c2jgA00, c2jgA002, this, runnableC183578kT, strA08, iIntValue), new Object[]{numValueOf, str, Boolean.valueOf(this.A02)});
        if (((Number) c2jgA002.A00()).intValue() == 0 || str == null || str.length() == 0) {
            c123295rH = null;
        } else {
            EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, AbstractC10760Rg.A0V("subtitle_", (AbstractC165627oS.A08(c2jgA002) + 1) % 2));
            AnonymousClass488 anonymousClass488 = C2IU.A00;
            c51932RwA00.A03(anonymousClass488);
            c51932RwA00.A02(0.0f);
            AbstractC165607oQ.A1R(c51932RwA00, 400);
            AnonymousClass488 anonymousClass4882 = C2IU.A08;
            c51932RwA00.A03(anonymousClass4882);
            Integer num = C0RG.A0N;
            c51932RwA00.A05(new C125505vU(num, -40.0f));
            AbstractC165607oQ.A1R(c51932RwA00, 400);
            C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, AbstractC10760Rg.A0V("subtitle_", AbstractC165627oS.A08(c2jgA002) % 2));
            c51932RwA002.A03(anonymousClass488);
            c51932RwA002.A01(0.0f);
            AbstractC165607oQ.A1R(c51932RwA002, MapboxConstants.ANIMATION_DURATION);
            c51932RwA002.A03(anonymousClass4882);
            c51932RwA002.A04(new C125505vU(num, 40.0f));
            AbstractC165607oQ.A1R(c51932RwA002, 400);
            c123295rH = new C123295rH(new C51932Rw[]{c51932RwA00, c51932RwA002}, 200);
        }
        C2S1.A00(c479229a, c123295rH);
        FbUserSession fbUserSession = this.A03;
        CharSequence charSequence = (CharSequence) c2jgA00.A00();
        C29Y c29y = C29X.A02;
        C29X c29xA00 = c29y.A00(new C29X(null, new C50192Ix(C0RG.A00, new C186608qJ(this, 34))));
        return new C180538eN(fbUserSession, new C29X(c29xA00 != c29y ? c29xA00 : null, new C123305rI(c479229a.A06, EnumC51922Rv.LOCAL, AbstractC10760Rg.A0V("subtitle_", ((Number) c2jgA002.A00()).intValue() % 2))), migColorScheme, null, charSequence);
    }
}
