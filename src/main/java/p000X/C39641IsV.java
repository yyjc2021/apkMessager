package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.PromptSheetAIViewModel;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IsV */
/* loaded from: classes8.dex */
public final class C39641IsV extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "PersistentPromptSheetFragment";
    public JR5 A00;
    public C40203J4r A01;
    public final C0K4 A02;

    public C39641IsV() {
        C43744KkS c43744KkSA00 = C43744KkS.A00(this, 32);
        C0K4 c0k4A01 = AbstractC39424Ioo.A01(C0RG.A0C, C43744KkS.A00(this, 29), 30);
        this.A02 = AbstractC22352AkD.A0C(C43744KkS.A00(c0k4A01, 31), c43744KkSA00, C43754Kkc.A00(null, c0k4A01, 16), AbstractC93734aB.A1G(PromptSheetAIViewModel.class));
    }

    @Override // p000X.AbstractC39424Ioo
    public void A0H(Function0 function0) {
        JR5 jr5 = this.A00;
        if (jr5 == null) {
            C24750yX.A0O("promptSheetLogger");
            throw C0RU.createAndThrow();
        }
        JR5.A00(jr5, null, 14);
        super.A0H(function0);
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        QuickPerformanceLogger quickPerformanceLogger;
        int iA02 = C0DX.A02(-1538736613);
        C40203J4r c40203J4r = this.A01;
        if (c40203J4r == null) {
            C24750yX.A0O("promptSheetPerfLogger");
            throw C0RU.createAndThrow();
        }
        if (!c40203J4r.A02.getAndSet(true) && (quickPerformanceLogger = c40203J4r.A00) != null) {
            quickPerformanceLogger.markerEnd(325717184, (short) 4);
        }
        super.onDestroy();
        C0DX.A08(1437226499, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0A7 c0a7A0H = AbstractC22360AkL.A0H(this);
        c0a7A0H.A0G(null, C39612Is2.class, R.id._name_removed__res_0x7f0b0e4b);
        AbstractC36438HSt.A1F(c0a7A0H, C39612Is2.class, true);
        C40321J9q c40321J9q = ((C42772KKt) A07()).A00.A01;
        C24750yX.A0G(c40321J9q, 1);
        C40203J4r c40203J4r = new C40203J4r();
        c40203J4r.A01 = c40321J9q;
        c40203J4r.A00 = QuickPerformanceLoggerProvider.getQPLInstance();
        c40203J4r.A02 = AbstractC36435HSq.A1K(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c40203J4r;
        AnonymousClass473 anonymousClass473 = ((C42772KKt) A07()).A00.A00;
        J9W j9w = ((C42772KKt) A07()).A00.A01.A01;
        C24750yX.A0H(anonymousClass473, 1, j9w);
        JR5 jr5 = new JR5();
        jr5.A01 = j9w;
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        jr5.A00 = interfaceC12540aG;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = jr5;
        JR5.A00(jr5, null, 16);
        String strA0t = C18N.A0t(requireContext(), 2132026691);
        String string = requireContext().getString(2132026690);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0r;
        A0G(new C42023Ju0(null, null, A0E(), new C41778JnO(enumC40032Iyw, enumC40032Iyw, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, string, C0RG.A01, C43986Kod.A00(this, 32), 2132026689), null, null, null, null, strA0t, null, null, 16772798, false, true, false, false, false));
        ViewModel viewModel = (ViewModel) this.A02.getValue();
        C43329KdW.A02(viewModel, ViewModelKt.getViewModelScope(viewModel), 13);
    }
}
