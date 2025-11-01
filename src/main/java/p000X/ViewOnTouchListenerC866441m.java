package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.41m */
/* loaded from: classes3.dex */
public final class ViewOnTouchListenerC866441m implements View.OnTouchListener {
    public final C273418w A00;
    public final C0K4 A01;
    public final View.OnTouchListener A02;

    public ViewOnTouchListenerC866441m(Context context, View.OnTouchListener onTouchListener) {
        this.A02 = onTouchListener;
        this.A00 = C273318u.A01(context, 66819);
        this.A01 = AnonymousClass016.A01(new C4ME(2, context, this));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0I(view, motionEvent);
        ((GestureDetector) this.A01.getValue()).onTouchEvent(motionEvent);
        return this.A02.onTouch(view, motionEvent);
    }
}
