package p000X;

import android.view.Choreographer;
import java.util.Iterator;

/* renamed from: X.HUw */
/* loaded from: classes8.dex */
public final class RunnableC36479HUw implements Runnable {
    public static final String __redex_internal_original_name = "RenderCallbackQueue$special$$inlined$TracedRunnable$1";
    public final /* synthetic */ HYI A00;

    public RunnableC36479HUw(HYI hyi) {
        this.A00 = hyi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBc3 = AbstractC40851qU.A01.Bc3();
        if (zBc3) {
            AbstractC40851qU.A01("RCQ:flushCallbacks");
        }
        try {
            HYI hyi = this.A00;
            if (hyi.A00) {
                hyi.A06.invoke();
            } else {
                hyi.A01 = true;
                Iterator it = hyi.A04.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    Object next = it.next();
                    C24750yX.A0C(next);
                    ((RunnableC36770Hd0) next).run();
                    it.remove();
                }
                hyi.A01 = false;
                if (!hyi.A00) {
                    Choreographer.getInstance().postFrameCallback(hyi.A02);
                }
            }
        } finally {
            if (zBc3) {
                AbstractC40851qU.A00();
            }
        }
    }
}
