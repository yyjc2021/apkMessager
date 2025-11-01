package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2o, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42309K2o implements ViewModelProvider.Factory {
    public Context A00;
    public LifecycleCoroutineScope A01;
    public AnonymousClass473 A02;
    public ContextualTaskParams A03;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        ContextualTaskParams contextualTaskParams = this.A03;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A01;
        Context context = this.A00;
        AnonymousClass473 anonymousClass473 = this.A02;
        C18Q.A0J(1, contextualTaskParams, lifecycleCoroutineScope, context, anonymousClass473);
        C39574IrQ c39574IrQ = new C39574IrQ();
        ((AbstractC37459Hr4) c39574IrQ).A00 = anonymousClass473;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39574IrQ.A02 = contextualTaskParams;
        c39574IrQ.A01 = lifecycleCoroutineScope;
        c39574IrQ.A00 = context;
        c39574IrQ.A03 = "IMPLEMENTATION";
        String str = contextualTaskParams.A05;
        C40921JYa c40921JYa = new C40921JYa();
        c40921JYa.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C41764Jn9(KOI.A00, c40921JYa, str, null, 80, 0));
        c39574IrQ.A05 = c0vwA10;
        c39574IrQ.A06 = c0vwA10;
        C39574IrQ.A00(contextualTaskParams.A03, c39574IrQ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39574IrQ;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
