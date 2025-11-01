package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.72p */
/* loaded from: classes4.dex */
public final class C1514072p {
    public static final int A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxU(C1DO.A0A, 72620896178864348L);
    }

    public final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        C4A5 c4a5A03;
        long j;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        if (threadKey.A15()) {
            c4a5A03 = C1CO.A03();
            j = 72339421202023706L;
        } else if (threadKey.A16()) {
            c4a5A03 = C1CO.A03();
            j = 72339421202875680L;
        } else {
            if (!threadKey.A1T()) {
                return false;
            }
            c4a5A03 = C1CO.A03();
            j = 72339421202613534L;
        }
        return ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
    }
}
