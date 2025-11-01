package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.3EA */
/* loaded from: classes2.dex */
public abstract class C3EA {
    public static final MultiSelectBroadcastReceiver$BulkActionsConfig A00(ImmutableList immutableList, ImmutableSet immutableSet) {
        C24750yX.A0G(immutableList, 1);
        if (immutableSet.isEmpty()) {
            return new MultiSelectBroadcastReceiver$BulkActionsConfig(0, true, false, false, false, false, false);
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (c4ggA0e.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(c4ggA0e);
            ThreadKey threadKey = threadSummaryA0M.A0i;
            C24750yX.A0C(threadKey);
            if (immutableSet.contains(threadKey)) {
                if (ThreadKey.A0l(threadKey)) {
                    z2 = true;
                } else if (C2P5.A0C(threadSummaryA0M)) {
                    z3 = true;
                } else if (threadKey.A1K()) {
                    z4 = true;
                } else if (threadKey.A1R() || threadKey.A15() || threadKey.A16()) {
                    z = true;
                }
            }
        }
        boolean z5 = false;
        if (!immutableSet.isEmpty() && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
            Iterator<E> it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ThreadSummary threadSummaryA0M2 = C18N.A0M(it);
                Object obj = threadSummaryA0M2.A0i;
                C24750yX.A0C(obj);
                if (immutableSet.contains(obj) && C2P5.A0H(threadSummaryA0M2)) {
                    z5 = true;
                    break;
                }
            }
        }
        return new MultiSelectBroadcastReceiver$BulkActionsConfig(immutableSet.size(), true, z5, z, z2, z3, z4);
    }
}
