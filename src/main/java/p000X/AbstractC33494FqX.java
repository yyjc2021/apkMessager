package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.FqX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33494FqX {
    @NeverInline
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "ZERO_BALANCE";
            case 2:
                return "PAID_BALANCE";
            default:
                return "OFF";
        }
    }
}
