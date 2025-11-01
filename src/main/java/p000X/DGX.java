package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGX implements ViewModelProvider.Factory {
    public Application A00;
    public FbUserSession A01;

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
        C24750yX.A0G(cls, 0);
        if (cls.isAssignableFrom(C23077Awi.class)) {
            Application application = this.A00;
            FbUserSession fbUserSession = this.A01;
            C18P.A1I(application, fbUserSession);
            C23077Awi c23077Awi = new C23077Awi(application);
            c23077Awi.A00 = application;
            c23077Awi.A01 = AbstractC29061Hl.A02(fbUserSession, 67910);
            c23077Awi.A03 = AbstractC22354AkF.A09();
            c23077Awi.A02 = AbstractC22363AkO.A0G(fbUserSession);
            Object objA0D = C273418w.A0D(c23077Awi.A01);
            AbstractC42681u7.A02(null, null, new C29046Dm8(objA0D, null, 48), AbstractC22361AkM.A0w(c23077Awi), 3);
            ((EbIrbBackupProgressApi) C273418w.A0D(c23077Awi.A01)).A04();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23077Awi;
        }
        throw AbstractC22363AkO.A0h(cls);
    }
}
