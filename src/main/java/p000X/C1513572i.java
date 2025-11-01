package p000X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.72i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1513572i extends CustomFrameLayout {
    public int A00;
    public Rect A01;
    public View A02;
    public FbFrameLayout A03;
    public CustomFrameLayout A04;
    public CustomFrameLayout A05;
    public InterfaceC163947lK A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r1 != 3) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC163947lK interfaceC163947lK;
        InterfaceC163947lK interfaceC163947lK2;
        C24750yX.A0G(motionEvent, 0);
        View view = this.A02;
        if (view != null || (view = this.A04) != null) {
            view.getHitRect(this.A01);
        }
        int rawY = (int) motionEvent.getRawY();
        int rawX = (int) motionEvent.getRawX();
        Rect rect = this.A01;
        if (rect == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        boolean zContains = rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.A0A) {
                        this.A0A = !zContains;
                        if (!zContains && this.A09 && !this.A0D && (interfaceC163947lK2 = this.A06) != null && !interfaceC163947lK2.D7Z()) {
                            motionEvent.setAction(0);
                            this.A0D = true;
                        }
                    }
                    if (rawY > this.A0I) {
                        boolean z = rawY - this.A0H > 30;
                        this.A0B = z;
                        int i = this.A0H;
                        if (rawY < i) {
                            boolean z2 = Math.abs(rawY - i) > 30;
                            this.A0C = z2;
                            if (this.A09 && z && !this.A0D && (interfaceC163947lK = this.A06) != null && !interfaceC163947lK.D7Z() && interfaceC163947lK.BW6() && !this.A08) {
                                motionEvent.setAction(0);
                                this.A0D = true;
                            }
                            this.A0I = rawY;
                            this.A0G = rawX;
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            }
            this.A09 = false;
            this.A0A = false;
            this.A0B = false;
            this.A0C = false;
        } else {
            this.A09 = zContains;
            this.A0I = rawY;
            this.A0H = rawY;
            this.A0G = rawX;
            this.A0F = rawX;
        }
        this.A0D = false;
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iAbs;
        C24750yX.A0G(motionEvent, 0);
        InterfaceC163947lK interfaceC163947lK = this.A06;
        if ((interfaceC163947lK != null && interfaceC163947lK.D7Z()) || ((iAbs = Math.abs(this.A0G - this.A0F)) > Math.abs(this.A0I - this.A0H) && iAbs > this.A00)) {
            return false;
        }
        boolean z = this.A09;
        if (z) {
            boolean z2 = this.A0A;
            if (interfaceC163947lK != null) {
                boolean zBW6 = interfaceC163947lK.BW6();
                boolean z3 = this.A08;
                boolean z4 = !(z3 && this.A0E && this.A07) ? !(zBW6 && z && this.A0B && !z3) : !(zBW6 && z && this.A0C);
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        if (!z2) {
                        }
                        return true;
                    }
                    if (action != 2) {
                        if (action == 3) {
                        }
                    }
                    if (!z2) {
                    }
                    return true;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                if (!z2 || z4) {
                    return true;
                }
            }
        }
        return false;
    }
}
