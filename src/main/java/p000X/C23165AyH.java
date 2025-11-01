package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23165AyH extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;
    public String A02;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23098Ax4.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A01;
        String str = this.A02;
        C18Q.A0W(application, fbUserSession, str);
        C23098Ax4 c23098Ax4 = new C23098Ax4(application);
        c23098Ax4.A00 = application;
        c23098Ax4.A01 = fbUserSession;
        c23098Ax4.A03 = str;
        C273418w c273418wA0H = AbstractC22354AkF.A0H();
        c23098Ax4.A02 = c273418wA0H;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new BTG((InterfaceC60216UDy) null, 30, AbstractC22357AkI.A0Q(c273418wA0H).A0L(), false, false));
        c23098Ax4.A06 = c0vwA10;
        c23098Ax4.A08 = c0vwA10;
        C0VW c0vwA00 = AbstractC07270Ab.A00(D58.A00);
        c23098Ax4.A05 = c0vwA00;
        c23098Ax4.A07 = c0vwA00;
        c23098Ax4.A04 = C22782ArZ.A00(C0RG.A0C, c23098Ax4, 49);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23098Ax4;
    }
}
