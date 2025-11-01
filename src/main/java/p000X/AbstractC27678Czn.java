package p000X;

import java.util.Map;

/* renamed from: X.Czn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27678Czn {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "ACTIVE_VOICE";
            case 2:
                return "ACTIVE_TEXT";
            default:
                return "PREVIEW";
        }
    }

    public static Map A01(Integer num) {
        return C03S.A01(new C03R("state", A00(num)));
    }
}
