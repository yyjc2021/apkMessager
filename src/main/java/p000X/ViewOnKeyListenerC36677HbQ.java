package p000X;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HbQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnKeyListenerC36677HbQ implements View.OnKeyListener {
    public final InterfaceC44207Ksp A00;

    @NeverInline
    public ViewOnKeyListenerC36677HbQ(InterfaceC44207Ksp interfaceC44207Ksp) {
        C24750yX.A0G(interfaceC44207Ksp, 1);
        this.A00 = interfaceC44207Ksp;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        int i2;
        AbstractC93754aD.A1K(view, keyEvent);
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 66 && keyCode != 23 && keyCode != 109 && keyCode != 108 && (keyCode != 62 || (view instanceof EditText))) {
            return false;
        }
        int action = keyEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                return false;
            }
            i2 = 1;
        } else {
            if (this.A00.Bc0()) {
                return false;
            }
            i2 = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(keyEvent.getDownTime(), keyEvent.getEventTime(), i2, (view.getRight() - view.getLeft()) / 2.0f, AbstractC36435HSq.A0N(view, view.getBottom()) / 2.0f, 0);
        if (motionEventObtain != null) {
            return view.dispatchTouchEvent(motionEventObtain);
        }
        return false;
    }
}
