package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.JVd */
/* loaded from: classes8.dex */
public final class C40851JVd {
    public boolean A00;

    public final boolean A00(FbUserSession fbUserSession) {
        InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(fbUserSession, 0);
        if (!C18P.A1P(98344)) {
            return false;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA0B;
        return mobileConfigUnsafeContext.Ac4(36316156100880973L) && mobileConfigUnsafeContext.AxI(36597631077650436L) > 0 && !this.A00;
    }
}
