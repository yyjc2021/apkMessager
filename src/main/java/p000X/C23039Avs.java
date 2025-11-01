package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Avs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23039Avs extends GestureDetector.SimpleOnGestureListener {
    public Function0 A00;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C24750yX.A0G(motionEvent2, 1);
        if (motionEvent != null && motionEvent.getX() >= 100.0f) {
            return false;
        }
        if (motionEvent2.getX() <= (motionEvent != null ? motionEvent.getX() : 0.0f)) {
            return false;
        }
        this.A00.invoke();
        return true;
    }
}
