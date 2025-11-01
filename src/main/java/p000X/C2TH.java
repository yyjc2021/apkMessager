package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2TH */
/* loaded from: classes2.dex */
public abstract class C2TH {
    public static final int A00(FKV fkv, boolean z) {
        int iOrdinal = fkv.ordinal();
        return z ? iOrdinal == 0 ? 154 : 152 : iOrdinal == 1 ? 153 : 155;
    }

    public static final EnumC681438q A01(ThreadSummary threadSummary) {
        if (A04(threadSummary)) {
            if ((threadSummary != null ? threadSummary.A0U : null) == EnumC52332Tp.A08) {
                return EnumC681438q.A03;
            }
            if (A07(threadSummary)) {
                return EnumC681438q.A02;
            }
            if (A05(threadSummary)) {
                return EnumC681438q.A04;
            }
        }
        return EnumC681438q.A05;
    }

    public static final boolean A02(EnumC52332Tp enumC52332Tp, ThreadKey threadKey, Integer num) {
        if (!ThreadKey.A0l(threadKey)) {
            if (!ThreadKey.A0m(threadKey)) {
                return false;
            }
            if (enumC52332Tp == null) {
                return C24750yX.areEqual(num, AbstractC52322To.A00(C2TI.A0D)) || C24750yX.areEqual(num, AbstractC52322To.A00(C2TI.A0E));
            }
            if (enumC52332Tp != EnumC52332Tp.A07) {
                return false;
            }
        }
        return true;
    }

    public static final boolean A03(EnumC52332Tp enumC52332Tp, ThreadKey threadKey, Integer num) {
        if (threadKey.A06 == C2M9.A0S) {
            return true;
        }
        if (ThreadKey.A0m(threadKey)) {
            return enumC52332Tp != null ? enumC52332Tp == EnumC52332Tp.A08 || enumC52332Tp == EnumC52332Tp.A09 : C24750yX.areEqual(num, AbstractC52322To.A00(C2TI.A0F)) || C24750yX.areEqual(num, AbstractC52322To.A00(C2TI.A0H));
        }
        return false;
    }

    public static final boolean A04(ThreadSummary threadSummary) {
        return A08(threadSummary) || A07(threadSummary) || A05(threadSummary);
    }

    public static final boolean A05(ThreadSummary threadSummary) {
        ThreadKey threadKey;
        if (threadSummary != null) {
            threadKey = threadSummary.A0i;
            if (threadKey != null && threadKey.A06 == C2M9.A0S) {
                return true;
            }
        } else {
            threadKey = null;
        }
        if (ThreadKey.A0m(threadKey)) {
            return (threadSummary != null ? threadSummary.A0U : null) == EnumC52332Tp.A09;
        }
        return false;
    }

    public static final boolean A06(ThreadSummary threadSummary) {
        return A07(threadSummary) && threadSummary != null && threadSummary.A2W;
    }

    public static final boolean A07(ThreadSummary threadSummary) {
        ThreadKey threadKey;
        if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
            return false;
        }
        EnumC52332Tp enumC52332Tp = threadSummary.A0U;
        MsysThreadTypeMetadata msysThreadTypeMetadata = (MsysThreadTypeMetadata) threadSummary.B06().A00(MsysThreadTypeMetadata.A01);
        return A02(enumC52332Tp, threadKey, msysThreadTypeMetadata != null ? Integer.valueOf(msysThreadTypeMetadata.A00) : null);
    }

    public static final boolean A08(ThreadSummary threadSummary) {
        ThreadKey threadKey;
        if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
            return false;
        }
        EnumC52332Tp enumC52332Tp = threadSummary.A0U;
        MsysThreadTypeMetadata msysThreadTypeMetadata = (MsysThreadTypeMetadata) threadSummary.B06().A00(MsysThreadTypeMetadata.A01);
        return A03(enumC52332Tp, threadKey, msysThreadTypeMetadata != null ? Integer.valueOf(msysThreadTypeMetadata.A00) : null);
    }

    public static final boolean A09(ThreadSummary threadSummary) {
        return A07(threadSummary) && (threadSummary == null || !threadSummary.A2W);
    }

    public static final boolean A0A(ThreadSummary threadSummary) {
        Capabilities capabilities;
        return (threadSummary == null || (capabilities = threadSummary.A13) == null || !capabilities.A00(223)) ? false : true;
    }

    public static final boolean A0B(ThreadSummary threadSummary) {
        Capabilities capabilities;
        if (!A07(threadSummary) || threadSummary == null || (capabilities = threadSummary.A13) == null || !capabilities.A00(152)) {
            return false;
        }
        if (A0A(threadSummary)) {
            return true;
        }
        return C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990787885912L);
    }

    public static final boolean A0C(ThreadSummary threadSummary) {
        return (threadSummary == null || !A04(threadSummary) || threadSummary.A2W) ? false : true;
    }

    @NeverInline
    public static final boolean A0D(ThreadSummary threadSummary) {
        return threadSummary != null && A07(threadSummary) && threadSummary.Adv() == C2MO.A03;
    }
}
