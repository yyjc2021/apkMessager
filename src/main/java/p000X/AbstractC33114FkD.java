package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FkD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33114FkD {
    public static final int A00(ThreadSummary threadSummary) {
        ImmutableList immutableList = threadSummary.A1B;
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                if (C2NN.A03(ECH.A0O(c4ggA0e))) {
                    return 0;
                }
            }
        }
        return 1;
    }
}
