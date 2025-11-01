package p000X;

import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/* renamed from: X.DGn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27965DGn implements ViewModelProvider.Factory {
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls) {
        throw AbstractC22363AkO.A0q();
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        C18O.A1K(cls, 0, abstractC63202tV);
        if (cls.equals(C9AG.class)) {
            SavedStateHandleSupport.createSavedStateHandle(abstractC63202tV);
            DFC dfc = DFC.A00;
            DFD dfd = DFD.A00;
            DFE dfe = DFE.A00;
            Integer num = C0RG.A00;
            return new C9AG(dfc, dfd, dfe, null, null, null, num, num, "PLACEHOLDER_STRING_WILL_NOT_RENDER_IF_NOT_REPLACED", "PLACEHOLDER_STRING_WILL_NOT_RENDER_IF_NOT_REPLACED", "PLACEHOLDER_STRING_WILL_NOT_RENDER_IF_NOT_REPLACED", "PLACEHOLDER_STRING_WILL_NOT_RENDER_IF_NOT_REPLACED", null, null, "", null, false, false);
        }
        throw AnonymousClass002.A05(cls, "Not supported View Model ", AnonymousClass001.A0k());
    }
}
