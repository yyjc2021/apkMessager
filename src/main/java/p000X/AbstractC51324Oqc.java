package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.Oqc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51324Oqc {
    public static final Map A00;
    public static final Map A01;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        Integer numA10 = AbstractC93734aB.A10();
        mapA0w.put("auto", numA10);
        Integer numA0m = AbstractC36436HSr.A0m();
        mapA0w.put("yes", numA0m);
        Integer numA0s = AbstractC22354AkF.A0s();
        mapA0w.put("no", numA0s);
        mapA0w.put("no_hide_descendants", 4);
        A00 = Collections.unmodifiableMap(mapA0w);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.put("none", numA10);
        mapA0w2.put("polite", numA0m);
        mapA0w2.put("assertive", numA0s);
        A01 = Collections.unmodifiableMap(mapA0w2);
    }
}
