package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Fom, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33393Fom {
    public static final long A00(ThreadSummary threadSummary) {
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (!threadKeyA0b.A15()) {
            return threadKeyA0b.A0x();
        }
        Long l = threadSummary.A1Y;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }
}
