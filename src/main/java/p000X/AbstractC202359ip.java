package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.9ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202359ip {
    public static final EnumC77263iL A00(ThreadKey threadKey, boolean z) {
        C2M9 c2m9;
        if (threadKey != null && (c2m9 = threadKey.A06) != null) {
            switch (c2m9.ordinal()) {
                case 0:
                    return EnumC77263iL.A0G;
                case 1:
                    return EnumC77263iL.A0C;
                case 3:
                    return EnumC77263iL.A0K;
                case 7:
                    return EnumC77263iL.A0J;
                case 8:
                    return EnumC77263iL.A0F;
                case 12:
                    if (z) {
                        return EnumC77263iL.A03;
                    }
                    break;
                case 13:
                    if (z) {
                        return EnumC77263iL.A02;
                    }
                    break;
                case 23:
                    return EnumC77263iL.A0E;
            }
        }
        return EnumC77263iL.A0L;
    }
}
