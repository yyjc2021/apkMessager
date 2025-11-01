package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.InputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.35b */
/* loaded from: classes2.dex */
public final class C676635b extends AbstractC676735c {
    public boolean A00;
    public final int A01;
    public final /* synthetic */ C2OY A02;

    public C676635b(C2OY c2oy, InputStream inputStream, int i) {
        this.A02 = c2oy;
        ((C38T) this).A00 = inputStream;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = i;
    }

    @Override // p000X.AbstractC676735c, p000X.C38T, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i;
        if (!this.A00 && (i = this.A01) != 0) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02.A01;
            lightweightQuickPerformanceLogger.markerAnnotate(42991645, i, "read_bytes", ((AbstractC676735c) this).A00);
            lightweightQuickPerformanceLogger.markerEnd(42991645, i, (short) 2);
        }
        super.close();
    }
}
