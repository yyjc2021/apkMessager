package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.2Tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC52392Tx {
    public static final boolean A00(ThreadSummary threadSummary) {
        return threadSummary.A0i.A06 == C2M9.A08 && threadSummary.A1K.contains(EnumC22728AqY.A04);
    }

    public static final boolean A01(ThreadSummary threadSummary) {
        return ThreadKey.A0a(threadSummary.A0i) && threadSummary.A1K.contains(EnumC22728AqY.A05);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(ThreadSummary threadSummary) {
        int iIntValue;
        ThreadKey threadKey;
        Integer num;
        if (threadSummary == null || (num = threadSummary.A1T) == null) {
            iIntValue = 0;
            if (threadSummary == null) {
                threadKey = null;
            }
            if (ThreadKey.A0a(threadKey)) {
                return false;
            }
            return iIntValue == C2TG.A05.takedownState || iIntValue == C2TG.A03.takedownState;
        }
        iIntValue = num.intValue();
        threadKey = threadSummary.A0i;
        if (ThreadKey.A0a(threadKey)) {
        }
    }

    public static final boolean A03(ThreadSummary threadSummary) {
        return ThreadKey.A0a(threadSummary.A0i) && threadSummary.A2W;
    }
}
