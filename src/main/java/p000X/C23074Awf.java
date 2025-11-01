package p000X;

import android.app.Application;
import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbDefaultUpsellBottomSheetViewModel$Lce;
import redex.C$StoreFenceHelper;

/* renamed from: X.Awf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23074Awf extends AbstractSavedStateViewModelFactory {
    public Application A00;
    public FbUserSession A01;

    @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
    public ViewModel create(String str, Class cls, SavedStateHandle savedStateHandle) {
        C24750yX.A0G(savedStateHandle, 2);
        if (!cls.isAssignableFrom(C23081Awm.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        C22F c22f = (C22F) AbstractC272018e.A05(67914);
        FbUserSession fbUserSession = this.A01;
        C22A c22a = (C22A) AbstractC29061Hl.A06(fbUserSession, 66213);
        CST cst = (CST) AbstractC29061Hl.A06(fbUserSession, 82330);
        Application application = this.A00;
        DMU dmu = (DMU) C272118f.A01(82190);
        C24750yX.A0G(application, 1);
        AbstractC22363AkO.A0u(3, c22f, dmu, c22a, cst);
        C23081Awm c23081Awm = new C23081Awm(application);
        c23081Awm.A00 = application;
        c23081Awm.A01 = savedStateHandle;
        c23081Awm.A05 = c22f;
        c23081Awm.A03 = dmu;
        c23081Awm.A02 = c22a;
        c23081Awm.A04 = cst;
        EbDefaultUpsellBottomSheetViewModel$Lce.Loading loading = EbDefaultUpsellBottomSheetViewModel$Lce.Loading.A00;
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23081Awm);
        Integer num = C0RG.A00;
        C43081up c43081upA03 = AbstractC42831uN.A03(AbstractC43031uk.A02(num), viewModelScope);
        C0WF stateFlow = savedStateHandle.getStateFlow("avatars", loading);
        C0VW c0vwA00 = AbstractC07270Ab.A00(loading);
        AbstractC42681u7.A02(null, null, new C29046Dm8(c0vwA00, stateFlow, null, 38), c43081upA03, 3);
        AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandle, c0vwA00, "avatars", null, 14), c43081upA03, 3);
        c23081Awm.A08 = c0vwA00;
        c23081Awm.A0B = c0vwA00;
        C43081up c43081upA032 = AbstractC42831uN.A03(AbstractC43031uk.A02(num), ViewModelKt.getViewModelScope(c23081Awm));
        C0WF stateFlow2 = savedStateHandle.getStateFlow("isBottomSheetExpanded", false);
        C0VW c0vwA10 = AbstractC22352AkD.A10(false);
        AbstractC42681u7.A02(null, null, new C29046Dm8(c0vwA10, stateFlow2, null, 39), c43081upA032, 3);
        AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandle, c0vwA10, "isBottomSheetExpanded", null, 15), c43081upA032, 3);
        c23081Awm.A09 = c0vwA10;
        c23081Awm.A0C = c0vwA10;
        C43081up c43081upA033 = AbstractC42831uN.A03(AbstractC43031uk.A02(num), ViewModelKt.getViewModelScope(c23081Awm));
        C0WF stateFlow3 = savedStateHandle.getStateFlow("isFlowFinished", false);
        C0VW c0vwA102 = AbstractC22352AkD.A10(false);
        AbstractC42681u7.A02(null, null, new C29046Dm8(c0vwA102, stateFlow3, null, 40), c43081upA033, 3);
        AbstractC42681u7.A02(null, null, C29053DmF.A01(savedStateHandle, c0vwA102, "isFlowFinished", null, 16), c43081upA033, 3);
        c23081Awm.A0A = c0vwA102;
        C07370Ao c07370AoA00 = C0Am.A00(num, 0, 0);
        c23081Awm.A07 = c07370AoA00;
        c23081Awm.A06 = c07370AoA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23081Awm;
    }
}
