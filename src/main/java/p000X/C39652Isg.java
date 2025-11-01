package p000X;

import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.orca.R;
import com.meta.metaai.shared.litho.p129ui.feedback.FeedbackFragmentArgs;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Isg */
/* loaded from: classes8.dex */
public final class C39652Isg extends AbstractC39424Ioo implements InterfaceC44585Kz5 {
    public static final String __redex_internal_original_name = "WriteWithAIFragment";
    public JTZ A00;
    public C37463HrA A01;
    public C37465HrF A02;
    public C41862Jqi A03;
    public C42017Jtt A04;
    public WriteWithAICreationViewModel A05;
    public final C41782JnS A06 = AbstractC33121bL.A05("IMPLEMENTATION").A00;
    public final boolean A08 = AbstractC33121bL.A05("IMPLEMENTATION").A03;
    public final C0K4 A07 = AnonymousClass016.A00(C0RG.A0C, AbstractC36435HSq.A1N(this, 38));

    public static C40971Ja0 A02(AbstractC37438Hqe abstractC37438Hqe) {
        return ((C42775KKw) abstractC37438Hqe.A07()).A00.A01;
    }

    public static final void A03(C39652Isg c39652Isg) {
        String str;
        c39652Isg.A0K().A09();
        c39652Isg.A0G((C42023Ju0) c39652Isg.A0K().A0C.getValue());
        C41862Jqi c41862Jqi = c39652Isg.A03;
        if (c41862Jqi != null) {
            C41803Jns c41803Jns = c41862Jqi.A04;
            Integer num = c41862Jqi.A05.A05;
            EnumC56836SXz enumC56836SXzA00 = AbstractC41151Jd0.A00(num);
            EnumC40067Izh enumC40067Izh = EnumC40067Izh.WRITE;
            c41803Jns.A07(enumC40067Izh, enumC56836SXzA00, null);
            c41803Jns.A08(enumC40067Izh, AbstractC41151Jd0.A00(num), null);
            C42017Jtt c42017Jtt = c39652Isg.A04;
            if (c42017Jtt != null) {
                c42017Jtt.A08();
                c39652Isg.A0K().A0B(AbstractC41151Jd0.A01(A02(c39652Isg).A02), A02(c39652Isg).A02.A00);
                WriteWithAICreationViewModel writeWithAICreationViewModelA0K = c39652Isg.A0K();
                C43328KdV.A01(writeWithAICreationViewModelA0K, ViewModelKt.getViewModelScope(writeWithAICreationViewModelA0K), 17);
                return;
            }
            str = "writeWithAIperfLogger";
        } else {
            str = "writeWithAILogger";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A04(C39652Isg c39652Isg, Integer num) {
        FeedbackFragmentArgs feedbackFragmentArgs = new FeedbackFragmentArgs(((C42775KKw) c39652Isg.A07()).A00.A00, ((C40940JYu) c39652Isg.A0J().A06.getValue()).A00, num, null, AbstractC40522JHp.A00());
        if (num.intValue() != 1) {
            c39652Isg.A0G(C42023Ju0.A00(null, c39652Isg.A0E(), c39652Isg.A0J().A02(), null, null, null, null, 16773119, 0L, false, false, false, false));
        } else {
            c39652Isg.A0G(C42023Ju0.A00(null, c39652Isg.A0E(), c39652Isg.A0J().A01(), null, null, null, null, 16773119, 0L, false, false, false, false));
        }
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = c39652Isg.A08();
        if (interfaceC44164Ks8A08 != null) {
            Bundle bundleA00 = AbstractC37438Hqe.A0A.A00(feedbackFragmentArgs, interfaceC44164Ks8A08, ((C42775KKw) c39652Isg.A07()).A00.A00);
            C0A7 c0a7A0H = AbstractC22360AkL.A0H(c39652Isg);
            c0a7A0H.A0S(C0A7.A00(bundleA00, c0a7A0H, C39419Ioj.class), null, R.id._name_removed__res_0x7f0b0e4b);
            AbstractC36438HSt.A1F(c0a7A0H, C39419Ioj.class, true);
        }
    }

    @NeverInline
    public final C37463HrA A0J() {
        C37463HrA c37463HrA = this.A01;
        if (c37463HrA != null) {
            return c37463HrA;
        }
        C24750yX.A0O("feedbackViewModel");
        throw C0RU.createAndThrow();
    }

    public final WriteWithAICreationViewModel A0K() {
        WriteWithAICreationViewModel writeWithAICreationViewModel = this.A05;
        if (writeWithAICreationViewModel != null) {
            return writeWithAICreationViewModel;
        }
        AbstractC22352AkD.A14();
        throw C0RU.createAndThrow();
    }

    public final String A0L() {
        C39701ItT c39701ItT;
        String str;
        AbstractC40255J6s abstractC40255J6s = ((C40959JZo) A0K().A0D.getValue()).A01;
        return (!(abstractC40255J6s instanceof C39701ItT) || (c39701ItT = (C39701ItT) abstractC40255J6s) == null || (str = c39701ItT.A00) == null) ? "" : str;
    }

    public final String A0M() {
        C39701ItT c39701ItT;
        String str;
        AbstractC40255J6s abstractC40255J6s = ((C40959JZo) A0K().A0D.getValue()).A01;
        return (!(abstractC40255J6s instanceof C39701ItT) || (c39701ItT = (C39701ItT) abstractC40255J6s) == null || (str = c39701ItT.A01) == null) ? "" : str;
    }

    @Override // p000X.InterfaceC44585Kz5
    public void Bpk() {
        A0J().A07(A0L(), A0M());
    }

    @Override // p000X.InterfaceC44585Kz5
    public void BvJ() {
        A0J().A03();
    }

    @Override // p000X.InterfaceC44585Kz5
    public void BvN() {
        A0J().A08(A0L(), A0M(), null);
    }

    @Override // p000X.InterfaceC44585Kz5
    public void CBY() {
        ((C41715JmL) this.A07.getValue()).A02();
    }

    @Override // p000X.InterfaceC44585Kz5
    public void CGy(EnumC39840Ivl enumC39840Ivl) {
        A0J().A04(enumC39840Ivl, A0L(), A0L(), null);
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1120174442);
        C41862Jqi c41862Jqi = this.A03;
        if (c41862Jqi == null) {
            C24750yX.A0O("writeWithAILogger");
            throw C0RU.createAndThrow();
        }
        c41862Jqi.A04.A04(EnumC40067Izh.WRITE, AbstractC41151Jd0.A00(c41862Jqi.A05.A05), null);
        super.onDestroy();
        C0DX.A08(-443621553, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A04 = new C42017Jtt(A02(this));
        this.A03 = new C41862Jqi(A09(), A02(this));
        Integer num = C0RG.A00;
        MetaAILoggingParams metaAILoggingParams = A02(this).A01;
        Integer num2 = A02(this).A05;
        C39602Irs c39602Irs = new C39602Irs();
        c39602Irs.A00 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A07();
        this.A00 = new JTZ(c39602Irs, metaAILoggingParams, num, "", "");
        Application applicationA0N = AbstractC36438HSt.A0N(this);
        AnonymousClass473 anonymousClass473 = ((C42775KKw) A07()).A00.A00;
        C40971Ja0 c40971Ja0A02 = A02(this);
        C24750yX.A0G(c40971Ja0A02, 3);
        C42305K2k c42305K2k = new C42305K2k();
        c42305K2k.A00 = applicationA0N;
        c42305K2k.A01 = anonymousClass473;
        c42305K2k.A02 = c40971Ja0A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        WriteWithAICreationViewModel writeWithAICreationViewModel = (WriteWithAICreationViewModel) new ViewModelProvider(this, c42305K2k).get(WriteWithAICreationViewModel.class);
        C24750yX.A0G(writeWithAICreationViewModel, 0);
        this.A05 = writeWithAICreationViewModel;
        C41715JmL c41715JmL = (C41715JmL) this.A07.getValue();
        JTZ jtz = this.A00;
        if (jtz == null) {
            str = "feedbackParams";
        } else {
            C37463HrA c37463HrAA01 = c41715JmL.A01(this, jtz, this.A08);
            C24750yX.A0G(c37463HrAA01, 0);
            this.A01 = c37463HrAA01;
            Application applicationA0N2 = AbstractC36438HSt.A0N(this);
            AnonymousClass473 anonymousClass4732 = ((C42775KKw) A07()).A00.A00;
            C40971Ja0 c40971Ja0 = A0K().A06;
            EnumC39908Iwr enumC39908Iwr = c40971Ja0.A0G ? EnumC39908Iwr.A0D : c40971Ja0.A0F ? EnumC39908Iwr.A0C : EnumC39908Iwr.A0B;
            String strA01 = AbstractC41152Jd1.A01(A02(this).A05);
            A07();
            C37465HrF c37465HrF = (C37465HrF) new ViewModelProvider(this, new C42316K2v(applicationA0N2, new Bundle(0), anonymousClass4732, this.A06, A02(this).A01, enumC39908Iwr, A02(this).A04.A00, strA01, null, true, A02(this).A0G, A02(this).A0F, false, true)).get(C37465HrF.class);
            C24750yX.A0G(c37465HrF, 0);
            this.A02 = c37465HrF;
            C0A7 c0a7A0H = AbstractC22360AkL.A0H(this);
            c0a7A0H.A0G(null, C39614Is4.class, R.id._name_removed__res_0x7f0b0e4b);
            AbstractC36438HSt.A1F(c0a7A0H, C39614Is4.class, true);
            C43328KdV.A01(this, LifecycleOwnerKt.getLifecycleScope(this), 2);
            C43328KdV.A01(this, LifecycleOwnerKt.getLifecycleScope(this), 4);
            C43328KdV.A01(this, LifecycleOwnerKt.getLifecycleScope(this), 6);
            C43328KdV.A01(this, LifecycleOwnerKt.getLifecycleScope(this), 8);
            C37465HrF c37465HrF2 = this.A02;
            if (c37465HrF2 != null) {
                c37465HrF2.A0F();
                return;
            }
            str = "nuxViewModel";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
