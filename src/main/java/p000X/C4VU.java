package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;
import java.math.BigDecimal;

/* renamed from: X.4VU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4VU {
    public static NumberFormatException A00(Exception exc, char[] cArr, int i, int i2) {
        Object[] objArrA1a;
        String str;
        String message = exc.getMessage();
        if (message == null) {
            message = "Not a valid number representation";
        }
        if (i2 <= 1000) {
            objArrA1a = new Object[]{AbstractC76803hP.A0J(cArr, i, i2)};
            str = "\"%s\"";
        } else {
            objArrA1a = C18O.A1a(AbstractC76803hP.A0J(cArr, i, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), i2);
            str = "\"%s\" (truncated to %d chars (from %d))";
        }
        return new NumberFormatException(String.format("Value %s can not be deserialized as `java.math.BigDecimal`, reason:  %s", String.format(str, objArrA1a), message));
    }

    @NeverInline
    public static BigDecimal A01(char[] cArr, int i, int i2) {
        try {
            return i2 < 500 ? new BigDecimal(cArr, i, i2) : C53953Qjl.A01(cArr, i, i2);
        } catch (ArithmeticException | NumberFormatException e) {
            throw A00(e, cArr, i, i2);
        }
    }
}
