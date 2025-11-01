package p000X;

import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.BottomSheetState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel$_bottomSheetState$1;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27956DGe implements ViewModelProvider.Factory {
    public Application A00;
    public FbUserSession A01;
    public boolean A02;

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
        if (cls.isAssignableFrom(EbOneTimeCodeRestoreViewModel.class)) {
            Application application = this.A00;
            FbUserSession fbUserSession = this.A01;
            boolean z = this.A02;
            SavedStateHandle savedStateHandleCreateSavedStateHandle = SavedStateHandleSupport.createSavedStateHandle(abstractC63202tV);
            int iA0A = AbstractC165627oS.A0A(application, fbUserSession, zA0V ? 1 : 0);
            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = new EbOneTimeCodeRestoreViewModel(application);
            ebOneTimeCodeRestoreViewModel.A01 = application;
            ebOneTimeCodeRestoreViewModel.A02 = savedStateHandleCreateSavedStateHandle;
            ebOneTimeCodeRestoreViewModel.A03 = fbUserSession;
            ebOneTimeCodeRestoreViewModel.A0Z = z;
            ebOneTimeCodeRestoreViewModel.A0D = " ";
            ebOneTimeCodeRestoreViewModel.A00 = TimeUnit.SECONDS.toMillis(10L);
            ebOneTimeCodeRestoreViewModel.A07 = AbstractC22354AkF.A0E();
            ebOneTimeCodeRestoreViewModel.A09 = AbstractC22354AkF.A0L();
            ebOneTimeCodeRestoreViewModel.A05 = AbstractC29061Hl.A02(fbUserSession, 82320);
            ebOneTimeCodeRestoreViewModel.A08 = AbstractC29061Hl.A02(fbUserSession, 82245);
            ebOneTimeCodeRestoreViewModel.A0B = AbstractC22354AkF.A0M();
            ebOneTimeCodeRestoreViewModel.A04 = AbstractC29061Hl.A02(fbUserSession, 82163);
            AbstractC272018e.A05(147779);
            ebOneTimeCodeRestoreViewModel.A0C = new C27850D9t(fbUserSession);
            ebOneTimeCodeRestoreViewModel.A0A = C273518x.A00(82226);
            ebOneTimeCodeRestoreViewModel.A06 = AbstractC93734aB.A0d();
            C43081up c43081upA0w = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0WF stateFlow = savedStateHandleCreateSavedStateHandle.getStateFlow("attemptCount", 0);
            C0VW c0vwA10 = AbstractC22352AkD.A10(0);
            AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA10, stateFlow, null, 21), c43081upA0w, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA10, "attemptCount", null, 23), c43081upA0w, iA0A);
            ebOneTimeCodeRestoreViewModel.A0H = c0vwA10;
            C43081up c43081upA0w2 = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0WF stateFlow2 = savedStateHandleCreateSavedStateHandle.getStateFlow("keyIsFromMoreOptionScreen", false);
            C0VW c0vwA102 = AbstractC22352AkD.A10(false);
            AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA102, stateFlow2, null, 22), c43081upA0w2, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA102, "keyIsFromMoreOptionScreen", null, 24), c43081upA0w2, iA0A);
            ebOneTimeCodeRestoreViewModel.A0P = c0vwA102;
            ebOneTimeCodeRestoreViewModel.A0O = savedStateHandleCreateSavedStateHandle.getMutableStateFlow("keyIsFromEvergreenNux", false);
            ebOneTimeCodeRestoreViewModel.A0Q = savedStateHandleCreateSavedStateHandle.getMutableStateFlow("keyIsFromPinBlockedScreen", false);
            ebOneTimeCodeRestoreViewModel.A0R = savedStateHandleCreateSavedStateHandle.getMutableStateFlow("keyIsFromPinLockedScreen", false);
            C43081up c43081upA0w3 = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0WF stateFlow3 = savedStateHandleCreateSavedStateHandle.getStateFlow("allowEnterCode", false);
            C0VW c0vwA103 = AbstractC22352AkD.A10(false);
            AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA103, stateFlow3, null, 23), c43081upA0w3, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA103, "allowEnterCode", null, 25), c43081upA0w3, iA0A);
            ebOneTimeCodeRestoreViewModel.A0M = c0vwA103;
            ViewState.Init init = ViewState.Init.A00;
            C43081up c43081upA0w4 = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0WF stateFlow4 = savedStateHandleCreateSavedStateHandle.getStateFlow("viewState", init);
            C0VW c0vwA00 = AbstractC07270Ab.A00(init);
            AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA00, stateFlow4, null, 24), c43081upA0w4, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA00, "viewState", null, 26), c43081upA0w4, iA0A);
            ebOneTimeCodeRestoreViewModel.A0L = c0vwA00;
            C43081up c43081upA0w5 = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0WF stateFlow5 = savedStateHandleCreateSavedStateHandle.getStateFlow("keyDeviceList", null);
            C0VW c0vwA002 = AbstractC07270Ab.A00(null);
            AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA002, stateFlow5, null, 25), c43081upA0w5, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA002, "keyDeviceList", null, 18), c43081upA0w5, iA0A);
            ebOneTimeCodeRestoreViewModel.A0J = c0vwA002;
            C22479AmJ c22479AmJ = new C22479AmJ(c0vwA002, 11);
            C43081up c43081upA0w6 = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0KO c0ko = C07320Ag.A00;
            ebOneTimeCodeRestoreViewModel.A0W = AbstractC07350Aj.A02(null, c43081upA0w6, c22479AmJ, c0ko);
            C43081up c43081upA0w7 = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0WF stateFlow6 = savedStateHandleCreateSavedStateHandle.getStateFlow("bottomSheetVisible", false);
            C0VW c0vwA104 = AbstractC22352AkD.A10(false);
            AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA104, stateFlow6, null, 17), c43081upA0w7, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA104, "bottomSheetVisible", null, 19), c43081upA0w7, iA0A);
            ebOneTimeCodeRestoreViewModel.A0I = c0vwA104;
            C43081up c43081upA0w8 = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0WF stateFlow7 = savedStateHandleCreateSavedStateHandle.getStateFlow("keyIsSendingNotification", false);
            C0VW c0vwA105 = AbstractC22352AkD.A10(false);
            AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA105, stateFlow7, null, 18), c43081upA0w8, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA105, "keyIsSendingNotification", null, 20), c43081upA0w8, iA0A);
            ebOneTimeCodeRestoreViewModel.A0S = c0vwA105;
            AnonymousClass188 anonymousClass188 = new AnonymousClass188(new EbOneTimeCodeRestoreViewModel$_bottomSheetState$1(null), new InterfaceC17500kW[]{c0vwA104, c0vwA002, c0vwA105, c0vwA102}, 3);
            ebOneTimeCodeRestoreViewModel.A0V = AbstractC07350Aj.A02(BottomSheetState.Hidden.A00, AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel), anonymousClass188, c0ko);
            C43081up c43081upA0w9 = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0WF stateFlow8 = savedStateHandleCreateSavedStateHandle.getStateFlow("currentScreenCode", "");
            C0VW c0vwA106 = AbstractC22352AkD.A10("");
            AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA106, stateFlow8, null, 19), c43081upA0w9, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA106, "currentScreenCode", null, 21), c43081upA0w9, iA0A);
            ebOneTimeCodeRestoreViewModel.A0N = c0vwA106;
            C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 0, 0);
            ebOneTimeCodeRestoreViewModel.A0G = c07370AoA00;
            ebOneTimeCodeRestoreViewModel.A0U = c07370AoA00;
            C43081up c43081upA0w10 = AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel);
            C0WF stateFlow9 = savedStateHandleCreateSavedStateHandle.getStateFlow("keyNotificationSentTimestamp", null);
            C0VW c0vwA003 = AbstractC07270Ab.A00(null);
            AbstractC42681u7.A02(null, null, new C22458Aly(c0vwA003, stateFlow9, null, 20), c43081upA0w10, iA0A);
            AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandleCreateSavedStateHandle, c0vwA003, "keyNotificationSentTimestamp", null, 22), c43081upA0w10, iA0A);
            ebOneTimeCodeRestoreViewModel.A0K = c0vwA003;
            ebOneTimeCodeRestoreViewModel.A0T = AbstractC07270Ab.A00(null);
            ebOneTimeCodeRestoreViewModel.A0F = new AtomicReference(null);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ebOneTimeCodeRestoreViewModel;
        }
        throw AbstractC22363AkO.A0h(cls);
    }
}
