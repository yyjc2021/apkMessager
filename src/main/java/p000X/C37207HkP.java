package p000X;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* renamed from: X.HkP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37207HkP extends GestureDetector.SimpleOnGestureListener {
    public float A00;
    public PointF A01;
    public PointF A02;
    public C42027Ju7 A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        float f;
        long j;
        PointF pointFA0X;
        C24750yX.A0G(motionEvent, 0);
        C42027Ju7 c42027Ju7 = this.A03;
        PointF pointFA0P = AbstractC36438HSt.A0P(motionEvent);
        PointF pointFA08 = c42027Ju7.A08(pointFA0P);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A02.set(pointFA0P);
            this.A01.set(pointFA08);
            this.A00 = c42027Ju7.A07();
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (!this.A04) {
                    float f2 = pointFA0P.x;
                    PointF pointF = this.A02;
                    boolean z = Math.hypot((double) (f2 - pointF.x), (double) (pointFA0P.y - pointF.y)) > 20.0d;
                    this.A04 = z;
                    if (z) {
                        float f3 = pointFA0P.y;
                        PointF pointF2 = this.A02;
                        float f4 = f3 - pointF2.y;
                        float fAbs = 1.0f + (Math.abs(f4) * 0.001f);
                        float f5 = this.A00;
                        float f6 = f4 < 0.0f ? f5 / fAbs : f5 * fAbs;
                        PointF pointF3 = this.A01;
                        C24750yX.A0G(pointF3, 1);
                        c42027Ju7.A09(pointF3, pointF2, f6, 0L);
                    }
                }
            }
            return true;
        }
        if (this.A04) {
            float f7 = pointFA0P.y;
            pointFA0X = this.A02;
            float f8 = f7 - pointFA0X.y;
            float fAbs2 = 1.0f + (Math.abs(f8) * 0.001f);
            float f9 = this.A00;
            f = f8 < 0.0f ? f9 / fAbs2 : f9 * fAbs2;
            pointFA08 = this.A01;
            C24750yX.A0G(pointFA08, 1);
            j = 0;
        } else {
            if (!c42027Ju7.A0A()) {
                C42027Ju7.A02(c42027Ju7.A09, c42027Ju7, 300L);
                this.A04 = false;
                return true;
            }
            f = 0.0f;
            j = 300;
            RectF rectF = c42027Ju7.A0E;
            pointFA0X = AbstractC36435HSq.A0X(rectF.centerX(), rectF.centerY());
        }
        c42027Ju7.A09(pointFA08, pointFA0X, f, j);
        this.A04 = false;
        return true;
    }
}
