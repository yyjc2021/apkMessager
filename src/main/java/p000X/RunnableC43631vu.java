package p000X;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* renamed from: X.1vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC43631vu implements Runnable {
    public static final String __redex_internal_original_name = "RecyclerView$ViewFlinger";
    public Interpolator A00;
    public OverScroller A01;
    public int A02;
    public int A03;
    public boolean A04;
    public boolean A05;
    public final /* synthetic */ RecyclerView A06;

    public RunnableC43631vu(RecyclerView recyclerView) {
        this.A06 = recyclerView;
        Interpolator interpolator = RecyclerView.A1G;
        this.A00 = interpolator;
        this.A04 = false;
        this.A05 = false;
        this.A01 = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public void A00() {
        if (this.A04) {
            this.A05 = true;
            return;
        }
        RecyclerView recyclerView = this.A06;
        recyclerView.removeCallbacks(this);
        recyclerView.postOnAnimation(this);
    }

    public void A01(int i, int i2) {
        RecyclerView recyclerView = this.A06;
        recyclerView.A0y(2);
        this.A03 = 0;
        this.A02 = 0;
        Interpolator interpolator = this.A00;
        Interpolator interpolator2 = RecyclerView.A1G;
        if (interpolator != interpolator2) {
            this.A00 = interpolator2;
            this.A01 = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.A01.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        A00();
    }

    public void A02(Interpolator interpolator, int i, int i2, int i3) {
        int height;
        int iMin = i3;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            RecyclerView recyclerView = this.A06;
            if (z) {
                height = recyclerView.getWidth();
            } else {
                height = recyclerView.getHeight();
                iAbs = iAbs2;
            }
            iMin = Math.min((int) (((iAbs / height) + 1.0f) * 300.0f), 2000);
        }
        if (interpolator == null) {
            interpolator = RecyclerView.A1G;
        }
        if (this.A00 != interpolator) {
            this.A00 = interpolator;
            this.A01 = new OverScroller(this.A06.getContext(), interpolator);
        }
        this.A03 = 0;
        this.A02 = 0;
        this.A06.A0y(2);
        this.A01.startScroll(0, 0, i, i2, iMin);
        A00();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int iA03 = C0DX.A03(-365608472);
        RecyclerView recyclerView = this.A06;
        if (recyclerView.A0K == null) {
            recyclerView.removeCallbacks(this);
            this.A01.abortAnimation();
            i = 185966960;
        } else {
            this.A05 = false;
            this.A04 = true;
            recyclerView.A0p();
            OverScroller overScroller = this.A01;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i5 = currX - this.A02;
                int i6 = currY - this.A03;
                this.A02 = currX;
                this.A03 = currY;
                int iA06 = RecyclerView.A06(recyclerView.A09, recyclerView.A0A, i5, recyclerView.getWidth());
                int iA062 = RecyclerView.A06(recyclerView.A0B, recyclerView.A08, i6, recyclerView.getHeight());
                int[] iArr = recyclerView.A1A;
                iArr[0] = 0;
                iArr[1] = 0;
                if (RecyclerView.A07(recyclerView).A08(iArr, null, iA06, iA062, 1)) {
                    iA06 -= iArr[0];
                    iA062 -= iArr[1];
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.A10(iA06, iA062);
                }
                if (recyclerView.A0H != null) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                    recyclerView.A17(iA06, iArr, iA062);
                    i2 = iArr[0];
                    i3 = iArr[1];
                    iA06 -= i2;
                    iA062 -= i3;
                    C4O7 c4o7 = recyclerView.A0K.A06;
                    if (c4o7 != null && !c4o7.A04 && c4o7.A05) {
                        int iA00 = recyclerView.mState.A00();
                        if (iA00 == 0) {
                            c4o7.A02();
                        } else {
                            if (c4o7.A00 >= iA00) {
                                c4o7.A00 = iA00 - 1;
                            }
                            c4o7.A04(i2, i3);
                        }
                    }
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                if (!recyclerView.A15.isEmpty()) {
                    recyclerView.invalidate();
                }
                iArr[0] = 0;
                iArr[1] = 0;
                C07510Be.A02(RecyclerView.A07(recyclerView), null, iArr, i2, i3, iA06, iA062, 1);
                int i7 = iA06 - iArr[0];
                int i8 = iA062 - iArr[1];
                if (i2 != 0 || i3 != 0) {
                    recyclerView.A12(i2, i3);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i7 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i8 != 0));
                C4O7 c4o72 = recyclerView.A0K.A06;
                if ((c4o72 == null || !c4o72.A04) && z) {
                    if (recyclerView.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i7 < 0) {
                            i4 = -currVelocity;
                        } else {
                            i4 = 0;
                            if (i7 > 0) {
                                i4 = currVelocity;
                            }
                        }
                        if (i8 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i8 <= 0) {
                            currVelocity = 0;
                        }
                        if (i4 < 0) {
                            RecyclerView.A0T(recyclerView);
                            if (recyclerView.A09.isFinished()) {
                                recyclerView.A09.onAbsorb(-i4);
                            }
                        } else if (i4 > 0) {
                            RecyclerView.A0U(recyclerView);
                            if (recyclerView.A0A.isFinished()) {
                                recyclerView.A0A.onAbsorb(i4);
                            }
                        }
                        if (currVelocity < 0) {
                            RecyclerView.A0V(recyclerView);
                            if (recyclerView.A0B.isFinished()) {
                                recyclerView.A0B.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            RecyclerView.A0S(recyclerView);
                            if (recyclerView.A08.isFinished()) {
                                recyclerView.A08.onAbsorb(currVelocity);
                            }
                        }
                        if (i4 != 0 || currVelocity != 0) {
                            recyclerView.postInvalidateOnAnimation();
                        }
                    }
                    C43641vv c43641vv = recyclerView.A0F;
                    int[] iArr2 = c43641vv.A03;
                    if (iArr2 != null) {
                        Arrays.fill(iArr2, -1);
                    }
                    c43641vv.A00 = 0;
                } else {
                    A00();
                    C2Cr c2Cr = recyclerView.A0G;
                    if (c2Cr != null) {
                        c2Cr.A01(recyclerView, i2, i3);
                    }
                }
                if (Build.VERSION.SDK_INT >= 35) {
                    C5Xa.A00(recyclerView, Math.abs(overScroller.getCurrVelocity()));
                }
            }
            C4O7 c4o73 = recyclerView.A0K.A06;
            if (c4o73 != null && c4o73.A04) {
                c4o73.A04(0, 0);
            }
            this.A04 = false;
            if (this.A05) {
                recyclerView.removeCallbacks(this);
                recyclerView.postOnAnimation(this);
            } else {
                recyclerView.A0y(0);
                RecyclerView.A07(recyclerView).A03(1);
            }
            i = 809759386;
        }
        C0DX.A09(i, iA03);
    }
}
