package com.facebook.inspiration.view.mainlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC165627oS;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.U85;
import p000X.UAX;

/* loaded from: classes11.dex */
public final class InspirationMainLayout extends CustomFrameLayout {
    public U85 A00;
    public UAX A01;
    public boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationMainLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A02 = true;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        if (this.A02) {
            this.A02 = false;
            U85 u85 = this.A00;
            if (u85 != null) {
                u85.A82();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        UAX uax = this.A01;
        if (uax == null || !uax.D7c()) {
            UAX uax2 = this.A01;
            if (uax2 == null || !uax2.BWV()) {
                return super.dispatchTouchEvent(motionEvent);
            }
            boolean zAP1 = motionEvent.getAction() != 1 ? uax2.AP1(motionEvent, false) : false;
            if (motionEvent.getPointerCount() != 2 || !zAP1) {
                if (!super.dispatchTouchEvent(motionEvent)) {
                    boolean z = zAP1;
                    zAP1 = false;
                    if (z) {
                        zAP1 = true;
                    }
                }
            }
            return motionEvent.getAction() == 1 ? uax2.AP1(motionEvent, zAP1) || zAP1 : zAP1;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        UAX uax = this.A01;
        return uax != null && uax.C8E(motionEvent, true);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(978048622);
        C24750yX.A0G(motionEvent, 0);
        UAX uax = this.A01;
        boolean zA1V = uax != null ? AbstractC165627oS.A1V(uax.C8E(motionEvent, false) ? 1 : 0) : false;
        C0DX.A0B(1791753422, iA05);
        return zA1V;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationMainLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0H(context, 1, attributeSet);
        this.A02 = true;
    }
}
