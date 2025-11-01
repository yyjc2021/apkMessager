package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EbTransientAutoRestoreViewModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27955DGd implements ViewModelProvider.Factory {
    public Application A00;
    public FbUserSession A01;
    public EnumC25999CMt A02;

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
        if (cls.isAssignableFrom(EbTransientAutoRestoreViewModel.class)) {
            Application application = this.A00;
            FbUserSession fbUserSession = this.A01;
            EnumC25999CMt enumC25999CMt = this.A02;
            C18Q.A0W(application, fbUserSession, enumC25999CMt);
            EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel = new EbTransientAutoRestoreViewModel(application);
            ebTransientAutoRestoreViewModel.A00 = application;
            ebTransientAutoRestoreViewModel.A01 = fbUserSession;
            ebTransientAutoRestoreViewModel.A0E = enumC25999CMt;
            ebTransientAutoRestoreViewModel.A0D = AbstractC29061Hl.A02(fbUserSession, 82162);
            ebTransientAutoRestoreViewModel.A09 = AbstractC22354AkF.A0L();
            ebTransientAutoRestoreViewModel.A06 = AbstractC22354AkF.A0E();
            ebTransientAutoRestoreViewModel.A07 = AbstractC29061Hl.A02(fbUserSession, 82234);
            ebTransientAutoRestoreViewModel.A04 = C273518x.A00(82233);
            ebTransientAutoRestoreViewModel.A03 = AbstractC29061Hl.A02(fbUserSession, 82319);
            ebTransientAutoRestoreViewModel.A0A = C273518x.A00(82226);
            Integer num = C0RG.A0C;
            ebTransientAutoRestoreViewModel.A0G = AnonymousClass016.A00(num, C22452Als.A00(ebTransientAutoRestoreViewModel, 14));
            ebTransientAutoRestoreViewModel.A0F = AnonymousClass016.A00(num, C22452Als.A00(ebTransientAutoRestoreViewModel, 13));
            ebTransientAutoRestoreViewModel.A02 = AbstractC29061Hl.A02(fbUserSession, 82327);
            ebTransientAutoRestoreViewModel.A0B = AbstractC22354AkF.A0M();
            ebTransientAutoRestoreViewModel.A05 = AbstractC29061Hl.A02(fbUserSession, 82198);
            ebTransientAutoRestoreViewModel.A08 = C273318u.A00(132730);
            ebTransientAutoRestoreViewModel.A0C = AbstractC22354AkF.A0B();
            ebTransientAutoRestoreViewModel.A0I = AbstractC22357AkI.A16(false);
            C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 0, 0);
            ebTransientAutoRestoreViewModel.A0H = c07370AoA00;
            ebTransientAutoRestoreViewModel.A0J = new C07380Ap(null, c07370AoA00);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ebTransientAutoRestoreViewModel;
        }
        throw AbstractC22363AkO.A0h(cls);
    }
}
