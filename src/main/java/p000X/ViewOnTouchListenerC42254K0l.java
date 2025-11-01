package p000X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.K0l, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42254K0l implements View.OnTouchListener {
    public int A00;
    public final /* synthetic */ C41919Jrk A01;
    public final /* synthetic */ boolean A02;

    public ViewOnTouchListenerC42254K0l(C41919Jrk c41919Jrk, boolean z) {
        this.A01 = c41919Jrk;
        this.A02 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C40292J8n c40292J8n;
        int rawX = (int) motionEvent.getRawX();
        motionEvent.getRawY();
        int actionMasked = motionEvent.getActionMasked();
        C41919Jrk c41919Jrk = this.A01;
        if (rawX >= C41686Jln.A00(c41919Jrk.A0G) && rawX <= C41686Jln.A01(c41919Jrk.A0G)) {
            if (actionMasked == 0) {
                c40292J8n = c41919Jrk.A0H;
            } else if (actionMasked != 1) {
                if (actionMasked == 2) {
                    boolean z = this.A02;
                    c40292J8n = c41919Jrk.A0H;
                    if (z) {
                        c40292J8n.A00();
                        c41919Jrk.A0G.A02(rawX - this.A00);
                    }
                    if (!c41919Jrk.A0S) {
                        C41801Jno.A00(c41919Jrk.A0F).DDD();
                    }
                    this.A00 = rawX;
                }
                return true;
            }
            c40292J8n.A01(rawX);
            if (!c41919Jrk.A0S) {
            }
            this.A00 = rawX;
            return true;
        }
        if (actionMasked != 2) {
            return false;
        }
        if (this.A02) {
            c41919Jrk.A05();
            return true;
        }
        c41919Jrk.A06();
        return true;
    }

    public ViewOnTouchListenerC42254K0l() {
    }
}
