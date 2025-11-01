package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.MeO, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47215MeO {
    public static final boolean A00(ThreadSummary threadSummary) {
        ThreadKey threadKey;
        return threadSummary != null && (threadKey = threadSummary.A0i) != null && threadKey.A11() && ((C113355Tl) C271918d.A00(100163).get()).A09(threadSummary);
    }
}
