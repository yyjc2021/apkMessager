package p000X;

import com.facebookpay.offsite.models.message.OffsiteDistanceUnit$Companion;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class QCP {
    public static final Map A00;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A00 = mapA0w;
        mapA0w.put(OffsiteDistanceUnit$Companion.MILES, Double.valueOf(3960.0d));
        mapA0w.put("nauticalmiles", Double.valueOf(3441.145d));
        mapA0w.put("degrees", Double.valueOf(57.2957795d));
        mapA0w.put("radians", Double.valueOf(1.0d));
        mapA0w.put("inches", Double.valueOf(2.509056E8d));
        mapA0w.put("yards", Double.valueOf(6969600.0d));
        Double dValueOf = Double.valueOf(6373000.0d);
        mapA0w.put("meters", dValueOf);
        Double dValueOf2 = Double.valueOf(6.373E8d);
        mapA0w.put("centimeters", dValueOf2);
        Double dValueOf3 = Double.valueOf(6373.0d);
        mapA0w.put(OffsiteDistanceUnit$Companion.KILOMETERS, dValueOf3);
        mapA0w.put("feet", Double.valueOf(2.090879265E7d));
        mapA0w.put("centimetres", dValueOf2);
        mapA0w.put("metres", dValueOf);
        mapA0w.put("kilometres", dValueOf3);
    }
}
