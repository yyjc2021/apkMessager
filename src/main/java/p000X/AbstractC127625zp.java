package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC127625zp {
    public static final ThreadsCollection A00(ThreadsCollection threadsCollection, ThreadsCollection threadsCollection2) {
        boolean zA0U = C24750yX.A0U(threadsCollection, threadsCollection2);
        ImmutableList immutableList = threadsCollection.A01;
        if (!immutableList.isEmpty() || !threadsCollection2.A01.isEmpty()) {
            if (immutableList.isEmpty()) {
                return threadsCollection2;
            }
            ImmutableList immutableList2 = threadsCollection2.A01;
            if (!immutableList2.isEmpty()) {
                C0SN c0sn = new C0SN(zA0U ? 1 : 0);
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    ThreadSummary threadSummary = (ThreadSummary) c4ggA0e.next();
                    builder.add((Object) threadSummary);
                    ThreadKey threadKey = threadSummary.A0i;
                    C24750yX.A0C(threadKey);
                    c0sn.add(threadKey);
                }
                C4GG c4ggA0e2 = C18N.A0e(immutableList2);
                while (c4ggA0e2.hasNext()) {
                    ThreadSummary threadSummary2 = (ThreadSummary) c4ggA0e2.next();
                    if (!c0sn.contains(threadSummary2.A0i)) {
                        builder.add((Object) threadSummary2);
                    }
                }
                return new ThreadsCollection(C1C4.A01(builder), threadsCollection2.A02);
            }
        }
        return threadsCollection;
    }
}
