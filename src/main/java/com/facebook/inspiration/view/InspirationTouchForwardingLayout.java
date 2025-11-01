package com.facebook.inspiration.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.common.util.TriState;
import p000X.AbstractC272018e;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class InspirationTouchForwardingLayout extends View {
    public View A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationTouchForwardingLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = false;
        C24750yX.A0G(motionEvent, 0);
        View view = this.A00;
        if (view == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        try {
            zDispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
            return zDispatchTouchEvent;
        } catch (IndexOutOfBoundsException e) {
            if (AbstractC272018e.A05(66263) == TriState.YES) {
                throw e;
            }
            return zDispatchTouchEvent;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationTouchForwardingLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationTouchForwardingLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
    }
}
