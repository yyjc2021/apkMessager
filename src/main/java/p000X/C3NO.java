package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/* renamed from: X.3NO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3NO implements ViewModelProvider.Factory {
    public static final C3NO A00 = new C3NO();

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls) {
        throw AnonymousClass001.A0q(AbstractC22351AkC.A00(47));
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        C24750yX.A0G(interfaceC09800Mt, 0);
        return AbstractC68763Cz.A00(AbstractC069308o.A00(interfaceC09800Mt));
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        C24750yX.A0G(cls, 1);
        return create(cls);
    }
}
