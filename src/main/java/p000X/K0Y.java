package p000X;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes8.dex */
public final class K0Y implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f2324$t;

    public K0Y(int i) {
        this.f2324$t = i;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f2324$t) {
            case 0:
                boolean zA0V = C24750yX.A0V(view, motionEvent);
                int action = motionEvent.getAction();
                if (action == 0 || action != zA0V) {
                    return false;
                }
                return view.performClick();
            case 1:
                boolean zA0Q = C24750yX.A0Q(0, view, motionEvent);
                if (motionEvent.getAction() == 0) {
                    AbstractC165617oR.A11(view, -1315861);
                }
                if (motionEvent.getAction() != zA0Q) {
                    return false;
                }
                AbstractC165617oR.A11(view, AbstractC36435HSq.A0H(view.getContext()));
                return false;
            case 2:
            default:
                return false;
            case 3:
                return true;
        }
    }
}
