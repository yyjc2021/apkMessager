package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1Sx */
/* loaded from: classes2.dex */
public final class C31481Sx {
    public final C273418w A00 = C273518x.A00(99385);

    public static final boolean A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36316448160164975L);
    }

    public static final boolean A01() {
        C1BN.A0C();
        return C18N.A1V(C1DO.A07, C1CO.A08(), 2342159457375890555L);
    }
}
