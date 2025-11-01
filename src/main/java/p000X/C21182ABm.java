package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.ABm */
/* loaded from: classes5.dex */
public final class C21182ABm implements U9V {

    /* renamed from: $t */
    public final int f759$t;
    public final Object A00;

    public C21182ABm(Object obj, int i) {
        this.f759$t = i;
        this.A00 = obj;
    }

    @Override // p000X.U9V
    public void C4z() {
        if (this.f759$t != 0) {
            ((AbstractC62992t9) this.A00).set(null);
        }
    }

    @Override // p000X.U9V
    public synchronized void CXr(ThreadSummary threadSummary) {
        if (this.f759$t != 0) {
            ((AbstractC62992t9) this.A00).set(threadSummary);
            return;
        }
        synchronized (this) {
            C5OD c5od = (C5OD) this.A00;
            AnonymousClass289 anonymousClass289 = C5OD.A0I;
            if (!c5od.A0F) {
                C141486je c141486je = (C141486je) C273418w.A0D(c5od.A09);
                ThreadKey threadKey = threadSummary.A0i;
                long j = threadKey.A04;
                FbUserSession fbUserSession = c5od.A00;
                c5od.A0C = c141486je.A01(fbUserSession, j);
                C141526ji c141526jiA01 = ((C141506jg) C273418w.A0D(c5od.A05)).A01(fbUserSession, j);
                c5od.A0B = c141526jiA01;
                c141526jiA01.A04();
                c5od.A0F = true;
                C82h c82hA05 = ((C82g) C273418w.A0D(c5od.A04)).A05(threadSummary);
                synchronized (c5od) {
                    try {
                        if (!c5od.A0G || !ThreadKey.A0q(threadKey) || threadKey.A1W() || C5OD.A01(c5od, threadKey)) {
                            C141496jf c141496jf = c5od.A0C;
                            if (c141496jf != null) {
                                c141496jf.A03(C0RG.A00);
                            }
                            C141526ji c141526ji = c5od.A0B;
                            if (c141526ji != null) {
                                c141526ji.A03();
                            }
                        } else {
                            synchronized (c5od) {
                                try {
                                    C5OD.A00(c5od);
                                    C22383Akj c22383Akj = new C22383Akj(30, threadSummary, c5od);
                                    C190288xi c190288xi = (C190288xi) C273418w.A0D(c5od.A07);
                                    c190288xi.A00 = c22383Akj;
                                    ((C476427v) C273418w.A0D(c190288xi.A01)).A01(c190288xi);
                                } finally {
                                }
                            }
                            if (c82hA05 != null) {
                                C82g.A03((C82g) C273418w.A0D(c5od.A04), c82hA05, true);
                            } else {
                                C141496jf c141496jf2 = c5od.A0C;
                                if (c141496jf2 != null) {
                                    c141496jf2.A03(C0RG.A00);
                                }
                                C141526ji c141526ji2 = c5od.A0B;
                                if (c141526ji2 != null) {
                                    c141526ji2.A03();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }
}
