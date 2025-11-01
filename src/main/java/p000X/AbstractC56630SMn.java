package p000X;

import android.view.MotionEvent;
import com.facebook.widget.RoundedCornersFrameLayout;

/* renamed from: X.SMn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC56630SMn extends RoundedCornersFrameLayout implements UB0 {
    public C80963pR A00;
    public T9v A01;
    public boolean A02;

    public void BrP() {
    }

    public void BrQ() {
        this.A02 = true;
    }

    public void Bxv() {
    }

    public void Bxw() {
        this.A02 = false;
        this.A00.Caf(null);
    }

    public void Bxz() {
    }

    public void By0() {
    }

    public void By4() {
    }

    public boolean CEr() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.A00.Caf(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1243105109);
        super.onAttachedToWindow();
        C0DX.A0C(-2094452909, iA06);
    }
}
