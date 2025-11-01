package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.text.DecimalFormat;

/* renamed from: X.Jr2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41882Jr2 {
    public static final DecimalFormat A04 = new DecimalFormat("##0.0");
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;

    public C41882Jr2(Runtime runtime) {
        long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
        this.A02 = jFreeMemory;
        long jMaxMemory = runtime.maxMemory();
        this.A01 = jMaxMemory;
        this.A00 = jMaxMemory - jFreeMemory;
        this.A03 = jMaxMemory;
    }

    public static String A00(long j, long j2) {
        double d = (j * 1.0d) / 1048576.0d;
        double d2 = (j2 * 1.0d) / 1048576.0d;
        DecimalFormat decimalFormat = A04;
        return StringFormatUtil.formatStrLocaleSafe("Max: %sM Used: %sM %s%%", decimalFormat.format(d), decimalFormat.format(d2), decimalFormat.format((d2 * 100.0d) / d));
    }

    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("Memory: JAVA [%s]  NATIVE [%s]", A00(this.A01, this.A02), A00(this.A03, -1L));
    }
}
