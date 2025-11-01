package p000X;

import android.view.Choreographer;

/* renamed from: X.HbL */
/* loaded from: classes8.dex */
public final class RunnableC36672HbL implements Runnable {
    public static final String __redex_internal_original_name = "RenderCallbackQueue$1";
    public final /* synthetic */ HYI A00;

    public RunnableC36672HbL(HYI hyi) {
        this.A00 = hyi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Choreographer.getInstance().postFrameCallback(this.A00.A02);
    }
}
