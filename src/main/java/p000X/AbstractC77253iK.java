package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.3iK */
/* loaded from: classes3.dex */
public abstract class AbstractC77253iK {
    public static final EnumC77263iL A00(ThreadKey threadKey) {
        if (threadKey != null) {
            if (threadKey.A1W()) {
                return EnumC77263iL.A0I;
            }
            if (ThreadKey.A0q(threadKey)) {
                return EnumC77263iL.A0G;
            }
            if (threadKey.A1G()) {
                return EnumC77263iL.A04;
            }
            if (threadKey.A1L()) {
                return EnumC77263iL.A0C;
            }
            if (threadKey.A1P()) {
                return EnumC77263iL.A0E;
            }
            if (threadKey.A1U()) {
                return EnumC77263iL.A0J;
            }
            if (threadKey.A1Q()) {
                return EnumC77263iL.A0F;
            }
            if (threadKey.A06 == C2M9.A0O) {
                return EnumC77263iL.A0H;
            }
            if (threadKey.A12()) {
                return EnumC77263iL.A03;
            }
            if (threadKey.A11()) {
                return EnumC77263iL.A02;
            }
            if (threadKey.A13()) {
                return EnumC77263iL.A01;
            }
            if (threadKey.A14()) {
                return EnumC77263iL.A0D;
            }
            if (threadKey.A17()) {
                return EnumC77263iL.A07;
            }
        }
        return EnumC77263iL.A0L;
    }
}
