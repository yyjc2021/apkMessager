package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3WM */
/* loaded from: classes2.dex */
public final class C3WM implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedLoggingOmnipickerDwellEndTrigger$getDwellRunnable$1";
    public final /* synthetic */ C82l A00;

    public C3WM(C82l c82l) {
        this.A00 = c82l;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0098  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ImmutableList immutableListM412of;
        C51b c51bA04;
        Long lValueOf;
        C82l c82l = this.A00;
        c82l.A07 = true;
        if (c82l.A01 == null || !c82l.A06) {
            return;
        }
        ThreadSummary threadSummary = c82l.A02;
        String strA00 = "";
        Long lValueOf2 = null;
        if (threadSummary != null) {
            C2BO c2bo = c82l.A03;
            immutableListM412of = c2bo != null ? c2bo.A05(threadSummary) : null;
        } else if (c82l.A05 != null) {
            FbUserSession fbUserSessionA03 = C1BN.A03();
            String str = c82l.A05;
            if (str == null) {
                str = "";
            }
            immutableListM412of = ImmutableList.m412of((Object) str, (Object) ((FbUserSessionImpl) fbUserSessionA03).A00);
        }
        C2BM c2bm = c82l.A01;
        if (c2bm != null) {
            C4SQ c4sq = C4SQ.A09;
            boolean z = c82l.A08;
            ThreadSummary threadSummary2 = c82l.A02;
            if (threadSummary2 == null) {
                if (c82l.A09) {
                    strA00 = AbstractC1721982k.A00(C0RG.A00);
                }
            } else if (c82l.A03 != null) {
                strA00 = C2BO.A00(threadSummary2.A0i);
            }
            if (immutableListM412of == null) {
                immutableListM412of = C18N.A0c();
            }
            C2BO c2bo2 = c82l.A03;
            if (c2bo2 == null || (c51bA04 = c2bo2.A04(c82l.A02)) == null) {
                c51bA04 = c82l.A04;
            }
            C1072752b c1072752b = (C1072752b) AbstractC29061Hl.A06(C1BN.A03(), 49244);
            boolean zA04 = c1072752b != null ? c1072752b.A04(c82l.A02) : false;
            ThreadSummary threadSummary3 = c82l.A02;
            if (threadSummary3 != null) {
                lValueOf = Long.valueOf(threadSummary3.A06);
                ThreadKey threadKey = threadSummary3.A0i;
                if (threadKey != null) {
                    lValueOf2 = Long.valueOf(threadKey.A04);
                }
            } else {
                lValueOf = null;
            }
            c2bm.A00(c51bA04, c4sq, immutableListM412of, lValueOf, lValueOf2, strA00, z, zA04);
        }
    }
}
