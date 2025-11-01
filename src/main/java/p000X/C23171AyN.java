package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.AyN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23171AyN extends ViewModelProvider.AndroidViewModelFactory {
    public final Application A00;
    public final FbUserSession A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23171AyN(Application application, FbUserSession fbUserSession) {
        super(application);
        C18P.A1I(fbUserSession, application);
        this.A01 = fbUserSession;
        this.A00 = application;
    }

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (cls.isAssignableFrom(C23091Awx.class)) {
            return new C23091Awx(this.A00);
        }
        throw AbstractC22363AkO.A0h(cls);
    }
}
