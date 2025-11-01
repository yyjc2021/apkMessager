package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.QDr */
/* loaded from: classes10.dex */
public abstract class AbstractC53359QDr {
    public static final Map A00;
    public static final Map A01;
    public static final Map A02;
    public static final Map A03;
    public static final Map A04;
    public static final Map A05;
    public static final Map A06;
    public static final Map A07;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A03 = mapA0w;
        A04 = AnonymousClass001.A0w();
        Integer numA0m = AbstractC36436HSr.A0m();
        mapA0w.put(numA0m, PeZ.A02);
        Integer numA0s = AbstractC22354AkF.A0s();
        mapA0w.put(numA0s, PeZ.A06);
        mapA0w.put(5, PeZ.A05);
        mapA0w.put(4, PeZ.A03);
        Integer numA11 = AbstractC165607oQ.A11();
        mapA0w.put(numA11, PeZ.A04);
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            AbstractC50864Ofz.A1W(AnonymousClass001.A13(itA10), A04);
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        A01 = mapA0w2;
        A02 = AnonymousClass001.A0w();
        Integer numA10 = AbstractC93734aB.A10();
        mapA0w2.put(numA10, PeY.A03);
        mapA0w2.put(numA0s, PeY.A02);
        mapA0w2.put(numA0m, PeY.A04);
        mapA0w2.put(numA11, PeY.A06);
        Iterator itA102 = AnonymousClass001.A10(mapA0w2);
        while (itA102.hasNext()) {
            AbstractC50864Ofz.A1W(AnonymousClass001.A13(itA102), A02);
        }
        HashMap mapA0w3 = AnonymousClass001.A0w();
        A07 = mapA0w3;
        A05 = AnonymousClass001.A0w();
        mapA0w3.put(numA10, EnumC52181Pem.OFF);
        mapA0w3.put(numA0m, EnumC52181Pem.AUTO);
        mapA0w3.put(numA0s, EnumC52181Pem.INCANDESCENT);
        mapA0w3.put(numA11, EnumC52181Pem.FLUORESCENT);
        mapA0w3.put(4, EnumC52181Pem.WARM_FLUORESCENT);
        mapA0w3.put(5, EnumC52181Pem.DAYLIGHT);
        mapA0w3.put(6, EnumC52181Pem.CLOUDY_DAYLIGHT);
        mapA0w3.put(7, EnumC52181Pem.TWILIGHT);
        mapA0w3.put(8, EnumC52181Pem.SHADE);
        Iterator itA103 = AnonymousClass001.A10(mapA0w3);
        while (itA103.hasNext()) {
            AbstractC50864Ofz.A1W(AnonymousClass001.A13(itA103), A05);
        }
        HashMap mapA0w4 = AnonymousClass001.A0w();
        A06 = mapA0w4;
        A00 = AnonymousClass001.A0w();
        mapA0w4.put(numA10, EnumC52168Pdy.OFF);
        mapA0w4.put(numA0m, EnumC52168Pdy.ANTIBANDING_MODE_50HZ);
        mapA0w4.put(numA0s, EnumC52168Pdy.ANTIBANDING_MODE_60HZ);
        mapA0w4.put(numA11, EnumC52168Pdy.AUTO);
        Iterator itA104 = AnonymousClass001.A10(mapA0w4);
        while (itA104.hasNext()) {
            AbstractC50864Ofz.A1W(AnonymousClass001.A13(itA104), A00);
        }
    }
}
