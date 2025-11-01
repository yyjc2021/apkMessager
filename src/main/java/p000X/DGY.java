package p000X;

import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGY implements ViewModelProvider.Factory {
    public Application A00;
    public FbUserSession A01;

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
        boolean zA0V = C24750yX.A0V(cls, abstractC63202tV);
        if (cls.isAssignableFrom(C23080Awl.class)) {
            Application application = this.A00;
            FbUserSession fbUserSession = this.A01;
            SavedStateHandle savedStateHandleCreateSavedStateHandle = SavedStateHandleSupport.createSavedStateHandle(abstractC63202tV);
            int iA0A = AbstractC165627oS.A0A(application, fbUserSession, zA0V ? 1 : 0);
            C23080Awl c23080Awl = new C23080Awl(application);
            c23080Awl.A00 = application;
            c23080Awl.A01 = savedStateHandleCreateSavedStateHandle;
            c23080Awl.A02 = fbUserSession;
            c23080Awl.A04 = AbstractC22354AkF.A0T();
            c23080Awl.A03 = AbstractC22363AkO.A0G(fbUserSession);
            C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23080Awl);
            Integer num = C0RG.A00;
            C43081up c43081upA03 = AbstractC42831uN.A03(AbstractC43031uk.A02(num), viewModelScope);
            C0WF stateFlow = savedStateHandleCreateSavedStateHandle.getStateFlow("isToggleOn", false);
            C0VW c0vwA10 = AbstractC22352AkD.A10(false);
            AbstractC42681u7.A02(null, null, new C29046Dm8(c0vwA10, stateFlow, null, 49), c43081upA03, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA10, "isToggleOn", null, 17), c43081upA03, iA0A);
            c23080Awl.A06 = c0vwA10;
            c23080Awl.A08 = c0vwA10;
            C07370Ao c07370AoA00 = C0Am.A00(num, 0, 0);
            c23080Awl.A05 = c07370AoA00;
            c23080Awl.A07 = c07370AoA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23080Awl;
        }
        throw AbstractC22363AkO.A0h(cls);
    }
}
