package p000X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Qxe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ViewOnTouchListenerC54172Qxe implements View.OnTouchListener {
    public TGW A00;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        TGW tgw = this.A00;
        if (tgw != null) {
            return tgw.A03(motionEvent, 0);
        }
        return false;
    }
}
