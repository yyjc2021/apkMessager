package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.98b */
/* loaded from: classes5.dex */
public final class C1928798b {
    public static final boolean A00(FbUserSession fbUserSession, long j) {
        C1928898c c1928898c = (C1928898c) C1C7.A05(fbUserSession, 66833);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66475);
        if (C1928898c.A00(c1928898c, C1928898c.A06) >= 3) {
            return false;
        }
        if (j - C273418w.A0B(c1928898c.A03).AxM(C28061Ce.A01.A03(C1928898c.A0C, ((FbUserSessionImpl) c1928898c.A00).A00), 0L) < C1928898c.A05) {
            return false;
        }
        C0M4 c0m4 = c273418wA02.A00;
        if (!((C8I7) c0m4.get()).A05) {
            return false;
        }
        C8I7 c8i7 = (C8I7) c0m4.get();
        Integer numA00 = C8I7.A00(c8i7);
        c8i7.A04 = numA00;
        return numA00 != C0RG.A0N;
    }
}
