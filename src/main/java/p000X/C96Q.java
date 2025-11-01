package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.96Q */
/* loaded from: classes5.dex */
public final class C96Q {
    public final double A00;
    public final boolean A01;
    public final boolean A02;
    public final FbUserSession A03;

    public C96Q(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A01 = C18N.A1X(C1CO.A08(), 36322418163272549L);
        this.A00 = ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37166843093451467L);
        this.A02 = C18N.A1X(C1CO.A08(), 36322418163403622L);
    }
}
