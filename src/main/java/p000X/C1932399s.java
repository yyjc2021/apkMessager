package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.99s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1932399s extends GestureDetector.SimpleOnGestureListener {
    public View A00;
    public Function1 A01;
    public Function1 A02;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        View view = this.A00;
        if (view == null) {
            return false;
        }
        this.A01.invoke(view);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        View view = this.A00;
        if (view == null) {
            return false;
        }
        this.A02.invoke(view);
        return true;
    }
}
