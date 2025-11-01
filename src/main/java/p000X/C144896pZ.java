package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6pZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144896pZ implements ViewModelProvider.Factory {
    public FbUserSession A00;
    public ThreadKey A01;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        return new C140666i4(this.A00, this.A01);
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
