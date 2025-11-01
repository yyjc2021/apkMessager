package com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C39256Ika;
import p000X.ECH;
import p000X.ECK;
import p000X.JYP;

/* loaded from: classes8.dex */
public final class CircularCanvasCropOverlayView extends View {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public boolean A0A;
    public final Paint A0B;
    public final Paint A0C;
    public final Path A0D;
    public final Rect A0E;
    public final JYP A0F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularCanvasCropOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Paint paintA0V = AbstractC36435HSq.A0V(5);
        this.A0B = paintA0V;
        Paint paintA0V2 = AbstractC36435HSq.A0V(5);
        this.A0C = paintA0V2;
        this.A0E = new Rect(0, 0, 0, 0);
        this.A03 = 1.0f;
        this.A0D = AbstractC36435HSq.A0W();
        JYP jyp = new JYP(context, new C39256Ika(this));
        jyp.A0B = false;
        this.A0F = jyp;
        setFocusable(true);
        paintA0V.setColor(-16777216);
        paintA0V.setAlpha(200);
        paintA0V2.setColor(-1);
        paintA0V2.setStrokeWidth((int) (2.0f * AbstractC36438HSt.A05(context)));
        paintA0V2.setAlpha(255);
        AbstractC36435HSq.A1Q(paintA0V2);
    }

    public static final void A00(CircularCanvasCropOverlayView circularCanvasCropOverlayView) {
        Rect rect = circularCanvasCropOverlayView.A0E;
        int i = rect.right - rect.left;
        int i2 = rect.bottom - rect.top;
        if (i > i2) {
            i = i2;
        }
        float strokeWidth = (i / 2.0f) - (circularCanvasCropOverlayView.A0C.getStrokeWidth() / 2.0f);
        circularCanvasCropOverlayView.A02 = strokeWidth;
        circularCanvasCropOverlayView.A00 = rect.left + strokeWidth;
        circularCanvasCropOverlayView.A01 = rect.top + strokeWidth;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Rect rect = this.A0E;
        if (rect.isEmpty()) {
            return;
        }
        float f = this.A02 * this.A03;
        this.A02 = f;
        float f2 = this.A00;
        float f3 = this.A01;
        rect.set((int) (f2 - f), (int) (f3 - f), (int) (f2 + f), (int) (f3 + f));
        Path path = this.A0D;
        path.reset();
        float f4 = this.A00;
        float f5 = this.A02;
        float f6 = this.A01;
        RectF rectFA0b = AbstractC36435HSq.A0b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
        float f7 = this.A02;
        Paint paint = this.A0C;
        path.addRoundRect(rectFA0b, f7 + paint.getStrokeWidth(), this.A02 + paint.getStrokeWidth(), Path.Direction.CW);
        canvas.drawCircle(this.A00, this.A01, this.A02, paint);
        canvas.clipOutPath(path);
        canvas.drawRect(this.A07, this.A09, this.A08, this.A06, this.A0B);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1933911867);
        C24750yX.A0G(motionEvent, 0);
        int pointerCount = motionEvent.getPointerCount();
        boolean z = false;
        int actionMasked = motionEvent.getActionMasked();
        if (pointerCount > 1) {
            if (actionMasked != 6) {
                boolean zA01 = this.A0F.A01(motionEvent);
                C0DX.A0B(-881576932, iA05);
                return zA01;
            }
            int actionIndex = motionEvent.getActionIndex();
            motionEvent.getPointerId(actionIndex);
            int i = actionIndex == 0 ? 1 : 0;
            float x = motionEvent.getX(i);
            float y = motionEvent.getY(i);
            motionEvent.getPointerId(i);
            this.A03 = 1.0f;
            this.A04 = this.A00 - x;
            this.A05 = this.A01 - y;
            C0DX.A0B(2140374514, iA05);
            return true;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                    }
                } else if (this.A0A) {
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    float f = x2 + this.A04;
                    float f2 = y2 + this.A05;
                    float f3 = this.A02;
                    if (f + f3 <= this.A08) {
                        boolean z2 = f - f3 >= ((float) this.A07);
                        boolean z3 = f2 + f3 <= ((float) this.A06) && f2 - f3 >= ((float) this.A09);
                        if (!z2) {
                            f = this.A00;
                        }
                        this.A00 = f;
                        if (!z3) {
                            f2 = this.A01;
                        }
                        this.A01 = f2;
                        invalidate();
                    }
                }
            }
            C0DX.A0B(-1779372433, iA05);
            return z;
        }
        boolean zA1Z = ECH.A1Z((((float) Math.hypot(motionEvent.getX() - this.A00, motionEvent.getY() - this.A01)) > this.A02 ? 1 : (((float) Math.hypot(motionEvent.getX() - this.A00, motionEvent.getY() - this.A01)) == this.A02 ? 0 : -1)));
        this.A0A = zA1Z;
        if (zA1Z) {
            motionEvent.getPointerId(0);
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            this.A03 = 1.0f;
            this.A04 = this.A00 - x3;
            this.A05 = this.A01 - y3;
        }
        z = true;
        C0DX.A0B(-1779372433, iA05);
        return z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularCanvasCropOverlayView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CircularCanvasCropOverlayView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularCanvasCropOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
