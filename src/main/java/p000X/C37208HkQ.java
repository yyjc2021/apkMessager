package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* renamed from: X.HkQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37208HkQ extends GestureDetector.SimpleOnGestureListener {
    public C37305Hmx A00;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C37305Hmx c37305Hmx = this.A00;
        if (c37305Hmx.getContext() == null || !c37305Hmx.A0B) {
            return false;
        }
        float translationY = c37305Hmx.getTranslationY();
        if (f2 > 0.0f) {
            c37305Hmx.A03((int) Math.abs((((c37305Hmx.getHeight() + C37305Hmx.A00(r4)) - translationY) / f2) * 1000.0f));
        } else {
            c37305Hmx.A04(null, (int) Math.abs((translationY / (-f2)) * 1000.0f));
        }
        c37305Hmx.A0A = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C37305Hmx c37305Hmx = this.A00;
        float translationY = c37305Hmx.getTranslationY();
        if ((translationY <= 0.0f && f2 > 0.0f) || !c37305Hmx.A0B) {
            return false;
        }
        if (c37305Hmx.getContext() != null) {
            c37305Hmx.setAlpha(1.0f - (c37305Hmx.getTranslationY() / (c37305Hmx.getHeight() + C37305Hmx.A00(r0))));
        }
        c37305Hmx.setTranslationY(Math.max(0.0f, translationY - f2));
        c37305Hmx.A0A = false;
        return true;
    }
}
