package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3oK */
/* loaded from: classes3.dex */
public final class C80433oK {
    public final C0M4 A00 = new C271918d(32841);

    @NeverInline
    public C80433oK() {
    }

    public boolean A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350452505333L) == 3;
    }

    public boolean A01() {
        return C18N.A1X(AbstractC76803hP.A0B(C18Q.A09()), 36313875473571717L) || ((C80533oV) this.A00.get()).A00();
    }

    public boolean A02() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875475734418L);
    }
}
