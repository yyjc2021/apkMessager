package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.nio.MappedByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.01M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01M {
    public static Set A05;
    public static final Charset A06 = StandardCharsets.US_ASCII;
    public final C20670qJ A01;
    public final Object A02 = new Object();
    public int A00 = 0;
    public final Map A04 = new HashMap();
    public final Map A03 = new HashMap();

    public boolean A01(String str) {
        boolean zContains;
        synchronized (this.A02) {
            if (A05 == null) {
                A05 = new HashSet();
                for (C01Y c01y : C01Y.values()) {
                    A05.add(c01y.name());
                }
            }
            zContains = A05.contains(str);
        }
        return zContains;
    }

    public C01M(C20670qJ c20670qJ) {
        this.A01 = c20670qJ;
    }

    public static void A00(C01Y c01y, String str, MappedByteBuffer mappedByteBuffer, int i) {
        mappedByteBuffer.position(i);
        String strA00 = C20880qi.A00(c01y.mShortKey, true);
        Charset charset = A06;
        mappedByteBuffer.put(strA00.getBytes(charset));
        mappedByteBuffer.put(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR.getBytes(charset));
        mappedByteBuffer.put(C20880qi.A00(str, false).getBytes(charset));
        mappedByteBuffer.put("\n#".getBytes(charset));
        for (int length = str.length(); length < c01y.mMaxLength; length++) {
            mappedByteBuffer.put("#".getBytes(charset));
        }
        mappedByteBuffer.put("\n".getBytes(charset));
    }
}
