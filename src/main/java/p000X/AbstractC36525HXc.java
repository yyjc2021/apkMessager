package p000X;

import android.content.Context;
import android.view.WindowManager;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.HXc */
/* loaded from: classes8.dex */
public abstract class AbstractC36525HXc {
    public static final long A00 = TimeUnit.SECONDS.toNanos(1);
    public static final AtomicInteger A01 = new AtomicInteger(-1);

    public static final int A00(Context context) {
        AtomicInteger atomicInteger = A01;
        int i = atomicInteger.get();
        if (i != -1) {
            return i;
        }
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            throw C0RU.createAndThrow();
        }
        double refreshRate = ((WindowManager) systemService).getDefaultDisplay().getRefreshRate();
        int iA00 = C09670Ly.A00(A00 / (refreshRate < 0.0d ? 60.0d : AbstractC066207a.A00(refreshRate, 30.0d, 240.0d)));
        atomicInteger.compareAndSet(-1, iA00);
        return iA00;
    }
}
