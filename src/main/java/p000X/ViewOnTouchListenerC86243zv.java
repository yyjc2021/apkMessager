package p000X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.3zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnTouchListenerC86243zv implements View.OnTouchListener {
    public C89744Gn A00;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0G(view, 0);
        C24750yX.A0G(motionEvent, 1);
        C89744Gn c89744Gn = this.A00;
        if (c89744Gn != null) {
            AbstractC42311tU.A00();
            C112665Pu c112665Pu = new C112665Pu();
            c112665Pu.A01 = view;
            c112665Pu.A00 = motionEvent;
            Object objA00 = c89744Gn.A00(c112665Pu);
            if ((objA00 instanceof Boolean) && ((Boolean) objA00).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
