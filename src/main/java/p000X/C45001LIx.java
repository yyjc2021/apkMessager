package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* renamed from: X.LIx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45001LIx extends GestureDetector.SimpleOnGestureListener {
    public LJS A00;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        LJS ljs = this.A00;
        if (ljs.getContext() == null) {
            return false;
        }
        float translationY = ljs.getTranslationY();
        if (f2 > 0.0f) {
            ljs.A02((int) Math.abs(((ljs.getHeight() - translationY) / f2) * 1000.0f));
        } else {
            ljs.A03(null, (int) Math.abs((translationY / (-f2)) * 1000.0f));
        }
        ljs.A0G = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        LJS ljs = this.A00;
        if (ljs.getTranslationY() <= 0.0f && f2 > 0.0f) {
            return false;
        }
        ljs.A0G = false;
        return true;
    }
}
