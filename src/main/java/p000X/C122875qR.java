package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5qR */
/* loaded from: classes4.dex */
public final class C122875qR {
    public final FbUserSession A00;
    public volatile long A04;
    public volatile boolean A05;
    public final C273418w A02 = C273318u.A00(83290);
    public final C273418w A03 = C273518x.A00(66086);
    public final C273418w A01 = AbstractC93734aB.A0d();

    public C122875qR(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    public final boolean A00() {
        C0M4 c0m4 = this.A03.A00;
        c0m4.get();
        if (this.A04 + TimeUnit.MINUTES.toMillis(((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622919109379270L)) < ((InterfaceC17960lN) this.A01.A00.get()).now()) {
            return false;
        }
        boolean z = this.A05;
        C118565i9 c118565i9 = (C118565i9) this.A02.A00.get();
        FbUserSession fbUserSession = this.A00;
        if (z != c118565i9.A00(fbUserSession)) {
            return false;
        }
        if (!((C41321rL) c0m4.get()).A04()) {
            return true;
        }
        GL1 gl1 = (GL1) AbstractC29061Hl.A06(fbUserSession, 99458);
        long j = this.A04;
        boolean zA01 = GL1.A01(gl1);
        if (C273418w.A0B(gl1.A02).AxM(C1DM.A4V, -1L) > j || zA01) {
            return false;
        }
        return C273418w.A0B(((C33904Fxt) C273418w.A0D(gl1.A04)).A00).AxM(C1DM.A4U, -1L) <= this.A04 && !GL1.A01(gl1);
    }
}
