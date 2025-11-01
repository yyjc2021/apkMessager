package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;

/* renamed from: X.962 */
/* loaded from: classes5.dex */
public final class AnonymousClass962 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: $t */
    public final int f650$t;
    public final Object A00;

    public AnonymousClass962(Object obj, int i) {
        this.f650$t = i;
        this.A00 = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        if (this.f650$t != 0) {
            return super.onDown(motionEvent);
        }
        C1924195i c1924195i = (C1924195i) this.A00;
        C8tL c8tL = c1924195i.A0A;
        if (c8tL != null) {
            return c8tL.A03(c1924195i.A08);
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Function0 function0;
        switch (this.f650$t) {
            case 1:
                if (f2 <= 1000.0f) {
                    return false;
                }
                function0 = ((C9NX) this.A00).A05;
                break;
            case 2:
                if (f2 >= -1000.0f) {
                    return false;
                }
                function0 = ((C9NY) this.A00).A03;
                break;
            case 3:
                if (f2 <= 1000.0f) {
                    return false;
                }
                function0 = ((C196329Nb) this.A00).A07;
                break;
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
        }
        function0.invoke();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Function0 function0;
        switch (this.f650$t) {
            case 0:
                C24750yX.A0G(motionEvent2, 1);
                C1924195i c1924195i = (C1924195i) this.A00;
                C8tL c8tL = c1924195i.A0A;
                if (c8tL == null) {
                    return false;
                }
                return c8tL.A02(motionEvent2, c1924195i.getParent(), c1924195i.A08, null);
            case 1:
                if (f2 >= -50.0f) {
                    return false;
                }
                function0 = ((C9NX) this.A00).A05;
                break;
            case 2:
                if (f2 <= 50.0f) {
                    return false;
                }
                function0 = ((C9NY) this.A00).A03;
                break;
            default:
                if (f2 >= -50.0f) {
                    return false;
                }
                function0 = ((C196329Nb) this.A00).A07;
                break;
        }
        function0.invoke();
        return true;
    }
}
