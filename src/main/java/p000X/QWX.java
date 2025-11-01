package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class QWX {
    public static final Map A02;
    public static final Map A03;
    public final C273418w A00 = C273518x.A00(65824);
    public final C273418w A01 = C273518x.A00(65950);

    static {
        Integer numA0s = AbstractC22354AkF.A0s();
        Integer numA0m = AbstractC36436HSr.A0m();
        Integer numA11 = AbstractC165607oQ.A11();
        A03 = C05A.A0D(C18N.A17("wifi", numA0m), C18N.A17("mobile", numA0s), C18N.A17("bluetooth tethering", numA11));
        A02 = C05A.A0D(C18N.A17("lte", numA0m), C18N.A17("hspa+", numA0s), C18N.A17("nr", numA11), C18N.A17("hspa", 4), C18N.A17("edge", 5), C18N.A17("umts", 6), C18O.A0y("hsupa", 7));
    }
}
