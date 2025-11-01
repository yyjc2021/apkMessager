package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.2Xu */
/* loaded from: classes2.dex */
public final class C52952Xu {
    public static final boolean A00(ThreadSummary threadSummary) {
        C2MT c2mt = C2MT.A04;
        if (threadSummary == null || c2mt != threadSummary.BJ7()) {
            return threadSummary != null && C2MT.A05 == threadSummary.BJ7();
        }
        return true;
    }
}
