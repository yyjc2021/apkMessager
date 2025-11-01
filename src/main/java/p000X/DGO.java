package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGO implements ViewModelProvider.Factory {
    public Context A00;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C30460EOi c30460EOi = new C30460EOi();
        c30460EOi.A03 = AbstractC22354AkF.A0F();
        c30460EOi.A04 = C273518x.A00(65825);
        c30460EOi.A00 = AbstractC22352AkD.A0B(C18N.A0g());
        c30460EOi.A01 = AbstractC22352AkD.A0B("");
        c30460EOi.A02 = AbstractC22352AkD.A0B(null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c30460EOi;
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
