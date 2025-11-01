package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import com.meta.metaai.shared.litho.p129ui.feedback.FeedbackFragmentArgs;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Isc */
/* loaded from: classes8.dex */
public final class C39648Isc extends AbstractC39424Ioo implements InterfaceC44804L6j {
    public static final String __redex_internal_original_name = "AiLookupFragment";
    public final String A00 = __redex_internal_original_name;
    public final C0K4 A01 = AnonymousClass016.A01(C43748KkW.A00(this, 38));
    public final C0K4 A02;
    public final Integer A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public C39648Isc() {
        C43748KkW c43748KkWA00 = C43748KkW.A00(this, 42);
        C43748KkW c43748KkWA002 = C43748KkW.A00(this, 39);
        Integer num = C0RG.A0C;
        C0K4 c0k4A06 = AbstractC37438Hqe.A06(num, c43748KkWA002, 40);
        this.A02 = AbstractC22352AkD.A0C(C43748KkW.A00(c0k4A06, 41), c43748KkWA00, HUP.A00(null, c0k4A06, 43), AbstractC93734aB.A1G(C37464HrD.class));
        this.A04 = AbstractC37438Hqe.A06(num, this, 36);
        this.A05 = AbstractC37438Hqe.A06(num, this, 37);
        this.A03 = num;
    }

    @NeverInline
    public final C42023Ju0 A0J(Context context, JZD jzd) {
        C24750yX.A0G(jzd, 1);
        return C42023Ju0.A00(null, null, AbstractC36435HSq.A1E(((AbstractC39424Ioo) this).A02), null, null, null, jzd.A03 ? C24750yX.A07(AbstractC41146Jcv.A01(context, this, jzd.A02)) : C17700kr.A00, 16777087, 0L, false, false, false, false);
    }

    @Override // p000X.InterfaceC44804L6j
    public Integer AoZ() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44804L6j
    public /* bridge */ /* synthetic */ J1B Aob() {
        Integer num = ((C42767KKo) A07()).A00.A02.A05;
        C24750yX.A0G(num, 1);
        C39598Iro c39598Iro = new C39598Iro();
        c39598Iro.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39598Iro;
    }

    @Override // p000X.InterfaceC44804L6j
    public C37463HrA Aoc() {
        return (C37463HrA) this.A04.getValue();
    }

    @Override // p000X.InterfaceC44804L6j
    public C41715JmL Aod() {
        return (C41715JmL) this.A05.getValue();
    }

    @Override // p000X.InterfaceC44804L6j
    public String B0K() {
        String str = C37464HrD.A01(this).A00;
        return str == null ? "" : str;
    }

    @Override // p000X.InterfaceC44804L6j
    public String B0L() {
        String str = C37464HrD.A01(this).A01;
        return str == null ? "" : str;
    }

    @Override // p000X.InterfaceC44585Kz5
    public /* synthetic */ void Bpk() {
        Aoc().A07(B0K(), B0L());
    }

    @Override // p000X.InterfaceC44804L6j, p000X.InterfaceC44585Kz5
    public void BvJ() {
        ((C37464HrD) this.A02.getValue()).A02.A00(C39434Ioy.A00);
    }

    @Override // p000X.InterfaceC44804L6j, p000X.InterfaceC44585Kz5
    public void BvN() {
        this.A02.getValue();
    }

    @Override // p000X.InterfaceC44804L6j
    public void Bvw() {
        AbstractC36439HSu.A1G(this);
        A0G(A0J(requireContext(), C37464HrD.A01(this)));
    }

    @Override // p000X.InterfaceC44804L6j
    public void C54() {
        ((C37464HrD) this.A02.getValue()).A02.A00(C39436Ip0.A00);
    }

    @Override // p000X.InterfaceC44585Kz5
    public /* synthetic */ void CBY() {
        Aod().A02();
    }

    @Override // p000X.InterfaceC44804L6j
    public void CGl(FeedbackFragmentArgs feedbackFragmentArgs) {
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        if (interfaceC44164Ks8A08 != null) {
            AbstractC36439HSu.A16(AbstractC37438Hqe.A0A.A00(feedbackFragmentArgs, interfaceC44164Ks8A08, A09()), AbstractC22360AkL.A0H(this), C39419Ioj.class);
        }
        A0G(Aoc().A02());
    }

    @Override // p000X.InterfaceC44585Kz5
    public void CGy(EnumC39840Ivl enumC39840Ivl) {
        Aoc().A04(enumC39840Ivl, B0K(), B0L(), null);
        this.A02.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1591378874);
        C37464HrD c37464HrD = (C37464HrD) this.A02.getValue();
        if (c37464HrD.A0C) {
            boolean z = c37464HrD.A0D;
            JSO jso = c37464HrD.A05;
            if (z) {
                QuickPerformanceLogger quickPerformanceLogger = jso.A01;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerEnd(325718833, jso.A00, (short) 2);
                }
            } else {
                JSO.A00(jso, "cancel_reason", "View destroyed");
                QuickPerformanceLogger quickPerformanceLogger2 = jso.A01;
                if (quickPerformanceLogger2 != null) {
                    quickPerformanceLogger2.markerEnd(325718833, jso.A00, (short) 4);
                }
            }
        }
        super.onDestroyView();
        C0DX.A08(597885819, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C37464HrD c37464HrD = (C37464HrD) this.A02.getValue();
        C40953JZi c40953JZi = c37464HrD.A03;
        J9H j9h = c40953JZi.A01;
        if (j9h != null) {
            JSO jso = c37464HrD.A05;
            String str2 = c40953JZi.A06;
            String str3 = j9h.A01;
            String str4 = j9h.A00;
            if (str4 == null) {
                str4 = "";
            }
            int iA0E = AbstractC36436HSr.A0E(c40953JZi.A05, 0);
            if (iA0E == 0) {
                str = "MSGR_AI_LOOKUP";
            } else {
                if (iA0E != 1) {
                    throw C18N.A16();
                }
                str = "IGD_AI_LOOKUP";
            }
            AbstractC165637oT.A11(0, str2, str3, str4);
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            QuickPerformanceLogger quickPerformanceLogger = jso.A01;
            if (quickPerformanceLogger != null) {
                AbstractC85643yp.A00(quickPerformanceLogger, new C85633yo(str4, true), timeUnit, 325718833, jso.A00, -1L, true);
                C24750yX.A0G(jso.A02, 0);
            }
            JSO.A00(jso, "prompt_text", str2);
            JSO.A00(jso, "prompt_id", null);
            JSO.A00(jso, "referrer_session_id", str3);
            JSO.A00(jso, "tracking_id", "");
            JSO.A00(jso, "entrypoint", str);
            JSO.A00(jso, "intent_platform_entrypoint", null);
        }
        c37464HrD.A02.A00(C39437Ip1.A00);
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39604Iru.class);
        AbstractC42681u7.A02(null, null, new C36563HYq(this, null, 43), LifecycleOwnerKt.getLifecycleScope(this), 3);
        AbstractC42681u7.A02(null, null, new C36563HYq(this, null, 45), LifecycleOwnerKt.getLifecycleScope(this), 3);
        AbstractC42681u7.A02(null, null, new C36563HYq(this, null, 47), LifecycleOwnerKt.getLifecycleScope(this), 3);
        AnonymousClass473 anonymousClass473A09 = A09();
        KKK kkkA0D = A0D();
        AbstractC42681u7.A02(null, null, new C22684Apk(AbstractC36436HSr.A0R(this), this, kkkA0D, anonymousClass473A09, AbstractC16250gj.A1H(new FeedbackBadOption(EnumC39840Ivl.A04, 2132026854), new FeedbackBadOption(EnumC39840Ivl.A05, 2132026855), new FeedbackBadOption(EnumC39840Ivl.A03, 2132026851), new FeedbackBadOption(EnumC39840Ivl.A07, 2132026859)), (InterfaceC09350Kg) null, 43), LifecycleOwnerKt.getLifecycleScope(this), 3);
    }
}
