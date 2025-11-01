package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7UE, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UE {
    public static final long A00(ThreadKey threadKey) {
        if (threadKey.A1W()) {
            return 12L;
        }
        if (ThreadKey.A0q(threadKey)) {
            return 1L;
        }
        if (threadKey.A1G()) {
            return 203L;
        }
        if (threadKey.A1L()) {
            return 2L;
        }
        if (threadKey.A1P()) {
            return 5L;
        }
        if (threadKey.A1U()) {
            return 8L;
        }
        if (threadKey.A1Q()) {
            return 4L;
        }
        if (threadKey.A06 == C2M9.A0O) {
            return 3L;
        }
        if (threadKey.A12()) {
            return -1L;
        }
        if (threadKey.A11()) {
            return -2L;
        }
        if (threadKey.A13()) {
            return 201L;
        }
        if (threadKey.A14()) {
            return 202L;
        }
        return threadKey.A17() ? 18L : 0L;
    }
}
