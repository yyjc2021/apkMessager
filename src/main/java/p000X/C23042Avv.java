package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* renamed from: X.Avv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23042Avv extends GestureDetector.SimpleOnGestureListener {
    public WeakReference A00;

    private final void A00(MotionEvent motionEvent, MotionEvent motionEvent2) {
        View view;
        WeakReference weakReference;
        int iIntValue = AbstractC52971PwZ.A00(motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY()).intValue();
        if (iIntValue == 0) {
            WeakReference weakReference2 = this.A00;
            if (weakReference2 == null || (view = (View) weakReference2.get()) == null) {
                return;
            }
        } else if (iIntValue != 1 || (weakReference = this.A00) == null || (view = (View) weakReference.get()) == null || !AbstractC22354AkF.A1Z(view)) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return true;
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
}
