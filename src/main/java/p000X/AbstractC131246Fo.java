package p000X;

/* renamed from: X.6Fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC131246Fo {
    public static Integer A00(String str) {
        if (str.equals("NONE")) {
            return C0RG.A00;
        }
        if (str.equals("SUPER_REACT")) {
            return C0RG.A01;
        }
        if (str.equals("FB_EMOJI")) {
            return C0RG.A0C;
        }
        if (str.equals("FB_NON_DEFAULT_EMOJI")) {
            return C0RG.A0N;
        }
        throw new IllegalArgumentException(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SUPER_REACT";
            case 2:
                return "FB_EMOJI";
            case 3:
                return "FB_NON_DEFAULT_EMOJI";
            default:
                return "NONE";
        }
    }
}
