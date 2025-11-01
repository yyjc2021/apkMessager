package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6o0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143936o0 implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C143936o0(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A01 = threadKey;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        long j;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315602050754444L)) {
            return true;
        }
        ThreadKey threadKey = this.A01;
        if (threadKey.A15()) {
            j = 36322156170594912L;
        } else {
            if (!threadKey.A1S()) {
                return true;
            }
            j = 36322156170660449L;
        }
        return !r3.Ac4(j);
    }
}
