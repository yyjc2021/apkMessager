package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23160AyC extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23076Awh.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A01;
        C18P.A1I(application, fbUserSession);
        C23076Awh c23076Awh = new C23076Awh(application);
        c23076Awh.A00 = AbstractC29061Hl.A02(fbUserSession, 82162);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23076Awh;
    }
}
