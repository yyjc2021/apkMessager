package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1hv */
/* loaded from: classes2.dex */
public final class C36531hv {
    public boolean A00;
    public final C273418w A01 = C273518x.A00(68262);
    public final AtomicInteger A02 = new AtomicInteger(0);

    public static final boolean A00(C36531hv c36531hv) {
        C0M4 c0m4 = c36531hv.A01.A00;
        return ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).Ac4(72340009616871286L) || C18N.A1X(C31991Xn.A00(c0m4), 72340009616936823L);
    }

    @NeverInline
    public final void A01(FbUserSession fbUserSession) {
        boolean zA03 = ((C31991Xn) this.A01.A00.get()).A03(fbUserSession);
        this.A00 = zA03;
        this.A02.set(A00(this) ? 0 : zA03 ? 2 : 0);
    }
}
