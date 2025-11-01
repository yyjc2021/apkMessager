package com.facebook.messaging.p070ui.systembars;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.facebook.common.p010ui.keyboard.SoftInputDetectingFrameLayout;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.HW9;
import p000X.HWA;

/* loaded from: classes8.dex */
public final class SystemBarConsumingFrameLayout extends SoftInputDetectingFrameLayout {
    public HWA A00;
    public final HW9 A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemBarConsumingFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        HW9 hw9 = new HW9(this);
        this.A01 = hw9;
        this.A00 = new HWA(context, attributeSet, hw9);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        HWA hwa = this.A00;
        if (hwa == null) {
            C24750yX.A0O("systemBarConsumingLayoutController");
            throw C0RU.createAndThrow();
        }
        Paint paint = hwa.A00;
        if (paint.getAlpha() != 0) {
            canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), hwa.A01.top, paint);
        }
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        C24750yX.A0G(rect, 0);
        HWA hwa = this.A00;
        if (hwa == null) {
            C24750yX.A0O("systemBarConsumingLayoutController");
            throw C0RU.createAndThrow();
        }
        hwa.A01.set(rect);
        if (hwa.A03) {
            rect.top = 0;
        }
        if (hwa.A02) {
            rect.bottom = 0;
        }
        super.fitSystemWindows(rect);
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemBarConsumingFrameLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        HW9 hw9 = new HW9(this);
        this.A01 = hw9;
        this.A00 = new HWA(context, null, hw9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemBarConsumingFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        HW9 hw9 = new HW9(this);
        this.A01 = hw9;
        this.A00 = new HWA(context, attributeSet, hw9);
    }
}
