package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1yn */
/* loaded from: classes2.dex */
public final class C45261yn {
    public final FbUserSession A00;

    public C45261yn(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public Integer A00() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602527342401814L) == 3 ? C0RG.A01 : C0RG.A00;
    }
}
