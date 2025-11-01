package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;

/* renamed from: X.As9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC22815As9 implements Runnable {
    public static final String __redex_internal_original_name = "ProactiveWarningThreadViewBanner$fetchBannerData$1";
    public final /* synthetic */ ThreadSummary A00;
    public final /* synthetic */ LC1 A01;
    public final /* synthetic */ ProactiveWarningThreadViewBanner A02;

    public RunnableC22815As9(ThreadSummary threadSummary, LC1 lc1, ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner) {
        this.A02 = proactiveWarningThreadViewBanner;
        this.A00 = threadSummary;
        this.A01 = lc1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[Catch: all -> 0x00ae, TryCatch #1 {, blocks: (B:4:0x0015, B:6:0x0019, B:8:0x0023, B:11:0x003b, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:19:0x005e, B:22:0x007a, B:35:0x009b, B:36:0x009c, B:38:0x00a0, B:39:0x00a5, B:41:0x00a9, B:21:0x006b), top: B:49:0x0015, inners: #0 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        ThreadKey threadKeyA0b;
        C118945is c118945is;
        String strA0z;
        FbUserSession fbUserSession;
        ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A02;
        C0M4 c0m4 = proactiveWarningThreadViewBanner.A08.A00;
        C82g c82g = (C82g) c0m4.get();
        ThreadSummary threadSummary = this.A00;
        C82h c82hA05 = c82g.A05(threadSummary);
        LC1 lc1 = this.A01;
        synchronized (proactiveWarningThreadViewBanner) {
            if (proactiveWarningThreadViewBanner.A05) {
                if (threadSummary.A0H != 0) {
                    C273418w.A0G(proactiveWarningThreadViewBanner.A0D);
                    z = true;
                    if (!C18N.A1X(C1CO.A0A(proactiveWarningThreadViewBanner.A06), 36315060885136809L)) {
                    }
                    threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                    if (!z && !threadKeyA0b.A1X() && ThreadKey.A0q(threadKeyA0b)) {
                        c118945is = proactiveWarningThreadViewBanner.A0F;
                        strA0z = threadKeyA0b.A0z();
                        C24750yX.A0C(strA0z);
                        fbUserSession = proactiveWarningThreadViewBanner.A06;
                        if (!c118945is.A01(fbUserSession, strA0z, 0)) {
                            String strA0z2 = threadKeyA0b.A0z();
                            C24750yX.A0C(strA0z2);
                            if (!c118945is.A01(fbUserSession, strA0z2, 1)) {
                                ProactiveWarningThreadViewBanner.A00(proactiveWarningThreadViewBanner);
                                C23005AvJ c23005AvJ = new C23005AvJ(threadSummary, lc1, proactiveWarningThreadViewBanner);
                                proactiveWarningThreadViewBanner.A01 = c23005AvJ;
                                proactiveWarningThreadViewBanner.A07.A01(c23005AvJ);
                                proactiveWarningThreadViewBanner.A00 = c82hA05;
                                if (c82hA05 != null) {
                                    C82g.A03((C82g) c0m4.get(), c82hA05, true);
                                    return;
                                }
                                C141496jf c141496jf = proactiveWarningThreadViewBanner.A03;
                                if (c141496jf != null) {
                                    c141496jf.A03(C0RG.A00);
                                }
                                C141526ji c141526ji = proactiveWarningThreadViewBanner.A02;
                                if (c141526ji != null) {
                                    c141526ji.A03();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                z = false;
                threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                if (!z) {
                    c118945is = proactiveWarningThreadViewBanner.A0F;
                    strA0z = threadKeyA0b.A0z();
                    C24750yX.A0C(strA0z);
                    fbUserSession = proactiveWarningThreadViewBanner.A06;
                    if (!c118945is.A01(fbUserSession, strA0z, 0)) {
                    }
                }
            }
            C141496jf c141496jf2 = proactiveWarningThreadViewBanner.A03;
            if (c141496jf2 != null) {
                c141496jf2.A03(C0RG.A00);
            }
            C141526ji c141526ji2 = proactiveWarningThreadViewBanner.A02;
            if (c141526ji2 != null) {
                c141526ji2.A03();
            }
        }
    }
}
