package com.facebook.messaging.capability.thread.plugins.core.threaddetailigusername;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2NN;
import p000X.C34441dx;
import p000X.C4GG;
import p000X.ECH;

/* loaded from: classes7.dex */
public abstract class ThreadDetailsInstagramUserNameCapabilityComputation {
    public static final void A00(ThreadSummary threadSummary, C34441dx c34441dx) {
        C24750yX.A0I(threadSummary, c34441dx);
        if (ThreadKey.A0q(threadSummary.A0i)) {
            C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
            while (c4ggA0e.hasNext()) {
                if (C2NN.A03(ECH.A0O(c4ggA0e))) {
                    c34441dx.A00(50);
                    return;
                }
            }
        }
    }
}
