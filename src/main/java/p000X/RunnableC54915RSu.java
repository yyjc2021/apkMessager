package p000X;

import android.os.Process;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* renamed from: X.RSu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54915RSu implements Runnable {
    public static final String __redex_internal_original_name = "RelLithoMainThreadWaitingWatchdog$Companion$scheduleDumpStacktrace$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C52793PtT A01;
    public final /* synthetic */ WeakReference A02;

    public RunnableC54915RSu(C52793PtT c52793PtT, WeakReference weakReference, int i) {
        this.A01 = c52793PtT;
        this.A02 = weakReference;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, IllegalArgumentException {
        int threadPriority;
        EnumC52167Pdx enumC52167Pdx;
        C52793PtT c52793PtT = this.A01;
        if (c52793PtT.A00 <= 0) {
            Thread thread = (Thread) this.A02.get();
            if (thread == null) {
                enumC52167Pdx = EnumC52167Pdx.A04;
            } else {
                if (thread.isAlive()) {
                    try {
                        threadPriority = Process.getThreadPriority(this.A00);
                    } catch (IllegalArgumentException unused) {
                        threadPriority = 99;
                    }
                    int threadPriority2 = Process.getThreadPriority(Process.myPid());
                    String name = thread.getName();
                    C24750yX.A0C(name);
                    StackTraceElement[] stackTrace = thread.getStackTrace();
                    C24750yX.A0C(stackTrace);
                    c52793PtT.A01 = System.currentTimeMillis();
                    c52793PtT.A08 = stackTrace;
                    c52793PtT.A07 = name;
                    c52793PtT.A06 = Integer.valueOf(threadPriority);
                    c52793PtT.A05 = Integer.valueOf(threadPriority2);
                    c52793PtT.A00().toString(2);
                    return;
                }
                enumC52167Pdx = EnumC52167Pdx.A02;
            }
        } else if (System.currentTimeMillis() - c52793PtT.A02 <= 2600) {
            return;
        } else {
            enumC52167Pdx = EnumC52167Pdx.A03;
        }
        c52793PtT.A03 = enumC52167Pdx;
    }
}
