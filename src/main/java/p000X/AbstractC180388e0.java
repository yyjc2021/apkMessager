package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8e0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC180388e0 {
    public static final Integer A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602643304749431L);
        if (jAxI != 1) {
            if (jAxI == 2) {
                return C0RG.A01;
            }
            if (jAxI == 3) {
                return C0RG.A0C;
            }
        }
        return C0RG.A00;
    }
}
