package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes10.dex */
public abstract class QAQ {
    @NeverInline
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "CENTER";
            case 2:
                return "END";
            case 3:
                return "NONE";
            default:
                return "START";
        }
    }
}
