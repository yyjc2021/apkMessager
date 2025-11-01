package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8wB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC189458wB {
    public static final boolean A00(FbUserSession fbUserSession, C1DO c1do) {
        C24750yX.A0G(fbUserSession, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return mobileConfigUnsafeContext.AcD(C1DO.A0A, 36325154057377962L) && mobileConfigUnsafeContext.AcD(c1do, 2342168163271596206L);
    }

    public static final boolean A01(C1DO c1do) {
        C24750yX.A0G(c1do, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (!mobileConfigUnsafeContext.AcD(C1DO.A0A, 36325154057377962L) || !mobileConfigUnsafeContext.AcD(c1do, 36325154057967791L)) {
            return false;
        }
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36325154057574572L);
        if (zAc4) {
            C78333kU.A00.A03("LmsGating", "User is high risk, not enabling LMS");
        }
        return !zAc4;
    }
}
