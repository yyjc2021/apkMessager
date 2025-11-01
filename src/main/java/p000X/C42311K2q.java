package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.promptsheet.creation.impl.data.PromptSheetAIRepository;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.PromptSheetAIViewModel;
import com.meta.metaai.promptsheet.service.PromptSheetAINetworkService;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2q, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42311K2q implements ViewModelProvider.Factory {
    public Context A00;
    public AnonymousClass473 A01;
    public JR5 A02;
    public C40203J4r A03;
    public C40321J9q A04;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Context context = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        C40321J9q c40321J9q = this.A04;
        JR5 jr5 = this.A02;
        C40203J4r c40203J4r = this.A03;
        C79W c79wA00 = AbstractC99564kv.A00(context, anonymousClass473, C0RG.A00);
        C24750yX.A0G(c79wA00, 3);
        PromptSheetAINetworkService promptSheetAINetworkService = new PromptSheetAINetworkService();
        promptSheetAINetworkService.A00 = context;
        promptSheetAINetworkService.A02 = anonymousClass473;
        promptSheetAINetworkService.A01 = c79wA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PromptSheetAIRepository promptSheetAIRepository = new PromptSheetAIRepository();
        promptSheetAIRepository.A00 = context;
        promptSheetAIRepository.A01 = anonymousClass473;
        promptSheetAIRepository.A02 = promptSheetAINetworkService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PromptSheetAIViewModel promptSheetAIViewModel = new PromptSheetAIViewModel();
        promptSheetAIViewModel.A00 = context;
        promptSheetAIViewModel.A01 = anonymousClass473;
        promptSheetAIViewModel.A05 = c40321J9q;
        promptSheetAIViewModel.A02 = jr5;
        promptSheetAIViewModel.A03 = c40203J4r;
        promptSheetAIViewModel.A04 = promptSheetAIRepository;
        promptSheetAIViewModel.A08 = C42031JuB.A01();
        C39582IrY c39582IrY = C39582IrY.A00;
        C24750yX.A0K(c39582IrY, "null cannot be cast to non-null type com.meta.metaai.promptsheet.creation.impl.viewmodel.PromptUIState");
        C0VW c0vwA00 = AbstractC07270Ab.A00(c39582IrY);
        promptSheetAIViewModel.A06 = c0vwA00;
        promptSheetAIViewModel.A07 = c0vwA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return promptSheetAIViewModel;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
