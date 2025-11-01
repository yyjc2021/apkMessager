package p000X;

import android.view.View;
import android.widget.FrameLayout;

/* renamed from: X.Hmj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37297Hmj extends FrameLayout {
    public View A00;
    public R7L A01;
    public boolean A02;

    public final void A00() {
        if (this.A02) {
            R7L r7l = this.A01;
            if (r7l == null) {
                C24750yX.A0O("liteCameraController");
                throw C0RU.createAndThrow();
            }
            r7l.destroy();
            if (isAttachedToWindow()) {
                try {
                    removeAllViews();
                } catch (Exception unused) {
                }
            }
            this.A00 = null;
            this.A02 = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(727191589);
        super.onDetachedFromWindow();
        A00();
        C0DX.A0C(533203389, iA06);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        int iA06 = C0DX.A06(-1809844078);
        super.onWindowFocusChanged(z);
        if (!z) {
            R7L r7l = this.A01;
            if (r7l != null) {
                r7l.pause();
                C0DX.A0C(-983169505, iA06);
            }
            C24750yX.A0O("liteCameraController");
            throw C0RU.createAndThrow();
        }
        if (this.A02) {
            R7L r7l2 = this.A01;
            if (r7l2 != null) {
                r7l2.resume();
            }
            C24750yX.A0O("liteCameraController");
            throw C0RU.createAndThrow();
        }
        C0DX.A0C(-983169505, iA06);
    }
}
