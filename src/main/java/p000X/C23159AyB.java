package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23159AyB extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(Aws.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A01;
        C18P.A1I(application, fbUserSession);
        Aws aws = new Aws(application);
        aws.A00 = application;
        aws.A02 = fbUserSession;
        aws.A01 = application.getApplicationContext();
        aws.A04 = C273318u.A00(82131);
        aws.A06 = AbstractC22354AkF.A0K();
        aws.A05 = C273318u.A00(67914);
        aws.A03 = C273518x.A00(82183);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aws;
    }
}
