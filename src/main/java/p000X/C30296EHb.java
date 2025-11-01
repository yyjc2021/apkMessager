package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* renamed from: X.EHb */
/* loaded from: classes7.dex */
public final class C30296EHb extends GestureDetector.SimpleOnGestureListener {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final int A04;
    public final int A05;
    public final C0RD A06;
    public final HPE A07;
    public final boolean A08;
    public final boolean A09;

    public C30296EHb(Context context, HPE hpe, Boolean bool, boolean z) {
        C18P.A1I(context, hpe);
        this.A07 = hpe;
        this.A06 = new C0RD(context, this);
        this.A04 = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.A05 = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.A08 = z;
        this.A09 = AbstractC22358AkJ.A1a(bool);
    }

    private final boolean A00() {
        int iAbs = (int) Math.abs(this.A00 - this.A01);
        int i = this.A02 - this.A03;
        double dAbs = Math.abs(i);
        return dAbs > ((double) iAbs) && i > 0 && dAbs > ((double) this.A05);
    }

    private final boolean A01() {
        int iAbs = (int) Math.abs(this.A00 - this.A01);
        int i = this.A02 - this.A03;
        double dAbs = Math.abs(i);
        return dAbs > ((double) iAbs) && i < 0 && dAbs > ((double) this.A05);
    }

    public final boolean A02(MotionEvent motionEvent) {
        this.A00 = (int) motionEvent.getRawX();
        this.A02 = (int) motionEvent.getRawY();
        if (motionEvent.getActionMasked() == 0) {
            this.A01 = this.A00;
            this.A03 = this.A02;
        }
        return this.A06.A00.onTouchEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (f2 <= (-this.A04) && A01()) {
            this.A07.CYz();
            return true;
        }
        if (!A00() || !this.A08) {
            return false;
        }
        this.A07.CYx();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (A01()) {
            if (!this.A09) {
                this.A07.CYz();
            }
            return true;
        }
        if (!A00() || !this.A08) {
            return false;
        }
        this.A07.CYx();
        return true;
    }
}
