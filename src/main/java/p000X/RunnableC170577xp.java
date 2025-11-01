package p000X;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.7xp */
/* loaded from: classes5.dex */
public final class RunnableC170577xp implements Runnable {
    public static final String __redex_internal_original_name = "LongPressInterceptComponentSpec$LongPressTimeout";
    public WeakReference A00;
    public WeakReference A01;
    public final AtomicReference A02;
    public volatile WeakReference A03;

    public RunnableC170577xp(MotionEvent motionEvent, View view, C41681s6 c41681s6, AtomicReference atomicReference) {
        this.A03 = new WeakReference(c41681s6);
        this.A02 = atomicReference;
        this.A01 = new WeakReference(view);
        this.A00 = new WeakReference(motionEvent);
    }

    @Override // java.lang.Runnable
    public void run() {
        C1GB c1gb;
        C89744Gn c89744Gn;
        if (C1GT.A00(this.A02, this, null)) {
            C41681s6 c41681s6 = (C41681s6) this.A03.get();
            View view = (View) this.A01.get();
            MotionEvent motionEvent = (MotionEvent) this.A00.get();
            if (c41681s6 == null || view == null || motionEvent == null || (c1gb = c41681s6.A02) == null || (c89744Gn = ((C170547xm) c1gb).A02) == null) {
                return;
            }
            C9sR c9sR = new C9sR();
            c9sR.A01 = view;
            c9sR.A00 = motionEvent;
            c89744Gn.A00(c9sR);
        }
    }
}
