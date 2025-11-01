package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1tQ */
/* loaded from: classes2.dex */
public final class C1tQ {
    public static final void A00() {
        C18N.A1I(C18P.A0W().edit(), C1DM.A2l, true);
    }

    public final boolean A01(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36325355920906547L)) {
            return false;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return z ? mobileConfigUnsafeContext.Ac4(36325355920841010L) : mobileConfigUnsafeContext.AcD(c1do, 36325355920841010L);
    }
}
