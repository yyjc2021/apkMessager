package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.orca.R;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ise */
/* loaded from: classes8.dex */
public final class C39650Ise extends AbstractC39424Ioo implements InterfaceC44585Kz5 {
    public static final String __redex_internal_original_name = "DeterministicThreadFragment";
    public C37463HrA A00;
    public JTZ A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public C39650Ise() {
        C43744KkS c43744KkSA00 = C43744KkS.A00(this, 27);
        C43744KkS c43744KkSA002 = C43744KkS.A00(this, 24);
        Integer num = C0RG.A0C;
        C0K4 c0k4A01 = AbstractC39424Ioo.A01(num, c43744KkSA002, 25);
        this.A03 = AbstractC22352AkD.A0C(C43744KkS.A00(c0k4A01, 26), c43744KkSA00, C43754Kkc.A00(null, c0k4A01, 15), AbstractC93734aB.A1G(DeterministicThreadAIViewModel.class));
        this.A02 = AbstractC39424Ioo.A01(num, this, 17);
    }

    public final C42023Ju0 A0J() {
        C42023Ju0 c42023Ju0A1E = AbstractC36435HSq.A1E(((AbstractC39424Ioo) this).A02);
        Integer num = C0RG.A00;
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A27;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A02;
        String strA0t = C18N.A0t(requireContext(), 2132026389);
        C43346Kdu c43346Kdu = new C43346Kdu(this, 17);
        return C42023Ju0.A00(null, null, c42023Ju0A1E, null, null, null, C24750yX.A07(new C41775JnL(enumC40032Iyw, enumC40033Iyx, EnumC40033Iyx.A2G, EnumC40028Iys.A0P, null, num, strA0t, c43346Kdu, true)), 16777087, 0L, false, false, false, false);
    }

    @Override // p000X.InterfaceC44585Kz5
    public void Bpk() {
        C37463HrA c37463HrA = this.A00;
        if (c37463HrA == null) {
            C24750yX.A0O("feedbackViewModel");
            throw C0RU.createAndThrow();
        }
        C0K4 c0k4 = this.A03;
        String str = DeterministicThreadAIViewModel.A00(c0k4).A02;
        if (str == null) {
            str = "";
        }
        String str2 = DeterministicThreadAIViewModel.A00(c0k4).A01;
        c37463HrA.A07(str2 != null ? str2 : "", str);
    }

    @Override // p000X.InterfaceC44585Kz5
    public void BvJ() {
    }

    @Override // p000X.InterfaceC44585Kz5
    public void BvN() {
    }

    @Override // p000X.InterfaceC44585Kz5
    public void CBY() {
        ((C41715JmL) this.A02.getValue()).A02();
    }

    @Override // p000X.InterfaceC44585Kz5
    public void CGy(EnumC39840Ivl enumC39840Ivl) {
        C37463HrA c37463HrA = this.A00;
        if (c37463HrA == null) {
            C24750yX.A0O("feedbackViewModel");
            throw C0RU.createAndThrow();
        }
        C0K4 c0k4 = this.A03;
        String str = DeterministicThreadAIViewModel.A00(c0k4).A02;
        if (str == null) {
            str = "";
        }
        String str2 = DeterministicThreadAIViewModel.A00(c0k4).A01;
        if (str2 == null) {
            str2 = "";
        }
        c37463HrA.A04(enumC39840Ivl, str2, str, null);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0K4 c0k4 = this.A03;
        String str = DeterministicThreadAIViewModel.A00(c0k4).A02;
        if (str == null) {
            str = "";
        }
        String str2 = DeterministicThreadAIViewModel.A00(c0k4).A01;
        if (str2 == null) {
            str2 = "";
        }
        Integer num = C0RG.A0Y;
        MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC40066Izg.MISC, null, C18P.A0i(), null, null, null, null, null, null, null, null);
        Integer num2 = ((C42773KKu) A07()).A00.A01;
        C24750yX.A0G(num2, 1);
        C39600Irq c39600Irq = new C39600Irq();
        c39600Irq.A00 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = new JTZ(c39600Irq, metaAILoggingParams, num, str2, str);
        C41715JmL c41715JmL = (C41715JmL) this.A02.getValue();
        JTZ jtz = this.A01;
        if (jtz == null) {
            C24750yX.A0O("feedbackParams");
            throw C0RU.createAndThrow();
        }
        this.A00 = c41715JmL.A01(this, jtz, true);
        C0A7 c0a7A0H = AbstractC22360AkL.A0H(this);
        c0a7A0H.A0G(null, C39611Is1.class, R.id._name_removed__res_0x7f0b0e4b);
        AbstractC36438HSt.A1F(c0a7A0H, C39611Is1.class, true);
        C43329KdW.A02(this, LifecycleOwnerKt.getLifecycleScope(this), 5);
        C43329KdW.A02(this, LifecycleOwnerKt.getLifecycleScope(this), 7);
        ViewModel viewModel = (ViewModel) c0k4.getValue();
        C43329KdW.A02(viewModel, ViewModelKt.getViewModelScope(viewModel), 11);
    }
}
