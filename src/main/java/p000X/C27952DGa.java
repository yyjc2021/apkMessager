package p000X;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27952DGa implements ViewModelProvider.Factory {
    public FbUserSession A00;
    public MigColorScheme A01;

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
        Object objA0j = AbstractC22357AkI.A0j(abstractC63202tV, 1);
        if (objA0j != null) {
            Application application = (Application) objA0j;
            MigColorScheme migColorScheme = this.A01;
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0H(application, 1, migColorScheme);
            C24750yX.A0G(fbUserSession, 3);
            C23102Ax9 c23102Ax9 = new C23102Ax9(application);
            c23102Ax9.A00 = application;
            c23102Ax9.A08 = migColorScheme;
            c23102Ax9.A03 = fbUserSession;
            c23102Ax9.A04 = AbstractC22354AkF.A0F();
            c23102Ax9.A07 = C273318u.A00(163910);
            MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
            c23102Ax9.A02 = mutableLiveDataA0A;
            c23102Ax9.A01 = mutableLiveDataA0A;
            c23102Ax9.A05 = C273318u.A00(99091);
            c23102Ax9.A06 = C18N.A0L();
            AbstractC42681u7.A02(null, null, new C22589Ao8(c23102Ax9, null, 44), ViewModelKt.getViewModelScope(c23102Ax9), 3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23102Ax9;
        }
        throw AnonymousClass001.A0O();
    }
}
