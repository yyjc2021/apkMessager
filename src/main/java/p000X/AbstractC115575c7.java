package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5c7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC115575c7 {
    @NeverInline
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "ONLY_CORE_ANALYTICS_EVENTS";
            case 2:
                return "ALL";
            default:
                return "NONE";
        }
    }
}
