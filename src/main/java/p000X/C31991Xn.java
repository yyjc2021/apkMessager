package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1Xn */
/* loaded from: classes2.dex */
public final class C31991Xn {
    public final C273418w A01 = C273518x.A00(83206);
    public final C273418w A00 = C273318u.A00(68418);
    public final C273418w A02 = C273518x.A00(98436);
    public final C273418w A03 = C273518x.A00(131089);

    @NeverInline
    public static C4A5 A00(C0M4 c0m4) {
        return A01((C31991Xn) c0m4.get());
    }

    public static final C4A5 A01(C31991Xn c31991Xn) {
        return (C4A5) c31991Xn.A03.A00.get();
    }

    public final boolean A02() {
        return ((MobileConfigUnsafeContext) A01(this)).Ac4(72340009619033980L);
    }

    public final boolean A03(FbUserSession fbUserSession) {
        if (!((C31951Xi) this.A01.A00.get()).A07()) {
            return ((MobileConfigUnsafeContext) A01(this)).Ac4(72340009613070182L);
        }
        this.A00.A00.get();
        if (C35791gc.A04(fbUserSession)) {
            return true;
        }
        return C18N.A1V(C1DO.A0A, ((C36251hR) C273418w.A0D(this.A02)).A00, 36322959329152555L);
    }
}
