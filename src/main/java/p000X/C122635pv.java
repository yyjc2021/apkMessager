package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5pv */
/* loaded from: classes4.dex */
public final class C122635pv {
    public static final C28051Cd A02 = new C28051Cd("has_pending_threads");
    public FbUserSession A00;
    public C273418w A01;

    public final boolean A00() {
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341517146070002L) || C18N.A1X(C1CO.A08(), 36326622936194224L)) {
            return false;
        }
        return !C273418w.A0B(this.A01).Ac7(A02, true);
    }
}
