package p000X;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.facebook.widget.CustomViewPager;

/* renamed from: X.IkO */
/* loaded from: classes8.dex */
public final class C39247IkO extends CustomViewPager {
    public int A00;
    public int A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public int A05;
    public int A06;

    @Override // com.facebook.widget.CustomViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        C0X5 c0x5A0J = A0J();
        if (c0x5A0J == null || c0x5A0J.A0D() <= 0) {
            return false;
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        this.A04 = zOnInterceptTouchEvent;
        if (zOnInterceptTouchEvent) {
            ViewParent parent = getParent();
            C0OO.A00(parent);
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return zOnInterceptTouchEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0014  */
    @Override // com.facebook.widget.CustomViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        int i2;
        int iA05 = C0DX.A05(-1201210035);
        C0X5 c0x5A0J = A0J();
        if (c0x5A0J != null) {
            z = c0x5A0J.A0D() > 0;
        }
        if (z) {
            if (!this.A04) {
                onInterceptTouchEvent(motionEvent);
                i = -36310695;
            } else if (super.onTouchEvent(motionEvent)) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.A05 = (int) motionEvent.getRawX();
                    this.A06 = (int) motionEvent.getRawY();
                    this.A03 = true;
                    i = -554832805;
                } else if (action != 2) {
                    this.A03 = false;
                    if (getParent() != null) {
                        AbstractC36436HSr.A1D(this, false);
                    }
                    i2 = -991446734;
                } else if (this.A03) {
                    int iA0D = AbstractC36435HSq.A0D((int) motionEvent.getRawX(), this.A05);
                    int iA0D2 = AbstractC36435HSq.A0D((int) motionEvent.getRawY(), this.A06);
                    if (iA0D > iA0D2 && iA0D > this.A00) {
                        ViewParent parent = getParent();
                        C0OO.A00(parent);
                        parent.requestDisallowInterceptTouchEvent(true);
                        i = 820528612;
                    } else if (iA0D2 <= iA0D || iA0D2 <= this.A01) {
                        i = 1169949360;
                    } else {
                        ViewParent parent2 = getParent();
                        C0OO.A00(parent2);
                        parent2.requestDisallowInterceptTouchEvent(false);
                        i2 = 907090409;
                    }
                } else {
                    this.A03 = true;
                    this.A05 = (int) motionEvent.getRawX();
                    this.A06 = (int) motionEvent.getRawY();
                    i = -419013890;
                }
            } else {
                ViewParent parent3 = getParent();
                C0OO.A00(parent3);
                parent3.requestDisallowInterceptTouchEvent(false);
                i2 = 489113008;
            }
            C0DX.A0B(i, iA05);
            return true;
        }
        i2 = 1349781233;
        C0DX.A0B(i2, iA05);
        return false;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getScrollX() != i) {
            this.A02 = SystemClock.uptimeMillis();
        }
        super.scrollTo(i, i2);
    }
}
