package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.3Dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68903Dn {
    public static final int A00(ThreadSummary threadSummary) {
        long j = threadSummary.A0J;
        if (j > 0 && j > threadSummary.A0K) {
            return 1;
        }
        if (threadSummary.A0K <= 0) {
            return 0;
        }
        String strB6Y = threadSummary.B6Y();
        int iHashCode = strB6Y.hashCode();
        return iHashCode != -790381913 ? iHashCode != -706419847 ? (iHashCode == 64208429 && strB6Y.equals("CLEAR")) ? 2 : 0 : strB6Y.equals(ECE.A00(43)) ? 3 : 0 : !strB6Y.equals("REVEALABLE") ? 0 : 2;
    }
}
