package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.FmQ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33250FmQ {
    public static final boolean A00(ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0g;
        Long lA12 = threadKey != null ? AbstractC165607oQ.A12(threadKey) : null;
        Long l = ThreadKey.A0A;
        if (C24750yX.areEqual(lA12, l)) {
            return true;
        }
        if (!C24750yX.areEqual(threadKey != null ? AbstractC165607oQ.A12(threadKey) : null, ThreadKey.A09)) {
            return false;
        }
        ThreadKey threadKey2 = threadSummary.A0h;
        return C24750yX.areEqual(threadKey2 != null ? AbstractC165607oQ.A12(threadKey2) : null, l);
    }
}
