package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.9kR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203249kR {
    public static final EnumC77263iL A00(ThreadKey threadKey) {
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
                case 18:
                    return EnumC77263iL.A0A;
                case 19:
                    return EnumC77263iL.A09;
                case 21:
                    return EnumC77263iL.A01;
                case 23:
                    return EnumC77263iL.A0E;
                case 24:
                    return EnumC77263iL.A0D;
                case 25:
                    return EnumC77263iL.A04;
            }
        }
        return EnumC77263iL.A0L;
    }
}
