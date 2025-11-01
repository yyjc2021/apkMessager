package p000X;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.FutureTask;

/* renamed from: X.RdC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55240RdC extends FutureTask {
    public final /* synthetic */ C55243RdF A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55240RdC(C55243RdF c55243RdF, Object obj, Runnable runnable) {
        super(runnable, obj);
        this.A00 = c55243RdF;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.A00.A00.A03;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        } else if (Log.isLoggable("GAv4", 6)) {
            String strValueOf = String.valueOf(th);
            Log.e("GAv4", C18P.A0n("MeasurementExecutor: job failed with ", strValueOf, AnonymousClass001.A0l(String.valueOf(strValueOf).length() + 37)));
        }
        super.setException(th);
    }
}
