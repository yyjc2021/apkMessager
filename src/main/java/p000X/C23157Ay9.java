package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ay9 */
/* loaded from: classes6.dex */
public final class C23157Ay9 extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23108AxF.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A01;
        C18P.A1I(application, fbUserSession);
        C23108AxF c23108AxF = new C23108AxF(application);
        c23108AxF.A00 = application;
        c23108AxF.A01 = fbUserSession;
        c23108AxF.A02 = (CS9) C1C7.A02(null, fbUserSession, 82642);
        c23108AxF.A09 = AbstractC07270Ab.A00(null);
        c23108AxF.A08 = AbstractC22352AkD.A10(EnumC25998CMs.A04);
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        c23108AxF.A06 = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(null);
        c23108AxF.A05 = c0vwA002;
        C0VW c0vwA16 = AbstractC22357AkI.A16(false);
        c23108AxF.A07 = c0vwA16;
        c23108AxF.A0A = AbstractC07350Aj.A02(null, ViewModelKt.getViewModelScope(c23108AxF), C22440Alf.A00(c23108AxF, new InterfaceC17500kW[]{c0vwA002, c0vwA00, c0vwA16}, 6), new C07410As(0L));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23108AxF;
    }
}
