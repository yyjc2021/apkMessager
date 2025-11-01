package p000X;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGZ implements ViewModelProvider.Factory {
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
        if (cls.isAssignableFrom(C23078Awj.class)) {
            Application application = this.A00;
            FbUserSession fbUserSession = this.A01;
            C18P.A1I(application, fbUserSession);
            C23078Awj c23078Awj = new C23078Awj(application);
            c23078Awj.A04 = AbstractC29061Hl.A02(fbUserSession, 65705);
            c23078Awj.A02 = AbstractC29061Hl.A02(fbUserSession, 67910);
            c23078Awj.A03 = AbstractC22354AkF.A0F();
            EnumC25942CKo enumC25942CKo = EnumC25942CKo.A02;
            MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(enumC25942CKo);
            c23078Awj.A01 = mutableLiveDataA0B;
            c23078Awj.A00 = mutableLiveDataA0B;
            Object objA0D = C273418w.A0D(c23078Awj.A02);
            AbstractC42681u7.A02(null, null, new C29046Dm8(objA0D, null, 48), AbstractC22361AkM.A0w(c23078Awj), 3);
            ((EbIrbBackupProgressApi) C273418w.A0D(c23078Awj.A02)).A04();
            ((C2S9) C273418w.A0D(c23078Awj.A04)).A05(C22388Ako.A00(c23078Awj, 72), "irb_network_preference", enumC25942CKo.value);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23078Awj;
        }
        throw AbstractC22363AkO.A0h(cls);
    }
}
