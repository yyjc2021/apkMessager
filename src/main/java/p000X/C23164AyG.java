package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23164AyG extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public C2ON A01;
    public FbUserSession A02;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(AiBotImmersivePreviewTabViewModel.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A02;
        C2ON c2on = this.A01;
        C24750yX.A0H(application, 1, fbUserSession);
        C24750yX.A0G(c2on, 3);
        AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = new AiBotImmersivePreviewTabViewModel(application);
        aiBotImmersivePreviewTabViewModel.A00 = application;
        aiBotImmersivePreviewTabViewModel.A02 = fbUserSession;
        aiBotImmersivePreviewTabViewModel.A01 = c2on;
        aiBotImmersivePreviewTabViewModel.A03 = AbstractC22354AkF.A0G();
        aiBotImmersivePreviewTabViewModel.A04 = AbstractC29061Hl.A02(fbUserSession, 82591);
        aiBotImmersivePreviewTabViewModel.A07 = (AiBotImmersiveRepository) C1C7.A02(null, fbUserSession, 82609);
        aiBotImmersivePreviewTabViewModel.A09 = C29684Dwd.A00(C0RG.A0C, aiBotImmersivePreviewTabViewModel, 45);
        C0VW c0vwA10 = AbstractC22352AkD.A10(new BST(DKE.A00, null, U5H.A01, 0, C18N.A08(AbstractC165617oR.A0Q(aiBotImmersivePreviewTabViewModel.A03), 72621686459401015L), ((AtomicBoolean) ((C41768JnD) aiBotImmersivePreviewTabViewModel.A09.getValue()).A05.getValue()).get(), false));
        aiBotImmersivePreviewTabViewModel.A0C = c0vwA10;
        aiBotImmersivePreviewTabViewModel.A0D = AbstractC22352AkD.A0z(c0vwA10);
        aiBotImmersivePreviewTabViewModel.A06 = AbstractC29061Hl.A02(fbUserSession, 82614);
        aiBotImmersivePreviewTabViewModel.A05 = AbstractC29061Hl.A02(fbUserSession, 82613);
        C43121ut c43121utA00 = AbstractC43111us.A00(C0RG.A00, Integer.MAX_VALUE);
        aiBotImmersivePreviewTabViewModel.A0A = c43121utA00;
        aiBotImmersivePreviewTabViewModel.A0B = AbstractC07450Ay.A03(c43121utA00);
        aiBotImmersivePreviewTabViewModel.A08 = AbstractC165607oQ.A1B();
        C27512CwT c27512CwT = (C27512CwT) C273418w.A0D(aiBotImmersivePreviewTabViewModel.A04);
        if (!C18N.A1W(C273418w.A0B(c27512CwT.A01), AbstractC22356AkH.A0a(C28061Ce.A01, C27512CwT.A02, c27512CwT.A00))) {
            ((C41768JnD) aiBotImmersivePreviewTabViewModel.A09.getValue()).A04(false);
        }
        AbstractC42681u7.A02(null, null, new C29038Dm0(aiBotImmersivePreviewTabViewModel, null, 36), ViewModelKt.getViewModelScope(aiBotImmersivePreviewTabViewModel), 3);
        AbstractC42681u7.A02(null, null, new C22438Alc(aiBotImmersivePreviewTabViewModel, null, 3, true), ViewModelKt.getViewModelScope(aiBotImmersivePreviewTabViewModel), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aiBotImmersivePreviewTabViewModel;
    }
}
