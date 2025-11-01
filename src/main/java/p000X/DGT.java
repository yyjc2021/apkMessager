package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGT implements ViewModelProvider.Factory {
    public FbUserSession A00;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls) {
        throw AbstractC22363AkO.A0q();
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        Object objA0j = AbstractC22357AkI.A0j(abstractC63202tV, 1);
        if (objA0j != null) {
            Application application = (Application) objA0j;
            FbUserSession fbUserSession = this.A00;
            int iA04 = AbstractC93754aD.A04(application, fbUserSession, 1);
            C23083Awo c23083Awo = new C23083Awo(application);
            c23083Awo.A00 = fbUserSession;
            c23083Awo.A06 = C273318u.A00(164240);
            c23083Awo.A01 = C273318u.A00(623);
            c23083Awo.A02 = C273318u.A00(622);
            c23083Awo.A04 = C273318u.A00(164241);
            c23083Awo.A07 = C273318u.A00(614);
            c23083Awo.A08 = C273318u.A00(615);
            c23083Awo.A05 = C273318u.A00(164230);
            c23083Awo.A03 = C273318u.A00(624);
            C0VW c0vwA00 = AbstractC07270Ab.A00(C17700kr.A00);
            c23083Awo.A0B = c0vwA00;
            c23083Awo.A0C = AbstractC22352AkD.A0z(c0vwA00);
            C22411AlB.A0G(c23083Awo, null, ViewModelKt.getViewModelScope(c23083Awo), iA04);
            c23083Awo.A0A = AbstractC165607oQ.A1B();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23083Awo;
        }
        throw AnonymousClass001.A0O();
    }
}
