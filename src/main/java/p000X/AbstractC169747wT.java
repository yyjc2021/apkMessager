package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.7wT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC169747wT {
    public static final boolean A00(InterfaceC164647mX interfaceC164647mX, boolean z) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (!z || !C6EI.A0C(interfaceC164647mX)) {
            return false;
        }
        C272118f.A01(67762);
        return C18N.A1X(C1CO.A0A(fbUserSessionA06), 36324380963460626L);
    }
}
