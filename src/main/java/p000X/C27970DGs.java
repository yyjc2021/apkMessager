package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.pages.app.commshub.suggestions.model.ContextualSuggestionModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGs */
/* loaded from: classes6.dex */
public final class C27970DGs implements ViewModelProvider.Factory {
    public final C273418w A00 = AbstractC22354AkF.A0F();

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C22G c22gA0G = AbstractC22357AkI.A0G(this.A00);
        C24750yX.A0G(c22gA0G, 1);
        C23117AxT c23117AxT = new C23117AxT();
        c23117AxT.A00 = c22gA0G;
        c23117AxT.A01 = AbstractC22352AkD.A0D(new ContextualSuggestionModel(null, null, null, null, null, null, null, null, null, null, null, null, AnonymousClass001.A0x()));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23117AxT;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }
}
