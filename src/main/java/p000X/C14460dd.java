package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.Closeable;

/* renamed from: X.0dd */
/* loaded from: classes.dex */
public final class C14460dd implements Closeable {
    public final /* synthetic */ C14470de A00;
    public final /* synthetic */ String A01;

    public C14460dd(C14470de c14470de, String str) {
        this.A00 = c14470de;
        this.A01 = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C14470de c14470de = this.A00;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c14470de.A01;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(c14470de.A00, AbstractC10760Rg.A0Z(this.A01, "_end"));
        }
        AbstractC14480df.A00();
    }

    public C14460dd() {
    }
}
