package p000X;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class S3M extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ C56321S0p A00;

    public S3M(C56321S0p c56321S0p) {
        this.A00 = c56321S0p;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        SkB skB;
        C56321S0p c56321S0p = this.A00;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        int iA01 = AbstractC22355AkG.A01(c56321S0p);
        float[] fArr = {x, y};
        float[] fArr2 = new float[2];
        Iterator itDescendingIterator = c56321S0p.A0B.descendingIterator();
        SkB skB2 = null;
        while (true) {
            if (!itDescendingIterator.hasNext()) {
                skB = skB2;
                break;
            }
            skB = (SkB) itDescendingIterator.next();
            float intrinsicWidth = ((Drawable) skB.A07.A0C.get(0)).getIntrinsicWidth();
            float intrinsicHeight = ((Drawable) skB.A07.A0C.get(0)).getIntrinsicHeight();
            matrixA0T.reset();
            float f = -intrinsicWidth;
            float f2 = -intrinsicHeight;
            matrixA0T.postTranslate(f / 2.0f, f2 / 2.0f);
            float f3 = skB.A03;
            matrixA0T.postScale(f3, f3);
            matrixA0T.postRotate(skB.A01);
            matrixA0T.postTranslate(skB.A04 + (iA01 / 2), skB.A05);
            matrixA0T.invert(matrixA0T);
            matrixA0T.mapPoints(fArr2, fArr);
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            if (f4 >= 0.0f && f5 >= 0.0f && f4 < intrinsicWidth && f5 < intrinsicHeight) {
                break;
            }
            if (skB2 == null && f4 >= f / 4.0f && f4 < (intrinsicWidth * 5.0f) / 4.0f && f5 >= f2 / 4.0f && f5 < (intrinsicHeight * 5.0f) / 4.0f) {
                skB2 = skB;
            }
        }
        c56321S0p.A05 = skB;
        if (skB == null) {
            return false;
        }
        SKL skl = (SKL) skB;
        skl.A01 = 0.0f;
        skl.A02 = 0.0f;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        SkB skB = this.A00.A05;
        if (skB == null) {
            return false;
        }
        SKL skl = (SKL) skB;
        skl.A01 = f;
        skl.A02 = f2;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        SkB skB = this.A00.A05;
        if (skB == null) {
            return false;
        }
        skB.A04 += -f;
        skB.A05 += -f2;
        return true;
    }
}
