package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.22L */
/* loaded from: classes2.dex */
public final class C22L {
    public long A00() {
        C1BN.A0C();
        return C18N.A0B(C1CO.A08(), 36602136498280575L);
    }

    public boolean A01() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320661521646225L);
    }

    public boolean A02() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36320661524267682L);
    }

    public boolean A03(boolean z) {
        C1BN.A0C();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        return z ? C18N.A1X(interfaceC90164IoA08, 36320661523808926L) : C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36320661523808926L);
    }
}
