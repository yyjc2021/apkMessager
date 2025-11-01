package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/* loaded from: classes6.dex */
public final class DGN implements ViewModelProvider.Factory {
    public C1Ae A00;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Object objA0f = AbstractC93744aC.A0f(this.A00, 82829);
        C24750yX.A0K(objA0f, "null cannot be cast to non-null type T of com.facebook.messaging.avatar.avatarprofile.ui.PreviewPhotoProfilePictureViewModelFactory.create");
        return (ViewModel) objA0f;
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
