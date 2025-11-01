package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.orca.R;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import com.meta.metaai.shared.litho.p129ui.feedback.FeedbackFragmentArgs;
import redex.C$StoreFenceHelper;

/* renamed from: X.Isd */
/* loaded from: classes8.dex */
public final class C39649Isd extends AbstractC39424Ioo implements InterfaceC44804L6j {
    public static final String __redex_internal_original_name = "AiMediaFragment";
    public final String A00 = __redex_internal_original_name;
    public final C0K4 A01;
    public final Integer A02;
    public final C0K4 A03;
    public final C0K4 A04;

    public C39649Isd() {
        C43759Kkh c43759KkhA01 = C43759Kkh.A01(this, 3);
        C43759Kkh c43759KkhA012 = C43759Kkh.A01(this, 0);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C43759Kkh.A00(num, c43759KkhA012, 1);
        this.A01 = AbstractC22352AkD.A0C(C43759Kkh.A01(c0k4A00, 2), c43759KkhA01, HUP.A00(null, c0k4A00, 46), AbstractC93734aB.A1G(C37460Hr5.class));
        this.A03 = AbstractC37438Hqe.A06(num, this, 48);
        this.A04 = AbstractC37438Hqe.A06(num, this, 49);
        this.A02 = C0RG.A0u;
    }

    public static final C42023Ju0 A02(C39649Isd c39649Isd) {
        C40314J9j c40314J9j = (C40314J9j) ((C37460Hr5) c39649Isd.A01.getValue()).A09.getValue();
        C42023Ju0 c42023Ju0A1E = AbstractC36435HSq.A1E(((AbstractC39424Ioo) c39649Isd).A02);
        boolean z = c40314J9j.A02;
        Integer num = C0RG.A00;
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A14;
        String strA0t = C18N.A0t(c39649Isd.requireContext(), 2132026461);
        C36628Had c36628HadA00 = C36628Had.A00(c39649Isd, 8);
        return C42023Ju0.A00(null, null, c42023Ju0A1E, null, null, null, AbstractC16250gj.A1H(new C41775JnL(enumC40032Iyw, z ? EnumC40033Iyx.A2O : EnumC40033Iyx.A1G, z ? EnumC40033Iyx.A2G : EnumC40033Iyx.A1G, EnumC40028Iys.A0P, null, num, strA0t, c36628HadA00, z), AbstractC41146Jcv.A01(c39649Isd.requireContext(), c39649Isd, z)), 16776831, 0L, false, false, true, false);
    }

    @Override // p000X.InterfaceC44804L6j
    public Integer AoZ() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44804L6j
    public /* bridge */ /* synthetic */ J1B Aob() {
        Integer num = ((C42768KKp) A07()).A00.A01.A00;
        C24750yX.A0G(num, 1);
        C39599Irp c39599Irp = new C39599Irp();
        c39599Irp.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39599Irp;
    }

    @Override // p000X.InterfaceC44804L6j
    public C37463HrA Aoc() {
        return (C37463HrA) this.A03.getValue();
    }

    @Override // p000X.InterfaceC44804L6j
    public C41715JmL Aod() {
        return (C41715JmL) this.A04.getValue();
    }

    @Override // p000X.InterfaceC44804L6j
    public String B0K() {
        return ((C40314J9j) ((C37460Hr5) this.A01.getValue()).A09.getValue()).A00;
    }

    @Override // p000X.InterfaceC44804L6j
    public String B0L() {
        return ((C40314J9j) ((C37460Hr5) this.A01.getValue()).A09.getValue()).A01;
    }

    @Override // p000X.InterfaceC44585Kz5
    public /* synthetic */ void Bpk() {
        Aoc().A07(B0K(), B0L());
    }

    @Override // p000X.InterfaceC44804L6j, p000X.InterfaceC44585Kz5
    public /* synthetic */ void BvJ() {
    }

    @Override // p000X.InterfaceC44804L6j, p000X.InterfaceC44585Kz5
    public /* synthetic */ void BvN() {
    }

    @Override // p000X.InterfaceC44804L6j
    public void Bvw() {
        AbstractC36439HSu.A1G(this);
        A0G(A02(this));
    }

    @Override // p000X.InterfaceC44804L6j
    public /* synthetic */ void C54() {
    }

    @Override // p000X.InterfaceC44585Kz5
    public /* synthetic */ void CBY() {
        Aod().A02();
    }

    @Override // p000X.InterfaceC44804L6j
    public void CGl(FeedbackFragmentArgs feedbackFragmentArgs) {
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        if (interfaceC44164Ks8A08 != null) {
            Bundle bundleA00 = AbstractC37438Hqe.A0A.A00(feedbackFragmentArgs, interfaceC44164Ks8A08, ((C42768KKp) A07()).A00.A00);
            C0A7 c0a7A0H = AbstractC22360AkL.A0H(this);
            c0a7A0H.A0S(C0A7.A00(bundleA00, c0a7A0H, C39419Ioj.class), null, R.id._name_removed__res_0x7f0b0e4b);
            AbstractC36438HSt.A1F(c0a7A0H, C39419Ioj.class, true);
        }
        A0G(Aoc().A02());
    }

    @Override // p000X.InterfaceC44585Kz5
    public /* synthetic */ void CGy(EnumC39840Ivl enumC39840Ivl) {
        Aoc().A04(enumC39840Ivl, B0K(), B0L(), null);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0A7 c0a7A0H = AbstractC22360AkL.A0H(this);
        c0a7A0H.A0G(null, C39605Irv.class, R.id._name_removed__res_0x7f0b0e4b);
        AbstractC36438HSt.A1F(c0a7A0H, C39605Irv.class, true);
        AnonymousClass473 anonymousClass473A09 = A09();
        KKK kkkA0D = A0D();
        AbstractC42681u7.A02(null, null, new C22684Apk(AbstractC36436HSr.A0R(this), this, kkkA0D, anonymousClass473A09, AbstractC16250gj.A1H(new FeedbackBadOption(EnumC39840Ivl.A04, 2132026854), new FeedbackBadOption(EnumC39840Ivl.A05, 2132026855), new FeedbackBadOption(EnumC39840Ivl.A03, 2132026851), new FeedbackBadOption(EnumC39840Ivl.A07, 2132026859)), (InterfaceC09350Kg) null, 43), LifecycleOwnerKt.getLifecycleScope(this), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(this, null, 1), LifecycleOwnerKt.getLifecycleScope(this), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(this, null, 3), LifecycleOwnerKt.getLifecycleScope(this), 3);
    }
}
