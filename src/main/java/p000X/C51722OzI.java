package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* renamed from: X.OzI */
/* loaded from: classes10.dex */
public final class C51722OzI extends AbstractC1932299r {
    public Context A00;
    public Handler A01;
    public GestureDetector A02;
    public C3CJ A03;
    public C53757QaQ A04;
    public String A05;
    public InterfaceC12750aj A06;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.A05 = (String) this.A06.get();
        return false;
    }

    @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C24750yX.A0G(motionEvent2, 1);
        String str = this.A05;
        C3CJ c3cj = this.A03;
        C24750yX.A0G(c3cj, 3);
        boolean z = motionEvent != null && (c3cj.A09 || (str != null && c3cj.A04.contains(str)));
        C53757QaQ c53757QaQ = this.A04;
        Piu piu = Math.abs(f) > Math.abs(f2) ? f > 0.0f ? Piu.TOUCH_MOVED_RIGHT : Piu.TOUCH_MOVED_LEFT : f2 > 0.0f ? Piu.TOUCH_MOVED_DOWN : Piu.TOUCH_MOVED_UP;
        MotionEvent motionEvent3 = motionEvent2;
        if (c3cj.A0C) {
            motionEvent3 = motionEvent;
        }
        boolean zA03 = c53757QaQ.A03(motionEvent3, piu, motionEvent != null ? motionEvent2.getEventTime() - motionEvent.getDownTime() : 0L, z);
        if (c3cj.A0D) {
            return zA03;
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        this.A04.A03(motionEvent, Piu.LONG_TOUCHED, ViewConfiguration.getLongPressTimeout(), true);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        return this.A04.A03(motionEvent, Piu.TOUCH_UP, motionEvent.getEventTime() - motionEvent.getDownTime(), true);
    }
}
