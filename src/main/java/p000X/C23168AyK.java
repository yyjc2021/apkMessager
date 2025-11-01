package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23168AyK extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;
    public C27645CzG A02;
    public boolean A03;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23096Ax2.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A01;
        C27645CzG c27645CzG = this.A02;
        boolean z = this.A03;
        C18Q.A0W(application, fbUserSession, c27645CzG);
        C23096Ax2 c23096Ax2 = new C23096Ax2(application);
        c23096Ax2.A00 = application;
        c23096Ax2.A01 = fbUserSession;
        c23096Ax2.A06 = c27645CzG;
        c23096Ax2.A09 = z;
        c23096Ax2.A04 = AbstractC29061Hl.A02(fbUserSession, 82162);
        c23096Ax2.A05 = AbstractC29061Hl.A02(fbUserSession, 163995);
        c23096Ax2.A03 = C273518x.A00(32777);
        c23096Ax2.A02 = AbstractC93734aB.A0d();
        C0VW c0vwA10 = AbstractC22352AkD.A10(new BSO("", false, false, 0));
        c23096Ax2.A07 = c0vwA10;
        c23096Ax2.A08 = AbstractC22356AkH.A12(c0vwA10);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23096Ax2;
    }
}
