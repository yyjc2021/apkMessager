package p000X;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import java.lang.ref.WeakReference;

/* renamed from: X.8Ju */
/* loaded from: classes5.dex */
public final class C176058Ju {
    public int A00;
    public VelocityTracker A01;
    public boolean A02;
    public int A03;
    public boolean A04;
    public final boolean A05;
    public final /* synthetic */ DrawerBehavior A06;

    public C176058Ju(DrawerBehavior drawerBehavior, boolean z) {
        this.A06 = drawerBehavior;
        this.A05 = z;
    }

    public final boolean A00(View view, MotionEvent motionEvent) {
        C24750yX.A0G(view, 1);
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        DrawerBehavior drawerBehavior = this.A06;
        if (drawerBehavior.A02 == 1 && actionMasked == 0) {
            return true;
        }
        HW0 hw0 = drawerBehavior.A07;
        if (hw0 != null) {
            drawerBehavior.A0B = !this.A05;
            try {
                hw0.A0C(motionEvent);
            } catch (IllegalArgumentException e) {
                C78343kV.A03.A06("DrawerBehavior", "Catching to prevent a 'pointerIndex out of range' crash.", e);
                return false;
            }
        }
        if (actionMasked == 0) {
            this.A00 = -1;
            VelocityTracker velocityTracker = this.A01;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.A01 = null;
            }
        }
        VelocityTracker velocityTrackerObtain = this.A01;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.A01 = velocityTrackerObtain;
            if (velocityTrackerObtain == null) {
                C24750yX.A0F(velocityTrackerObtain);
            }
        }
        velocityTrackerObtain.addMovement(motionEvent);
        if (actionMasked == 2 && !this.A04 && drawerBehavior.A07 != null) {
            double dAbs = Math.abs(this.A03 - motionEvent.getY());
            C24750yX.A0F(drawerBehavior.A07);
            if (dAbs > r0.A06) {
                HW0 hw02 = drawerBehavior.A07;
                C24750yX.A0F(hw02);
                hw02.A0D(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        WeakReference weakReference;
        View view2;
        HW0 hw0;
        boolean z;
        double dAbs;
        C24750yX.A0G(view, 1);
        int actionMasked = motionEvent.getActionMasked();
        DrawerBehavior drawerBehavior = this.A06;
        if (view.isShown()) {
            if (actionMasked == 0) {
                this.A00 = -1;
                VelocityTracker velocityTracker = this.A01;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.A01 = null;
                }
            }
            VelocityTracker velocityTrackerObtain = this.A01;
            if (velocityTrackerObtain == null) {
                velocityTrackerObtain = VelocityTracker.obtain();
                this.A01 = velocityTrackerObtain;
                if (velocityTrackerObtain == null) {
                    C24750yX.A0F(velocityTrackerObtain);
                }
            }
            velocityTrackerObtain.addMovement(motionEvent);
            if (actionMasked == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                this.A03 = y;
                if (drawerBehavior.A02 != 2 && (weakReference = drawerBehavior.A09) != null && (view2 = (View) weakReference.get()) != null && coordinatorLayout.A0D(view2, x, y)) {
                    this.A00 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.A02 = true;
                }
                if (!this.A02) {
                    boolean z2 = coordinatorLayout.A0D(view, x, this.A03) ^ this.A05;
                    this.A04 = z2;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.A02 = false;
                this.A00 = -1;
                if (this.A04) {
                    this.A04 = false;
                    return false;
                }
            }
            if (!this.A04 && (hw0 = drawerBehavior.A07) != null) {
                if (!hw0.A0G(motionEvent)) {
                    WeakReference weakReference2 = drawerBehavior.A09;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        z = true;
                        if (this.A02) {
                        }
                        if (actionMasked == 2 && drawerBehavior.A02 != 1 && (z || !this.A05)) {
                            dAbs = Math.abs(this.A03 - motionEvent.getY());
                            C24750yX.A0F(drawerBehavior.A07);
                            if (dAbs <= r0.A06) {
                            }
                        }
                    }
                    z = false;
                    if (actionMasked == 2) {
                        dAbs = Math.abs(this.A03 - motionEvent.getY());
                        C24750yX.A0F(drawerBehavior.A07);
                        if (dAbs <= r0.A06) {
                        }
                    }
                }
                return true;
            }
        } else {
            this.A04 = true;
        }
        return false;
    }
}
