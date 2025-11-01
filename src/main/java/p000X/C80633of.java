package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.3of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80633of extends C7TG {
    public C80633of(int i) {
    }

    @Override // p000X.C7TG
    public int A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36591888713056486L);
    }

    @Override // p000X.C7TG
    public boolean A01() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310456681562478L);
    }

    public C80633of() {
    }
}
