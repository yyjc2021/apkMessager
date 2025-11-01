package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* renamed from: X.Avw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23043Avw extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C24793BlW A01;
    public final /* synthetic */ Runnable A02;

    public C23043Avw(C2JG c2jg, C24793BlW c24793BlW, Runnable runnable) {
        this.A01 = c24793BlW;
        this.A02 = runnable;
        this.A00 = c2jg;
    }

    private final void A00(MotionEvent motionEvent, MotionEvent motionEvent2) {
        if (motionEvent2.getAction() == 1 && AbstractC52971PwZ.A00(motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY()).intValue() == 0) {
            this.A01.A01.removeCallbacks(this.A02);
            this.A00.A02();
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C24750yX.A0G(motionEvent2, 1);
        if (motionEvent == null) {
            return false;
        }
        A00(motionEvent, motionEvent2);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C24750yX.A0G(motionEvent2, 1);
        if (motionEvent == null) {
            return false;
        }
        A00(motionEvent, motionEvent2);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        C24793BlW c24793BlW = this.A01;
        c24793BlW.A01.removeCallbacks(this.A02);
        c24793BlW.A08.invoke();
        return true;
    }
}
