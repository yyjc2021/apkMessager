package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ListView;

/* renamed from: X.K0n, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42256K0n implements View.OnTouchListener {
    public static final int A0H = ViewConfiguration.getTapTimeout();
    public int A00;
    public int A01;
    public View A02;
    public Interpolator A03;
    public ListView A04;
    public C41628Jkj A05;
    public Runnable A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public float[] A0C;
    public float[] A0D;
    public float[] A0E;
    public float[] A0F;
    public float[] A0G;

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a A[PHI: r5
      0x002a: PHI (r5v1 float) = (r5v0 float), (r5v0 float), (r5v0 float), (r5v0 float), (r5v6 float) binds: [B:8:0x0017, B:10:0x001e, B:43:0x007a, B:45:0x007e, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[PHI: r5
      0x0041: PHI (r5v3 float) = (r5v2 float), (r5v2 float), (r5v2 float), (r5v2 float), (r5v5 float) binds: [B:16:0x002f, B:18:0x0036, B:39:0x0073, B:40:0x0075, B:21:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float A00(float f, float f2, float f3, int i) {
        float f4;
        float f5;
        float f6 = this.A0F[i];
        float f7 = this.A0C[i];
        float f8 = f6 * f2;
        float interpolation = 0.0f;
        if (f8 <= f7) {
            f7 = f8;
            if (f8 < 0.0f) {
                f7 = 0.0f;
            }
        }
        float f9 = 0.0f;
        if (f7 != 0.0f) {
            int i2 = this.A01;
            if (f >= f7) {
                f4 = f9;
            } else {
                if (f >= 0.0f) {
                    f9 = 1.0f - (f / f7);
                } else if (this.A08) {
                    f4 = 1.0f;
                    if (i2 != 1) {
                    }
                }
                f4 = f9;
            }
        }
        float f10 = f2 - f;
        float f11 = 0.0f;
        if (f7 != 0.0f) {
            int i3 = this.A01;
            if (f10 < f7) {
                f5 = 1.0f;
                if (f10 >= 0.0f) {
                    f11 = 1.0f - (f10 / f7);
                } else if (!this.A08 || i3 != 1) {
                }
                f5 = f11;
            } else {
                f5 = f11;
            }
        }
        float f12 = f5 - f4;
        if (f12 >= 0.0f) {
            if (f12 > 0.0f) {
                interpolation = this.A03.getInterpolation(f12);
            }
            if (interpolation != 0.0f) {
                return 0.0f;
            }
            float f13 = this.A0G[i];
            float f14 = this.A0E[i];
            float f15 = this.A0D[i];
            float f16 = f13 * f3;
            if (interpolation > 0.0f) {
                float f17 = interpolation * f16;
                return f17 > f15 ? f15 : f17 < f14 ? f14 : f17;
            }
            float f18 = (-interpolation) * f16;
            if (f18 <= f15) {
                f15 = f18;
                if (f18 < f14) {
                    f15 = f14;
                }
            }
            return -f15;
        }
        interpolation = -this.A03.getInterpolation(-f12);
        if (interpolation > 1.0f) {
            interpolation = 1.0f;
        } else if (interpolation < -1.0f) {
            interpolation = -1.0f;
        }
        if (interpolation != 0.0f) {
        }
    }

    public static void A01(ViewOnTouchListenerC42256K0n viewOnTouchListenerC42256K0n) {
        if (viewOnTouchListenerC42256K0n.A0B) {
            viewOnTouchListenerC42256K0n.A08 = false;
            return;
        }
        C41628Jkj c41628Jkj = viewOnTouchListenerC42256K0n.A05;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i = (int) (jCurrentAnimationTimeMillis - c41628Jkj.A06);
        int i2 = c41628Jkj.A03;
        if (i <= i2) {
            i2 = i;
            if (i < 0) {
                i2 = 0;
            }
        }
        c41628Jkj.A02 = i2;
        c41628Jkj.A00 = C41628Jkj.A00(c41628Jkj, jCurrentAnimationTimeMillis);
        c41628Jkj.A07 = jCurrentAnimationTimeMillis;
    }

    public boolean A02() {
        ListView listView;
        int count;
        float f = this.A05.A01;
        int iAbs = (int) (f / Math.abs(f));
        if (iAbs != 0 && (count = (listView = this.A04).getCount()) != 0) {
            int childCount = listView.getChildCount();
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs > 0) {
                if (i < count || listView.getChildAt(childCount - 1).getBottom() > listView.getHeight()) {
                    return true;
                }
            } else if (firstVisiblePosition > 0 || listView.getChildAt(0).getTop() < 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
    
        if (r1 != 3) goto L11;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        if (this.A09) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                A01(this);
                return false;
            }
            this.A0A = true;
            this.A07 = false;
            float x = motionEvent.getX();
            float fA04 = AbstractC36435HSq.A04(view);
            View view2 = this.A02;
            A00(x, fA04, AbstractC36435HSq.A04(view2), 0);
            this.A05.A01 = A00(motionEvent.getY(), AbstractC36435HSq.A05(view), AbstractC36435HSq.A05(view2), 1);
            if (!this.A08 && A02()) {
                Runnable kqx = this.A06;
                if (kqx == null) {
                    kqx = new KQX(this);
                    this.A06 = kqx;
                }
                this.A08 = true;
                this.A0B = true;
                if (this.A07 || (i = this.A00) <= 0) {
                    kqx.run();
                } else {
                    this.A02.postOnAnimationDelayed(kqx, i);
                }
                this.A07 = true;
                return false;
            }
        }
        return false;
    }
}
