package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.TeU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58889TeU implements InterfaceC162087iA {
    public U8K A00;
    public final C273418w A03 = AbstractC165607oQ.A0J();
    public final C273418w A01 = C273518x.A00(16406);
    public final C273418w A02 = C273518x.A00(163984);

    public final synchronized void A00(FbUserSession fbUserSession, long j) {
        boolean z;
        boolean z2;
        AnonymousClass511 anonymousClass511 = (AnonymousClass511) C273418w.A0D(this.A02);
        synchronized (anonymousClass511) {
            long j2 = anonymousClass511.A00;
            z = false;
            if (j2 != -1) {
                z2 = false;
                if (j < j2) {
                }
                anonymousClass511.A00 = j;
                anonymousClass511.A02 = AnonymousClass001.A1N((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1)));
                if (anonymousClass511.A02 && z2) {
                    z = true;
                }
            }
            z2 = true;
            anonymousClass511.A00 = j;
            anonymousClass511.A02 = AnonymousClass001.A1N((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1)));
            if (anonymousClass511.A02) {
                z = true;
            }
        }
        if (z) {
            ((AnonymousClass469) C273418w.A0D(this.A01)).execute(new RunnableC59671Tv1(fbUserSession, this));
        }
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        C24750yX.A0C(fbUserSessionA00);
        if (this.A00 != null) {
            A00(fbUserSessionA00, -1L);
            C273418w.A0E(this.A03).execute(new RunnableC59603Tti(this.A00));
        }
        return true;
    }
}
