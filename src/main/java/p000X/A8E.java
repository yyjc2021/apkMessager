package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes5.dex */
public final class A8E implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f741$t;
    public final Object A00;

    public A8E(Object obj, int i) {
        this.f741$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        switch (this.f741$t) {
            case 0:
                C24750yX.A0G(motionEvent, 1);
                gestureDetector = (GestureDetector) this.A00;
                break;
            case 1:
                C57336Sla c57336Sla = (C57336Sla) this.A00;
                c57336Sla.A02();
                if (motionEvent.getAction() != 1) {
                    return true;
                }
                c57336Sla.A00();
                return true;
            default:
                gestureDetector = ((C9W1) this.A00).A01;
                break;
        }
        return gestureDetector.onTouchEvent(motionEvent);
    }
}
