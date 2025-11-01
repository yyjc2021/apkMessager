package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AnP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public class C22545AnP extends GestureDetector.SimpleOnGestureListener {
    public View A00;
    public Integer A01;
    public String A02;
    public final E94 A03;
    public final Function1 A04;

    @NeverInline
    public C22545AnP(E94 e94, Function1 function1) {
        this.A03 = e94;
        this.A04 = function1;
    }

    public final boolean A01() {
        String str;
        Integer num;
        View view = this.A00;
        if (view == null || (str = this.A02) == null || (num = this.A01) == null) {
            return false;
        }
        if (!this.A03.CUf(view, str, num.intValue())) {
            this.A04.invoke(view);
        }
        this.A00 = null;
        this.A02 = null;
        this.A01 = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return A01();
    }
}
