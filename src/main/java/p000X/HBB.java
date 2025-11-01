package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes7.dex */
public final class HBB implements Runnable {
    public static final String __redex_internal_original_name = "AssistantInteraction$1";
    public final /* synthetic */ GSJ A00;

    public HBB(GSJ gsj) {
        this.A00 = gsj;
    }

    @Override // java.lang.Runnable
    public void run() {
        GSJ gsj = this.A00;
        if (GSJ.A07.remove(gsj.A02) != null) {
            QuickPerformanceLogger quickPerformanceLogger = gsj.A01;
            int i = gsj.A00;
            quickPerformanceLogger.markerAnnotate(50796197, i, "failure_reason", "timeout");
            quickPerformanceLogger.markerEnd(50796197, i, (short) 4);
        }
    }
}
