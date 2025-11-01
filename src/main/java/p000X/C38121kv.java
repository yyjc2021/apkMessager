package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.Serializable;
import java.util.ArrayList;

/* renamed from: X.1kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38121kv implements Serializable {
    public static final long serialVersionUID = 1;
    public final C38101kt _factory;

    public C38121kv(C38101kt c38101kt) {
        this._factory = c38101kt;
    }

    public static AbstractC38111ku A00(C74743bh c74743bh, C38121kv c38121kv, int i) {
        String strA0k;
        if (c74743bh.hasMoreTokens()) {
            String strNextToken = c74743bh.nextToken();
            try {
                Class clsA0F = c38121kv._factory.A0F(strNextToken);
                if (c74743bh.hasMoreTokens()) {
                    String strNextToken2 = c74743bh.nextToken();
                    if ("<".equals(strNextToken2)) {
                        int i2 = i - 1;
                        if (i2 >= 0) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            while (c74743bh.hasMoreTokens()) {
                                arrayListA0t.add(A00(c74743bh, c38121kv, i2));
                                if (!c74743bh.hasMoreTokens()) {
                                    break;
                                }
                                String strNextToken3 = c74743bh.nextToken();
                                if (">".equals(strNextToken3)) {
                                    C38131kw c38131kw = C38131kw.A00;
                                    return c38121kv._factory.A08(null, C38131kw.A02(clsA0F, arrayListA0t.isEmpty() ? C38131kw.A01 : (AbstractC38111ku[]) arrayListA0t.toArray(C38131kw.A01)), clsA0F);
                                }
                                if (!InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1.equals(strNextToken3)) {
                                    strA0k = AbstractC10760Rg.A0k("Unexpected token '", strNextToken3, "', expected ',' or '>')");
                                    break;
                                }
                            }
                            strA0k = "Unexpected end-of-string";
                        } else {
                            strA0k = "too deeply nested; exceeds maximum of 1000 nesting levels";
                        }
                    } else {
                        c74743bh.A02 = strNextToken2;
                    }
                }
                return c38121kv._factory.A08(null, C38131kw.A00, clsA0F);
            } catch (Exception e) {
                C38991mN.A0H(e);
                throw A01(c74743bh, AbstractC10760Rg.A0x("Cannot locate class '", strNextToken, "', problem: ", e.getMessage()));
            }
        }
        strA0k = "Unexpected end-of-string";
        throw A01(c74743bh, strA0k);
    }

    public static IllegalArgumentException A01(C74743bh c74743bh, String str) {
        return C18O.A0T("Failed to parse type %s (remaining: %s): %s", new Object[]{A02(c74743bh.A01), A02(c74743bh.A01.substring(c74743bh.A00)), str});
    }

    public static String A02(String str) {
        int length = str.length();
        return length <= 1000 ? AbstractC10760Rg.A0k("'", str, "'") : String.format("'%s...'[truncated %d charaters]", AnonymousClass001.A1a(str.substring(0, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), length - SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
    }
}
