package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23167AyJ extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;
    public GoogleAuthController A02;
    public GoogleDriveViewData A03;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23084Awp.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        GoogleDriveViewData googleDriveViewData = this.A03;
        GoogleAuthController googleAuthController = this.A02;
        AbstractC93764aE.A0k(1, application, googleDriveViewData, googleAuthController);
        C23084Awp c23084Awp = new C23084Awp(application);
        c23084Awp.A01 = googleDriveViewData;
        c23084Awp.A00 = googleAuthController;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23084Awp;
    }
}
