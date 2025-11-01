package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;
import kotlin.jvm.functions.Function0;

/* renamed from: X.K0d */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42246K0d implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f2325$t;
    public final Object A00;
    public final Object A01;

    public ViewOnTouchListenerC42246K0d(Object obj, Object obj2, int i) {
        this.f2325$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f2325$t) {
            case 0:
                boolean zA0Q = C24750yX.A0Q(0, view, motionEvent);
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                int iA0K = AbstractC36435HSq.A0K(motionEvent);
                int iA0L = AbstractC36435HSq.A0L(motionEvent);
                View view2 = (View) this.A00;
                if (iA0K >= view2.getLeft() && iA0K <= view2.getRight() && iA0L >= view2.getTop() && iA0L <= view2.getBottom()) {
                    return false;
                }
                C40964JZt c40964JZt = (C40964JZt) this.A01;
                Function0 function0 = c40964JZt.A06;
                if (function0 != null) {
                    function0.invoke();
                }
                c40964JZt.A00();
                return zA0Q;
            case 1:
                InterfaceC44473KxF interfaceC44473KxF = (InterfaceC44473KxF) this.A00;
                C39181Ii5 c39181Ii5 = (C39181Ii5) this.A01;
                int iAhp = c39181Ii5.A01.Ahp();
                C24750yX.A0F(motionEvent);
                return interfaceC44473KxF.CaS(motionEvent, c39181Ii5, iAhp);
            case 2:
                if (motionEvent.getAction() != 1) {
                    return false;
                }
                C39325Imz c39325Imz = (C39325Imz) this.A00;
                long jCurrentTimeMillis = System.currentTimeMillis() - c39325Imz.A00;
                if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                    c39325Imz.A0B = false;
                }
                C39325Imz.A01((AutoCompleteTextView) this.A01, c39325Imz);
                return false;
            default:
                return false;
        }
    }
}
