package p000X;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.K0j, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42252K0j implements View.OnTouchListener {
    public static final ViewOnTouchListenerC42252K0j A00 = new ViewOnTouchListenerC42252K0j();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Drawable foreground;
        Drawable foreground2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action == 1 || action == 3) && (foreground2 = view.getForeground()) != null) {
                int[] iArrA1Z = AbstractC36435HSq.A1Z();
                // fill-array-data instruction
                iArrA1Z[0] = 89;
                iArrA1Z[1] = 0;
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(foreground2, PropertyValuesHolder.ofInt("alpha", iArrA1Z));
                C24750yX.A0C(objectAnimatorOfPropertyValuesHolder);
                objectAnimatorOfPropertyValuesHolder.setInterpolator(AbstractC40569JJk.A00);
                objectAnimatorOfPropertyValuesHolder.setDuration(100L);
                C0ID.A00(objectAnimatorOfPropertyValuesHolder);
                return false;
            }
        } else if (view != null && (foreground = view.getForeground()) != null) {
            foreground.setAlpha(89);
            return false;
        }
        return false;
    }
}
