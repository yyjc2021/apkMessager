package com.facebook.messaging.groups.plugins.core.threadsettingsrow.showmemberrequests;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.requesttojoin.PendingJoinRequestsCountMetadata;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C08O;
import p000X.C113355Tl;
import p000X.C18N;
import p000X.C1CO;
import p000X.C273418w;
import p000X.C27618Cyj;
import p000X.C2Mz;
import p000X.C2N6;
import p000X.C33901cz;
import p000X.C35533Gtw;
import p000X.C46072LpZ;
import p000X.CY6;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.GCZ;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30127E9n;

/* loaded from: classes7.dex */
public final class ThreadSettingsShowMemberRequestsRow {
    public static final long A08 = AbstractC165607oQ.A06(new C08O(ThreadSettingsShowMemberRequestsRow.class));
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ThreadSummary A05;
    public InterfaceC30127E9n A06;
    public C33901cz A07;

    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C35533Gtw A00() {
        long j;
        GCZ gcz;
        ThreadKey threadKey;
        ThreadSummary threadSummary = this.A05;
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        C113355Tl c113355Tl = (C113355Tl) C273418w.A0D(this.A02);
        boolean z = true;
        ThreadKey threadKey2 = threadSummary.A0i;
        if ((threadKey2 == null || !threadKey2.A17() || threadSummary.Aqk().A05 != C2Mz.A02) && !c113355Tl.A06(threadSummary)) {
            z = false;
        }
        if (!z || (threadKey2.A17() && !((CY6) C273418w.A0D(this.A04)).A01(threadSummary))) {
            j = 0;
        } else {
            ThreadSummary threadSummary2 = this.A05;
            j = 0;
            if (threadSummary2 == null || (threadKey = threadSummary2.A0i) == null || !threadKey.A17()) {
                C46072LpZ c46072LpZ = (C46072LpZ) this.A07.A01(C46072LpZ.class);
                if (c46072LpZ != null) {
                    j = c46072LpZ.A00;
                }
            } else {
                C27618Cyj c27618Cyj = (C27618Cyj) C273418w.A0D(this.A03);
                FbUserSession fbUserSession = this.A01;
                if (!c27618Cyj.A01(fbUserSession, threadSummary2.A06)) {
                    AbstractC22360AkL.A1B(this.A03, fbUserSession);
                    if (C18N.A1X(C1CO.A08(), 36320489722954162L)) {
                        PendingJoinRequestsCountMetadata pendingJoinRequestsCountMetadata = (PendingJoinRequestsCountMetadata) threadSummary2.B06().A00(PendingJoinRequestsCountMetadata.A01);
                        if (pendingJoinRequestsCountMetadata != null) {
                            j = pendingJoinRequestsCountMetadata.A00;
                        }
                    }
                }
            }
        }
        GS9 gs9A00 = GS9.A00();
        Context context = this.A00;
        GS9.A01(context, gs9A00, 2132034471);
        gs9A00.A02 = FND.A1K;
        gs9A00.A00 = A08;
        gs9A00.A0D = context.getString(threadSummary.Aqk().A05 == C2Mz.A02 ? 2132034285 : 2132034284);
        if (j > 0) {
            String strValueOf = String.valueOf(j);
            C2N6.A07(strValueOf, "text");
            gcz = new GCZ(null, null, strValueOf);
        } else {
            gcz = null;
        }
        gs9A00.A06 = gcz;
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A3m, null, null);
        return C35533Gtw.A01(gs9A00, this, 49);
    }
}
