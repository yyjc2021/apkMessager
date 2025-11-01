package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGR implements ViewModelProvider.Factory {
    public FbUserSession A00;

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
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0H(application, 1, fbUserSession);
            C23079Awk c23079Awk = new C23079Awk(application);
            c23079Awk.A00 = fbUserSession;
            c23079Awk.A03 = C273318u.A00(618);
            c23079Awk.A01 = AbstractC22355AkG.A0H(619);
            c23079Awk.A04 = C273318u.A00(164232);
            c23079Awk.A02 = C273318u.A00(617);
            C0VW c0vwA10 = AbstractC22352AkD.A10(new C4W(null));
            c23079Awk.A05 = c0vwA10;
            c23079Awk.A06 = AbstractC22352AkD.A0z(c0vwA10);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23079Awk;
        }
        throw AnonymousClass001.A0O();
    }
}
