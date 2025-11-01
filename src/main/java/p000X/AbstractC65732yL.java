package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2yL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC65732yL {
    @NeverInline
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "prefetch data ready";
            case 1:
                return "cached data ready";
            case 2:
                return "selected threads changed";
            case 3:
                return "MSYS db change";
            default:
                return "on subscribe";
        }
    }
}
