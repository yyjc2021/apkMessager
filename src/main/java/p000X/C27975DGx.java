package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27975DGx implements ViewModelProvider.Factory {
    public final long A00;
    public final FbUserSession A01;
    public final C27848D9r A02;
    public final String A03;

    @NeverInline
    public C27975DGx(FbUserSession fbUserSession, C27848D9r c27848D9r, String str, long j) {
        C18P.A1I(fbUserSession, c27848D9r);
        this.A01 = fbUserSession;
        this.A02 = c27848D9r;
        this.A00 = j;
        this.A03 = str;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23118AxU.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        FbUserSession fbUserSession = this.A01;
        C27848D9r c27848D9r = this.A02;
        long j = this.A00;
        String str = this.A03;
        C23118AxU c23118AxU = new C23118AxU();
        c23118AxU.A01 = fbUserSession;
        c23118AxU.A02 = c27848D9r;
        c23118AxU.A00 = j;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new BTJ());
        c23118AxU.A03 = c0vwA10;
        c23118AxU.A04 = c0vwA10;
        c27848D9r.A03(fbUserSession, str, j);
        c27848D9r.A04(new DR3(c23118AxU));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23118AxU;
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
