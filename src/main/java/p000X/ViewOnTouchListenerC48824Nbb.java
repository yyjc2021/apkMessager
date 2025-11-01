package p000X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Nbb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnTouchListenerC48824Nbb implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f2840$t;
    public final Object A00;

    public ViewOnTouchListenerC48824Nbb(Object obj, int i) {
        this.f2840$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f2840$t == 0) {
            return true;
        }
        Integer num = C0RG.A01;
        NH0 nh0 = ((LT8) this.A00).A0E;
        return nh0 == null || num != nh0.A0E;
    }
}
