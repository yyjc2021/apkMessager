package p000X;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes5.dex */
public final class A8C implements View.OnTouchListener {
    public final /* synthetic */ C205839pc A00;
    public final /* synthetic */ C57336Sla A01;

    public A8C(C205839pc c205839pc, C57336Sla c57336Sla) {
        this.A00 = c205839pc;
        this.A01 = c57336Sla;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C57336Sla c57336Sla = this.A01;
        c57336Sla.A02();
        if (motionEvent.getAction() == 1) {
            c57336Sla.A00();
        }
        return true;
    }
}
