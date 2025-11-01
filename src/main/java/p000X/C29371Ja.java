package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1Ja */
/* loaded from: classes2.dex */
public final class C29371Ja implements C4G9 {
    @Override // p000X.C4G9
    public InterfaceC09520Lc AKq() {
        return (InterfaceC09520Lc) C272118f.A01(65941);
    }

    @Override // p000X.C4G9
    public boolean isEnabled() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342162571223776654L);
    }
}
