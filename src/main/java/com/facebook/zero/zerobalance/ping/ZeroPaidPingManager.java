package com.facebook.zero.zerobalance.ping;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C1BN;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C5F2;
import p000X.NLY;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class ZeroPaidPingManager {
    public NLY A00;

    public synchronized void A00(long j) {
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC93744aC.A0b(65552));
        NLY nly = this.A00;
        if (nly != null) {
            nly.A03();
        }
        FbInjector.A00();
        NLY nly2 = new NLY();
        nly2.A05 = C271818c.A00(115175);
        nly2.A06 = C271818c.A00(16676);
        nly2.A0A = false;
        Object obj = new Object();
        nly2.A07 = obj;
        nly2.A00 = 0;
        nly2.A08 = AnonymousClass001.A0t();
        nly2.A09 = AnonymousClass001.A0t();
        nly2.A03 = C271818c.A00(16900);
        nly2.A01 = j;
        nly2.A04 = C271918d.A00(16415);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = nly2;
        synchronized (obj) {
            ((C5F2) nly2.A05.get()).A02(nly2.A01, "paid_ping_run_started");
            NLY.A01(fbUserSessionA08, nly2);
        }
    }
}
