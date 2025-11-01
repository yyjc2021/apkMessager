package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2i, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42303K2i implements ViewModelProvider.Factory {
    public Context A00;
    public AnonymousClass473 A01;
    public C39668Isw A02;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Context context = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        C39668Isw c39668Isw = this.A02;
        C41611JkR c41611JkR = new C41611JkR(anonymousClass473);
        C41952JsM c41952JsM = new C41952JsM(context, anonymousClass473);
        C18Q.A0W(context, anonymousClass473, c39668Isw);
        DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = new DeterministicThreadAIAskMetaAiViewModel();
        deterministicThreadAIAskMetaAiViewModel.A00 = context;
        deterministicThreadAIAskMetaAiViewModel.A01 = anonymousClass473;
        deterministicThreadAIAskMetaAiViewModel.A04 = c39668Isw;
        deterministicThreadAIAskMetaAiViewModel.A02 = c41611JkR;
        deterministicThreadAIAskMetaAiViewModel.A03 = c41952JsM;
        String str = c39668Isw.A03;
        C24750yX.A0G(str, 1);
        C39577IrT c39577IrT = new C39577IrT();
        c39577IrT.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        J9U j9u = new J9U();
        j9u.A01 = str;
        j9u.A00 = c39577IrT;
        C0VW c0vwA11 = AbstractC22355AkG.A11(j9u);
        deterministicThreadAIAskMetaAiViewModel.A05 = c0vwA11;
        deterministicThreadAIAskMetaAiViewModel.A06 = c0vwA11;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return deterministicThreadAIAskMetaAiViewModel;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
