package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C5Z3;

/* loaded from: classes8.dex */
public class ClockHandView extends View {
    public double A00;
    public float A01;
    public int A02;
    public boolean A03;
    public final float A04;
    public final int A05;
    public final int A06;
    public final Paint A07;
    public final RectF A08;
    public final List A09;

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A09 = AnonymousClass001.A0t();
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A07 = paintA0U;
        this.A08 = AbstractC36435HSq.A0a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5Z3.A05, i, C01942._name_removed__res_0x7f1f0626);
        this.A02 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.A05 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.A06 = AbstractC36436HSr.A09(getResources());
        this.A04 = AbstractC36436HSr.A07(r1);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paintA0U.setAntiAlias(true);
        paintA0U.setColor(color);
        A00(this, 0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void A00(ClockHandView clockHandView, float f) {
        clockHandView.A01 = f % 360.0f;
        clockHandView.A00 = Math.toRadians(r9 - 90.0f);
        int height = clockHandView.getHeight() / 2;
        float fA0M = AbstractC36435HSq.A0M(clockHandView);
        float f2 = clockHandView.A02;
        double d = clockHandView.A00;
        AbstractC36438HSt.A15(clockHandView.A08, fA0M + (((float) Math.cos(d)) * f2), clockHandView.A05, height + (f2 * ((float) Math.sin(d))));
        Iterator it = clockHandView.A09.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException("currentHandRotation");
        }
        clockHandView.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        float fA0M = AbstractC36435HSq.A0M(this);
        float f = this.A02;
        double d = this.A00;
        float fCos = fA0M + (f * ((float) Math.cos(d)));
        float f2 = height;
        float fSin = f2 + (f * ((float) Math.sin(d)));
        Paint paint = this.A07;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.A05, paint);
        double d2 = this.A00;
        double dSin = Math.sin(d2);
        double dCos = Math.cos(d2);
        paint.setStrokeWidth(this.A06);
        canvas.drawLine(fA0M, f2, ((int) (d * dCos)) + r6, ((int) (d * dSin)) + height, paint);
        canvas.drawCircle(fA0M, f2, this.A04, paint);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        A00(this, this.A01);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int iA05 = C0DX.A05(-1320727385);
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z2 = false;
        if (actionMasked != 0) {
            z2 = (actionMasked == 1 || actionMasked == 2) ? this.A03 : false;
            z = false;
        } else {
            this.A03 = false;
            z = true;
        }
        boolean z3 = this.A03;
        int degrees = ((int) Math.toDegrees(Math.atan2(y - (getHeight() / 2), x - AbstractC36435HSq.A0M(this)))) + 90;
        if (degrees < 0) {
            degrees += HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        float f = degrees;
        boolean zA1N = AnonymousClass001.A1N((this.A01 > f ? 1 : (this.A01 == f ? 0 : -1)));
        if (z) {
            boolean z4 = zA1N;
            this.A03 = z4 | z3;
            C0DX.A0B(-2025445541, iA05);
            return true;
        }
        if (!zA1N) {
        }
        A00(this, f);
        this.A03 = z4 | z3;
        C0DX.A0B(-2025445541, iA05);
        return true;
        if (!z2) {
            this.A03 = z4 | z3;
            C0DX.A0B(-2025445541, iA05);
            return true;
        }
        A00(this, f);
        this.A03 = z4 | z3;
        C0DX.A0B(-2025445541, iA05);
        return true;
    }

    public ClockHandView(Context context) {
        this(context, null);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f0409b7);
    }
}
