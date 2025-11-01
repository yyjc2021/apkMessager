package com.facebook.inspiration.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import p000X.AbstractC165627oS;
import p000X.AbstractC37306Hn0;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.InterfaceC44510Kxs;

/* loaded from: classes8.dex */
public final class InspirationGestureHandlingLayout extends AbstractC37306Hn0 {
    public InterfaceC44510Kxs A00;
    public boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationGestureHandlingLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0H(context, 1, attributeSet);
        AbstractC37306Hn0.A01(this);
    }

    @Override // p000X.AbstractC37306Hn0, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        InterfaceC44510Kxs interfaceC44510Kxs = this.A00;
        if (interfaceC44510Kxs == null || !interfaceC44510Kxs.C9n(this, motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0019  */
    @Override // p000X.AbstractC37306Hn0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int iA09 = AbstractC165627oS.A09(motionEvent, 1634367969);
        InterfaceC44510Kxs interfaceC44510Kxs = this.A00;
        if (interfaceC44510Kxs != null) {
            zOnTouchEvent = !interfaceC44510Kxs.Caa(this, motionEvent) ? super.onTouchEvent(motionEvent) : true;
        }
        C0DX.A0B(410845304, iA09);
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationGestureHandlingLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        AbstractC37306Hn0.A01(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationGestureHandlingLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0H(context, 1, attributeSet);
        AbstractC37306Hn0.A01(this);
    }
}
