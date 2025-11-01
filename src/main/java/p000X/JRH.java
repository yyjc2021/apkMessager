package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class JRH {
    public int A00;
    public LightweightQuickPerformanceLogger A01;
    public String A02;

    public static final void A00(JRH jrh, long j, short s) {
        jrh.A01.markerEnd(1012337920, jrh.A00, s, j, TimeUnit.MILLISECONDS);
    }
}
