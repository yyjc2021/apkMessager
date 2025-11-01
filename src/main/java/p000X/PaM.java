package p000X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class PaM extends PaN {
    public static final Set A07;
    public float A00;
    public float A01;
    public float A02;
    public ScaleGestureDetector.OnScaleGestureListener A03;
    public ScaleGestureDetector A04;
    public boolean A05;
    public boolean A06;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A07 = hashSetA0x;
        AnonymousClass001.A1J(hashSetA0x, 1);
    }

    @Override // p000X.PaN, p000X.PaO, p000X.QQ6
    public boolean A05(MotionEvent motionEvent) {
        super.A05(motionEvent);
        return this.A04.onTouchEvent(motionEvent);
    }

    @Override // p000X.PaN
    public void A09() {
        if (!((PaN) this).A03) {
            super.A09();
        } else if (this.A06) {
            super.A09();
            ((InterfaceC55889Rrk) super.A06).onScaleEnd(this, ((PaN) this).A00, ((PaN) this).A01);
            this.A06 = false;
        }
    }

    @Override // p000X.PaN
    public void A0A() {
        super.A0A();
        this.A06 = true;
    }
}
