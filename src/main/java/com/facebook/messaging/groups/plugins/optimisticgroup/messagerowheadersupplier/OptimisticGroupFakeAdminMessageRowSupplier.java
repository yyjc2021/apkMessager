package com.facebook.messaging.groups.plugins.optimisticgroup.messagerowheadersupplier;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC93734aB;
import p000X.C0CV;
import p000X.C181248fy;
import p000X.C197429Rq;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2U3;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class OptimisticGroupFakeAdminMessageRowSupplier {
    public final C273418w A00 = C273518x.A00(66813);

    @NeverInline
    public OptimisticGroupFakeAdminMessageRowSupplier() {
    }

    public final ImmutableList A00(C181248fy c181248fy) {
        C24750yX.A0G(c181248fy, 0);
        C273418w.A0G(this.A00);
        ThreadSummary threadSummary = c181248fy.A03;
        C24750yX.A0G(threadSummary, 0);
        C2U3 c2u3B3R = threadSummary.B3R();
        if (c2u3B3R == C2U3.A05) {
            c2u3B3R = C2U3.A04;
        } else {
            C24750yX.A0C(c2u3B3R);
        }
        C24750yX.A0G(c2u3B3R, 1);
        C197429Rq c197429Rq = new C197429Rq();
        c197429Rq.A01 = c2u3B3R;
        c197429Rq.A00 = C0CV.A00(C197429Rq.class, c2u3B3R);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC93734aB.A0y(c197429Rq);
    }
}
