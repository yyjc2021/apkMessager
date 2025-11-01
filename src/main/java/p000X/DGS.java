package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGS implements ViewModelProvider.Factory {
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
            int iA04 = AbstractC93754aD.A04(application, fbUserSession, 1);
            C23082Awn c23082Awn = new C23082Awn(application);
            c23082Awn.A00 = fbUserSession;
            c23082Awn.A03 = C273318u.A00(620);
            c23082Awn.A04 = C273318u.A00(164232);
            C0VW c0vwA00 = AbstractC07270Ab.A00(C17700kr.A00);
            c23082Awn.A05 = c0vwA00;
            c23082Awn.A09 = AbstractC22352AkD.A0z(c0vwA00);
            C0VW c0vwA16 = AbstractC22357AkI.A16(false);
            c23082Awn.A07 = c0vwA16;
            c23082Awn.A0B = AbstractC22352AkD.A0z(c0vwA16);
            C0VW c0vwA002 = AbstractC07270Ab.A00(C18170lm.A00);
            c23082Awn.A08 = c0vwA002;
            c23082Awn.A0C = AbstractC22352AkD.A0z(c0vwA002);
            C0VW c0vwA162 = AbstractC22357AkI.A16(true);
            c23082Awn.A06 = c0vwA162;
            c23082Awn.A0A = AbstractC22352AkD.A0z(c0vwA162);
            c23082Awn.A02 = C273318u.A00(618);
            c23082Awn.A01 = AbstractC22355AkG.A0H(619);
            C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23082Awn);
            Integer num = C0RG.A00;
            AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22411AlB(c23082Awn, null, 1), viewModelScope, iA04);
            AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22411AlB(c23082Awn, null, 0), ViewModelKt.getViewModelScope(c23082Awn), iA04);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23082Awn;
        }
        throw AnonymousClass001.A0O();
    }
}
