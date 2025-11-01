package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.reels.unreadviewer.viewmodel.UnreadReelsViewerViewModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27968DGq implements ViewModelProvider.Factory {
    public final FbUserSession A00;

    public C27968DGq(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(UnreadReelsViewerViewModel.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        FbUserSession fbUserSession = this.A00;
        UnreadReelsViewerViewModel unreadReelsViewerViewModel = new UnreadReelsViewerViewModel();
        unreadReelsViewerViewModel.A00 = fbUserSession;
        unreadReelsViewerViewModel.A01 = C273318u.A00(69519);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return unreadReelsViewerViewModel;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }
}
