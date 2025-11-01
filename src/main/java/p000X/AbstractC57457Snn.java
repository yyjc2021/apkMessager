package p000X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Snn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57457Snn {
    public static boolean A00(View view, MotionEvent motionEvent) {
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        view.getHitRect(rectA0Y);
        view.getLocationOnScreen(iArrA1Z);
        rectA0Y.offsetTo(iArrA1Z[0], iArrA1Z[1]);
        return rectA0Y.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }
}
