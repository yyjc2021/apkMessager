package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27967DGp implements ViewModelProvider.Factory {
    public final FbUserSession A00;

    @NeverInline
    public C27967DGp(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls) {
        throw AbstractC22363AkO.A0q();
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        Object objA0j = AbstractC22357AkI.A0j(abstractC63202tV, 1);
        if (objA0j != null) {
            Application application = (Application) objA0j;
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(application, 1);
            C23087Awt c23087Awt = new C23087Awt(application);
            c23087Awt.A00 = fbUserSession;
            c23087Awt.A02 = C273318u.A00(164231);
            c23087Awt.A05 = AnonymousClass016.A01(new C22603AoM(c23087Awt, 17));
            c23087Awt.A06 = AnonymousClass016.A01(new C22603AoM(c23087Awt, 18));
            c23087Awt.A03 = C273318u.A00(82756);
            c23087Awt.A01 = C18N.A0L();
            c23087Awt.A04 = AbstractC29061Hl.A02(fbUserSession, 131496);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23087Awt;
        }
        throw AnonymousClass001.A0O();
    }
}
