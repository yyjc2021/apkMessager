package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import java.io.Closeable;

/* renamed from: X.Dcq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28562Dcq implements Closeable {
    public C27583Cy1 A00;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C27583Cy1 c27583Cy1 = this.A00;
        UserFlowLogger userFlowLogger = c27583Cy1.A01;
        long j = c27583Cy1.A00;
        if (userFlowLogger.isOngoingFlow(j)) {
            userFlowLogger.flowEndFail(j, "unexpected_termination", null);
        }
    }
}
