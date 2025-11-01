package p000X;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DFR implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f1193$t;
    public final Object A00;
    public final Object A01;

    public DFR(Object obj, Object obj2, int i) {
        this.f1193$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Function0 function0;
        if (this.f1193$t == 0) {
            if (motionEvent.getAction() != 1) {
                return false;
            }
            AwE awE = (AwE) this.A01;
            if (awE.A09.A09.A00 > awE.A01 - awE.A00) {
                AwE.A03(awE, false, true, false);
            }
            ((View) this.A00).performClick();
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            C26170CVs c26170CVs = (C26170CVs) this.A01;
            float rawY = motionEvent.getRawY();
            c26170CVs.A00 = rawY;
            c26170CVs.A01 = rawY;
            c26170CVs.A08 = false;
            Runnable runnable = c26170CVs.A03;
            if (runnable != null) {
                c26170CVs.A02.removeCallbacks(runnable);
            }
            c26170CVs.A03 = null;
            RunnableC28655Dee runnableC28655Dee = new RunnableC28655Dee(c26170CVs);
            c26170CVs.A03 = runnableC28655Dee;
            c26170CVs.A02.postDelayed(runnableC28655Dee, 500L);
            return true;
        }
        if (action == 1) {
            C26170CVs c26170CVs2 = (C26170CVs) this.A01;
            Runnable runnable2 = c26170CVs2.A03;
            if (runnable2 != null) {
                c26170CVs2.A02.removeCallbacks(runnable2);
            }
            c26170CVs2.A03 = null;
            if (!c26170CVs2.A08) {
                if (c26170CVs2.A01 - c26170CVs2.A00 > 200.0f) {
                    function0 = c26170CVs2.A04;
                } else {
                    int width = ((View) this.A00).getWidth();
                    float x = motionEvent.getX();
                    float f = width;
                    float f2 = f * 0.3f;
                    float f3 = f * 0.7f;
                    if (x < f2) {
                        function0 = c26170CVs2.A07;
                    } else if (x > f3) {
                        function0 = c26170CVs2.A06;
                    }
                }
                function0.invoke();
                return true;
            }
        } else {
            if (action != 2) {
                return false;
            }
            ((C26170CVs) this.A01).A01 = motionEvent.getRawY();
        }
        return true;
    }
}
