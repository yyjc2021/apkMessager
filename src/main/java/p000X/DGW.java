package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGW implements ViewModelProvider.Factory {
    public Context A00;
    public FbUserSession A01;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23136Axn.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        FbUserSession fbUserSession = this.A01;
        AvatarArtifactRepository avatarArtifactRepository = (AvatarArtifactRepository) AbstractC29061Hl.A06(fbUserSession, 82633);
        C6XW c6xw = (C6XW) C273318u.A05(this.A00, 132832);
        C18P.A1I(fbUserSession, avatarArtifactRepository);
        C24750yX.A0G(c6xw, 3);
        C23136Axn c23136Axn = new C23136Axn();
        c23136Axn.A00 = fbUserSession;
        c23136Axn.A01 = avatarArtifactRepository;
        c23136Axn.A02 = c6xw;
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        c23136Axn.A03 = c0vwA00;
        c23136Axn.A04 = c0vwA00;
        AbstractC42681u7.A02(null, null, new C22429AlT(c23136Axn, null, 43), ViewModelKt.getViewModelScope(c23136Axn), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23136Axn;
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
