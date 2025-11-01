package p000X;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.02N, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C02N {
    public static AtomicBoolean A00 = new AtomicBoolean(false);

    public static void A00() {
        boolean zIsEnabled = Trace.isEnabled();
        if (A00.compareAndSet(!zIsEnabled, zIsEnabled)) {
            AbstractC23620vY.A02(false, false);
        }
    }
}
