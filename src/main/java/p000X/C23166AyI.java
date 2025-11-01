package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel.C01271;
import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23166AyI extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;
    public UserKey A02;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        InterfaceC17500kW interfaceC17500kWA00;
        InterfaceC17500kW interfaceC17500kWA002;
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(AvatarDetailActivityViewModel.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A01;
        UserKey userKey = this.A02;
        C18P.A1I(application, fbUserSession);
        C24750yX.A0G(userKey, 3);
        AvatarDetailActivityViewModel avatarDetailActivityViewModel = new AvatarDetailActivityViewModel(application);
        avatarDetailActivityViewModel.A00 = fbUserSession;
        avatarDetailActivityViewModel.A0B = userKey;
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        avatarDetailActivityViewModel.A0E = c0vwA00;
        avatarDetailActivityViewModel.A0G = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(null);
        avatarDetailActivityViewModel.A0F = c0vwA002;
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 0, 0);
        avatarDetailActivityViewModel.A0D = c07370AoA00;
        avatarDetailActivityViewModel.A0C = c07370AoA00;
        avatarDetailActivityViewModel.A02 = AbstractC29061Hl.A02(fbUserSession, 82575);
        avatarDetailActivityViewModel.A04 = AbstractC29061Hl.A02(fbUserSession, 82573);
        avatarDetailActivityViewModel.A07 = AbstractC29061Hl.A02(fbUserSession, 82574);
        avatarDetailActivityViewModel.A01 = AbstractC29061Hl.A02(fbUserSession, 67685);
        avatarDetailActivityViewModel.A08 = C273518x.A00(3);
        avatarDetailActivityViewModel.A05 = C273318u.A00(82626);
        avatarDetailActivityViewModel.A0A = C273318u.A00(82628);
        avatarDetailActivityViewModel.A09 = C273318u.A00(82627);
        avatarDetailActivityViewModel.A03 = C273318u.A00(82625);
        avatarDetailActivityViewModel.A06 = C273518x.A00(82645);
        boolean zAreEqual = C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, userKey.f3830id);
        avatarDetailActivityViewModel.A0H = zAreEqual;
        if (zAreEqual) {
            interfaceC17500kWA00 = ((PoseRepository) C273418w.A0D(avatarDetailActivityViewModel.A07)).A07;
            interfaceC17500kWA002 = ((C27352CtE) C273418w.A0D(avatarDetailActivityViewModel.A04)).A08;
        } else {
            C17700kr c17700kr = C17700kr.A00;
            interfaceC17500kWA00 = AbstractC07270Ab.A00(c17700kr);
            interfaceC17500kWA002 = AbstractC07270Ab.A00(c17700kr);
        }
        C0B1.A03(ViewModelKt.getViewModelScope(avatarDetailActivityViewModel), new AnonymousClass188(avatarDetailActivityViewModel.new C01271(null), new InterfaceC17500kW[]{c0vwA002, interfaceC17500kWA00, interfaceC17500kWA002, ((AvatarConfigRepository) C273418w.A0D(avatarDetailActivityViewModel.A01)).A04}, 3));
        C0B1.A03(ViewModelKt.getViewModelScope(avatarDetailActivityViewModel), AbstractC22355AkG.A0c(new C22438Alc(avatarDetailActivityViewModel, null, 7), ((AvatarConfigRepository) C273418w.A0D(avatarDetailActivityViewModel.A01)).A06));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return avatarDetailActivityViewModel;
    }
}
