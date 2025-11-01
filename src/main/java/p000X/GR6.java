package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GR6 {
    public static final EnumC32520FNw A00(ThreadKey threadKey) {
        return (threadKey == null || !threadKey.A17()) ? EnumC32520FNw.DEFAULT : EnumC32520FNw.CMSG;
    }

    public static final EnumC32520FNw A01(ThreadSummary threadSummary) {
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey.A1L()) {
                ImmutableList immutableList = threadSummary.A1B;
                C24750yX.A0C(immutableList);
                if (FiU.A00(immutableList)) {
                    return EnumC32520FNw.GXAC;
                }
            }
            if (ThreadKey.A0a(threadKey)) {
                return EnumC32520FNw.CMSG;
            }
        }
        return EnumC32520FNw.DEFAULT;
    }

    public static Long A02(ThreadKey threadKey, GSU gsu) {
        GSU.A04(gsu);
        return Long.valueOf(A00(threadKey).mValue);
    }
}
