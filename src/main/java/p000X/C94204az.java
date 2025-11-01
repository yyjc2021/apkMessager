package p000X;

import android.os.Looper;
import android.view.MotionEvent;
import java.util.concurrent.LinkedBlockingDeque;

/* renamed from: X.4az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C94204az implements C44G {
    public final LinkedBlockingDeque A00 = new LinkedBlockingDeque(5);

    @Override // p000X.C44G
    public void Caf(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        if (motionEvent.getAction() == 0 && C24750yX.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            try {
                LinkedBlockingDeque linkedBlockingDeque = this.A00;
                if (linkedBlockingDeque.remainingCapacity() == 0) {
                    linkedBlockingDeque.pollLast();
                }
                linkedBlockingDeque.offerFirst(MotionEvent.obtain(motionEvent));
            } catch (Exception unused) {
            }
        }
    }
}
