package p000X;

import android.view.View;
import java.util.Queue;

/* renamed from: X.KSf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42953KSf implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverInGameNotificationController$dismissNotificationRunnable$1";
    public final /* synthetic */ JUP A00;

    public RunnableC42953KSf(JUP jup) {
        this.A00 = jup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Queue queue;
        Queue queue2;
        Queue queue3;
        J3Z j3z;
        View view;
        JUP jup = this.A00;
        if (jup.A02 == null || (queue = jup.A08) == null || queue.isEmpty() || (queue2 = jup.A08) == null || queue2.peek() == null || (queue3 = jup.A08) == null || (j3z = (J3Z) queue3.peek()) == null || (view = j3z.A01) == null) {
            return;
        }
        C41880Jr0.A02(view, new C42632KFb(view, jup));
    }
}
