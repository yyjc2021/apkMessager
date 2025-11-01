package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6kF */
/* loaded from: classes4.dex */
public final class C141816kF {
    public final C273418w A00 = C273518x.A00(67365);

    public static final int A00(FbUserSession fbUserSession) {
        return (int) C18N.A0A(C1DO.A0A, C1CO.A0A(fbUserSession), 36598958222873318L);
    }

    public static final int A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        boolean z = false;
        if (threadKey != null && !threadKey.A1T()) {
            z = true;
        }
        return (int) C18N.A0A(C1DO.A0A, C1CO.A08(), z ? 36598958223921895L : 36598958222807781L);
    }

    public static final boolean A02() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36317483247940185L);
    }

    public final boolean A03() {
        return ((C34331dm) C273418w.A0D(this.A00)).A03(C1BN.A02(), 15) && C18N.A1X(C1CO.A08(), 36320043046289333L);
    }

    public final boolean A04(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        return threadKey.A15() && ((C34331dm) C273418w.A0D(this.A00)).A03(C1BN.A02(), 15) && C18N.A1X(C1CO.A08(), 36317483247088211L);
    }
}
