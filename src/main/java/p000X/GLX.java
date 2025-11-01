package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes7.dex */
public final class GLX {
    public static final boolean A00(FbUserSession fbUserSession, boolean z) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A0B(fbUserSession, 0);
        return (mobileConfigUnsafeContext.AcD(z ? C1DO.A09 : C1DO.A0A, 36313381554887806L) || mobileConfigUnsafeContext.AcD(C1DO.A0A, 36313381555870852L)) && !mobileConfigUnsafeContext.Ac4(36313381556788361L);
    }

    public static final boolean A01(boolean z) {
        C1DO c1do = z ? C1DO.A09 : C1DO.A0A;
        C1BN.A0A();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return (mobileConfigUnsafeContext.AcD(c1do, 36313381552528499L) || mobileConfigUnsafeContext.AcD(c1do, 36313381555149951L)) && !mobileConfigUnsafeContext.AcD(c1do, 36313381556788361L);
    }
}
