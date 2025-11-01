package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.3j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC77633j9 {
    public static final boolean A00(ThreadSummary threadSummary) {
        C02M.A05("isUserTypingIndicatorDisabled", -363066016);
        boolean z = false;
        if (threadSummary != null) {
            try {
                Integer num = threadSummary.A1Q;
                if (num != null) {
                    if (num.intValue() == 1) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                C02M.A00(2049484268);
                throw th;
            }
        }
        C02M.A00(1467112699);
        return z;
    }
}
