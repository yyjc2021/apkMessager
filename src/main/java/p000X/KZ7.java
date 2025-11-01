package p000X;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KZ7 implements Runnable {
    public static final String __redex_internal_original_name = "ZeroOptinInterstitialComponentSpec$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ C39300Ile A03;
    public final /* synthetic */ InterfaceC44361KvP A04;

    public KZ7(FbUserSession fbUserSession, C41681s6 c41681s6, C39300Ile c39300Ile, InterfaceC44361KvP interfaceC44361KvP, int i) {
        this.A01 = fbUserSession;
        this.A02 = c41681s6;
        this.A03 = c39300Ile;
        this.A00 = i;
        this.A04 = interfaceC44361KvP;
    }

    @Override // java.lang.Runnable
    public void run() {
        FbUserSession fbUserSession = this.A01;
        if (!C18N.A1X(C1CO.A08(), 36310632788984869L)) {
            Context context = this.A02.A0C;
            int i = this.A00;
            InterfaceC44361KvP interfaceC44361KvP = this.A04;
            DialogC39084Ifv dialogC39084Ifv = new DialogC39084Ifv(context);
            ((AbstractDialogC37018HhD) dialogC39084Ifv).A00 = true;
            ((AbstractDialogC37018HhD) dialogC39084Ifv).A02 = false;
            ((AbstractDialogC37018HhD) dialogC39084Ifv).A01 = false;
            dialogC39084Ifv.A01 = fbUserSession;
            dialogC39084Ifv.A02 = interfaceC44361KvP;
            dialogC39084Ifv.A00 = i;
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(dialogC39084Ifv.getContext());
            C38687IVc c38687IVc = new C38687IVc();
            IJP ijp = new IJP(c38687IVc, c41681s6A0L, 0, 0);
            String[] strArr = {"dialogDismissListener", "fbUserSession", "optinDismissListener", "optinQplInstanceKey"};
            ijp.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            ijp.A02 = bitSetA1D;
            ijp.A01 = c38687IVc;
            ijp.A00 = c41681s6A0L;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38687IVc.A01 = fbUserSession;
            bitSetA1D.set(1);
            c38687IVc.A02 = dialogC39084Ifv.A02;
            bitSetA1D.set(2);
            c38687IVc.A00 = dialogC39084Ifv.A00;
            bitSetA1D.set(3);
            c38687IVc.A03 = dialogC39084Ifv;
            AbstractC93744aC.A1G(ijp, bitSetA1D, strArr, 0, 4);
            dialogC39084Ifv.setContentView(LithoView.A03(ijp.A01, c41681s6A0L));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            dialogC39084Ifv.show();
            return;
        }
        C41681s6 c41681s6 = this.A02;
        C39300Ile c39300Ile = this.A03;
        JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6);
        Context context2 = c41681s6.A0C;
        JYR jyrA002 = jyrA00.A00((Activity) context2);
        C0M4 c0m4 = C38695IVk.A07;
        String strA0f = AbstractC36440HSv.A0f(context2, fbUserSession, AbstractC36435HSq.A12(c0m4), "autoflex_zorp_reconsider_body_text_with_tos", 2132018937);
        String str = c39300Ile.A03;
        C0DK c0dk = new C0DK(context2.getResources());
        c0dk.A03(strA0f);
        c0dk.A03(" ");
        c0dk.A03(str);
        c0dk.A06(new ForegroundColorSpan(AbstractC22353AkE.A03(context2, EnumC41571rt.A0B)), str, str, 33);
        c0dk.A03(".");
        SpannableString spannableStringA00 = c0dk.A00();
        spannableStringA00.setSpan(new C37175Hjt(1), strA0f.length() + 1, spannableStringA00.length(), 33);
        I14 i14 = new I14(c41681s6);
        i14.A06 = spannableStringA00;
        i14.A04 = EnumC40022Iym.A0O;
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        i14.A0t(anonymousClass277, 12.0f);
        i14.A0t(AnonymousClass277.VERTICAL, 10.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        i14.A0t(anonymousClass2772, 16.0f);
        i14.A0s(anonymousClass2772, 4.0f);
        CallerContext callerContext = C38695IVk.A05;
        AnonymousClass271 anonymousClass271A0S = AbstractC22352AkD.A0S(i14.A0T(callerContext), AbstractC474926y.A01(c41681s6, null));
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        String strA0f2 = AbstractC36440HSv.A0f(context2, fbUserSession, AbstractC36435HSq.A12(c0m4), "autoflex_optin_interstitial_title_v3", 2132018920);
        I14 i142 = new I14(c41681s6);
        if (strA0f2 == null) {
            ((AbstractC42040JuP) i142).A00 = true;
        }
        i142.A06 = strA0f2;
        i142.A04 = EnumC40022Iym.A0G;
        i142.A0o(true);
        i142.A89(C28u.CENTER);
        i142.A0t(anonymousClass277, 24.0f);
        i142.A0t(anonymousClass2772, 16.0f);
        AbstractC42040JuP.A0B(callerContext, i142, c26uA01);
        c26uA01.A2P(anonymousClass271A0S);
        c26uA01.A1t(anonymousClass277, 12.0f);
        jyrA002.A0E = c26uA01.A00;
        jyrA002.A08 = EnumC39855Iw0.A02;
        I12 i12 = new I12(c41681s6);
        I0R i0r = new I0R(c41681s6);
        i0r.A0t(AbstractC36440HSv.A0f(context2, fbUserSession, AbstractC36435HSq.A12(c0m4), "autoflex_optin_reconsider_stay_online", 2132018923));
        ((I1C) i0r).A03 = EnumC39945IxS.A02;
        AbstractC42040JuP.A0G(i0r, c41681s6, C38695IVk.class, "ZeroOptinInterstitialComponent", -764388441);
        i12.A0q(i0r);
        I0R i0r2 = new I0R(c41681s6);
        i0r2.A0t(AbstractC36440HSv.A0f(context2, fbUserSession, AbstractC36435HSq.A12(c0m4), "autoflex_optin_reconsider_lose_connection", 2132018922));
        ((I1C) i0r2).A03 = EnumC39945IxS.A06;
        AbstractC42040JuP.A0G(i0r2, c41681s6, C38695IVk.class, "ZeroOptinInterstitialComponent", -80085504);
        i12.A0r(i0r2);
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 0);
        i12.A03 = num;
        C40118J1h c40118J1h = new C40118J1h();
        c40118J1h.A00 = i12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        jyrA002.A0A = c40118J1h;
        jyrA002.A01(callerContext).A02();
    }
}
