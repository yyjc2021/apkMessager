package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* loaded from: classes8.dex */
public final class J7W {
    public GestureDetector A00;
    public C1Ae A01;
    public InterfaceC44108KrE A02;
    public boolean A03;
    public boolean A04;

    public final boolean A00(MotionEvent motionEvent) {
        this.A00.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            this.A03 = true;
        }
        return this.A02 != null && this.A04;
    }
}
