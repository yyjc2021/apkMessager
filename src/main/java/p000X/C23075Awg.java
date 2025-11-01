package p000X;

import android.app.Application;
import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.quicklog.reliability.UserFlowLogger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Awg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23075Awg extends AbstractSavedStateViewModelFactory {
    public Application A00;
    public FbUserSession A01;

    @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
    public ViewModel create(String str, Class cls, SavedStateHandle savedStateHandle) {
        C24750yX.A0G(savedStateHandle, 2);
        if (!cls.isAssignableFrom(C23088Awu.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
        EbPasskeySetupApi ebPasskeySetupApi = (EbPasskeySetupApi) AbstractC272018e.A05(132731);
        Application application = this.A00;
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(application, 1);
        AbstractC22361AkM.A0y(3, fbUserSession, userFlowLogger, ebPasskeySetupApi);
        C23088Awu c23088Awu = new C23088Awu(application);
        c23088Awu.A00 = application;
        c23088Awu.A01 = savedStateHandle;
        c23088Awu.A02 = fbUserSession;
        c23088Awu.A05 = userFlowLogger;
        c23088Awu.A04 = ebPasskeySetupApi;
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23088Awu);
        Integer num = C0RG.A00;
        C43081up c43081upA03 = AbstractC42831uN.A03(AbstractC43031uk.A02(num), viewModelScope);
        C0WF stateFlow = savedStateHandle.getStateFlow("isLoading", false);
        C0VW c0vwA10 = AbstractC22352AkD.A10(false);
        AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA10, stateFlow, null, 33), c43081upA03, 3);
        AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandle, c0vwA10, "isLoading", null, 29), c43081upA03, 3);
        c23088Awu.A0A = c0vwA10;
        C22479AmJ c22479AmJ = new C22479AmJ(c0vwA10, 12);
        c23088Awu.A07 = c22479AmJ;
        C43121ut c43121utA00 = AbstractC43111us.A00(num, 0);
        c23088Awu.A06 = c43121utA00;
        c23088Awu.A09 = c22479AmJ;
        c23088Awu.A08 = AbstractC07450Ay.A03(c43121utA00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23088Awu;
    }
}
