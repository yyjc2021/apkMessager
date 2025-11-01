package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ncu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48898Ncu implements ViewModelProvider.Factory {
    public C22G A00;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C45042LLk.class)) {
            throw AnonymousClass002.A05(cls, AbstractC22351AkC.A00(45), AnonymousClass001.A0k());
        }
        C22G c22g = this.A00;
        C24750yX.A0G(c22g, 1);
        C45042LLk c45042LLk = new C45042LLk();
        c45042LLk.A01 = c22g;
        c45042LLk.A00 = AbstractC22352AkD.A0B("");
        c45042LLk.A02 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c45042LLk;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
