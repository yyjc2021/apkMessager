package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2j, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42304K2j implements ViewModelProvider.Factory {
    public Context A00;
    public AnonymousClass473 A01;
    public C39667Isv A02;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Context context = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        C39667Isv c39667Isv = this.A02;
        C41952JsM c41952JsM = new C41952JsM(context, anonymousClass473);
        C41611JkR c41611JkR = new C41611JkR(anonymousClass473);
        C18Q.A0W(context, anonymousClass473, c39667Isv);
        DeterministicThreadAIViewModel deterministicThreadAIViewModel = new DeterministicThreadAIViewModel();
        deterministicThreadAIViewModel.A00 = context;
        deterministicThreadAIViewModel.A01 = anonymousClass473;
        deterministicThreadAIViewModel.A04 = c39667Isv;
        deterministicThreadAIViewModel.A03 = c41952JsM;
        deterministicThreadAIViewModel.A02 = c41611JkR;
        C39584Ira c39584Ira = new C39584Ira(new C41765JnA(null, null, null, null, null, null));
        C41755Jn0 c41755Jn0 = new C41755Jn0();
        c41755Jn0.A00 = c39584Ira;
        c41755Jn0.A03 = false;
        c41755Jn0.A01 = null;
        c41755Jn0.A02 = null;
        C0VW c0vwA11 = AbstractC22355AkG.A11(c41755Jn0);
        deterministicThreadAIViewModel.A05 = c0vwA11;
        deterministicThreadAIViewModel.A06 = c0vwA11;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return deterministicThreadAIViewModel;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
