package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.2Oc */
/* loaded from: classes2.dex */
public final class C51152Oc {
    public static final boolean A00(ThreadSummary threadSummary) {
        if (threadSummary == null) {
            return false;
        }
        ThreadKey threadKey = threadSummary.A0i;
        return (threadKey.A1L() || threadKey.A1P() || ThreadKey.A0a(threadKey) || ThreadKey.A0b(threadKey) || threadKey.A11()) && C5XY.A02 == threadSummary.Aqk().A00();
    }
}
