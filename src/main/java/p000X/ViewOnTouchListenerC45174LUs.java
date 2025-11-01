package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.LUs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnTouchListenerC45174LUs extends NH4 implements View.OnTouchListener, InterfaceC50584Ob0, InterfaceC50583Oaz {
    public Context A00;
    public View A01;
    public MZ0 A02;
    public boolean A03;

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onSoftKeyboardOrOrientationChanged(boolean z, boolean z2, boolean z3, boolean z4, int i) throws Resources.NotFoundException {
        AbstractC93744aC.A17(this.A00);
        MZ0 mz0 = this.A02;
        mz0.A03 = z2;
        mz0.A04 = z4;
        if (mz0.A05) {
            mz0.A01.Bex(z4 ? MJR.A21 : MJR.A22, C0RG.A0C);
            mz0.A05 = false;
            return;
        }
        if (z == z2 && z3 == z4) {
            return;
        }
        if (z3 || z4) {
            mz0.A01.Bex(z4 ? MJR.A1z : MJR.A20, C0RG.A0C);
        }
        if (z2 || z4) {
            mz0.A01(this, C0RG.A01);
            this.A01.setVisibility(8);
        } else if (z || z3) {
            mz0.A00(this);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return false;
    }
}
