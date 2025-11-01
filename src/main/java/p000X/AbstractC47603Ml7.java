package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.Ml7, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47603Ml7 {
    public static final Map A00;
    public static final Map A01;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A00 = mapA0w;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        A01 = mapA0w2;
        Integer numA0r = AbstractC22354AkF.A0r();
        mapA0w.put(numA0r, "The Play Store app is either not installed or not the official version.");
        mapA0w.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        mapA0w.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        mapA0w2.put(numA0r, "PLAY_STORE_NOT_FOUND");
        mapA0w2.put(-2, "INVALID_REQUEST");
        mapA0w2.put(-100, "INTERNAL_ERROR");
    }
}
