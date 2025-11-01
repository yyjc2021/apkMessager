package p000X;

import com.facebook.messaging.app.init.OrcaCrashLoopDrill;

/* loaded from: classes5.dex */
public final class APW implements Runnable {
    public static final String __redex_internal_original_name = "OrcaCrashLoopDrill$1";
    public final /* synthetic */ OrcaCrashLoopDrill A00;

    public APW(OrcaCrashLoopDrill orcaCrashLoopDrill) {
        this.A00 = orcaCrashLoopDrill;
    }

    @Override // java.lang.Runnable
    public void run() {
        throw AnonymousClass001.A0T("Crash drill");
    }
}
