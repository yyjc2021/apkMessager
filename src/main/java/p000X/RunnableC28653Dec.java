package p000X;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dec, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28653Dec implements Runnable {
    public static final String __redex_internal_original_name = "NoteChainedViewerProgressBarComponent$ChainedViewerProgressUpdater$resumeProgress$1";
    public final /* synthetic */ CVY A00;

    public RunnableC28653Dec(CVY cvy) {
        this.A00 = cvy;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        CVY cvy = this.A00;
        float fA01 = AbstractC066207a.A01((cvy.A00 + (jElapsedRealtime - cvy.A02)) / cvy.A01, 0.0f, 1.0f);
        C40256J6t c40256J6t = cvy.A04;
        if (c40256J6t != null) {
            c40256J6t.A00(fA01);
        }
        if (fA01 < 1.0f) {
            cvy.A03.postDelayed(this, 50L);
            return;
        }
        Function0 function0 = cvy.A06;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
