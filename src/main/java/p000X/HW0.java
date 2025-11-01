package p000X;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class HW0 {
    public static final Interpolator A0L = new HZK();
    public float A00;
    public float A01;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public View A07;
    public boolean A08;
    public float[] A09;
    public float[] A0A;
    public float[] A0B;
    public float[] A0C;
    public int[] A0D;
    public int[] A0E;
    public int[] A0F;
    public VelocityTracker A0G;
    public OverScroller A0H;
    public final ViewGroup A0I;
    public final JBA A0J;
    public int A02 = -1;
    public final Runnable A0K = new HZJ(this);

    public HW0(Context context, ViewGroup viewGroup, JBA jba) {
        if (jba == null) {
            throw AnonymousClass001.A0L("Callback may not be null");
        }
        this.A0I = viewGroup;
        this.A0J = jba;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.A04 = AbstractC36436HSr.A05(AbstractC36438HSt.A05(context), 20.0f);
        this.A06 = viewConfiguration.getScaledTouchSlop();
        this.A00 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.A01 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.A0H = new OverScroller(context, A0L);
    }

    private int A00(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.A0I.getWidth();
        float fAbs = Math.abs(i);
        float f = width / 2;
        float fSin = f + (((float) Math.sin((Math.min(1.0f, fAbs / width) - 0.5f) * 0.47123894f)) * f);
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? AbstractC36435HSq.A0A(Math.abs(fSin / iAbs), 1000.0f) * 4 : (int) (((fAbs / i3) + 1.0f) * 256.0f), 600);
    }

    private View A01(int i, int i2) {
        ViewGroup viewGroup = this.A0I;
        int childCount = viewGroup.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return null;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
    }

    private void A02() {
        this.A02 = -1;
        float[] fArr = this.A09;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.A0A, 0.0f);
            Arrays.fill(this.A0B, 0.0f);
            Arrays.fill(this.A0C, 0.0f);
            Arrays.fill(this.A0F, 0);
            Arrays.fill(this.A0D, 0);
            Arrays.fill(this.A0E, 0);
            this.A05 = 0;
        }
        VelocityTracker velocityTracker = this.A0G;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.A0G = null;
        }
    }

    private void A03() {
        VelocityTracker velocityTracker = this.A0G;
        float f = this.A00;
        velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, f);
        float xVelocity = this.A0G.getXVelocity(this.A02);
        float f2 = this.A01;
        float f3 = f;
        float fAbs = Math.abs(xVelocity);
        if (fAbs < f2) {
            f3 = 0.0f;
        } else if (fAbs <= f) {
            f3 = xVelocity;
        } else if (xVelocity <= 0.0f) {
            f3 = -f;
        }
        float yVelocity = this.A0G.getYVelocity(this.A02);
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f2) {
            f = 0.0f;
        } else if (fAbs2 <= f) {
            f = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f = -f;
        }
        this.A08 = true;
        this.A0J.A04(this.A07, f3, f);
        this.A08 = false;
        if (this.A03 == 1) {
            A0B(0);
        }
    }

    private void A04(int i) {
        float[] fArr = this.A09;
        if (fArr != null) {
            int i2 = this.A05;
            int i3 = 1 << i;
            if ((i3 & i2) != 0) {
                fArr[i] = 0.0f;
                this.A0A[i] = 0.0f;
                this.A0B[i] = 0.0f;
                this.A0C[i] = 0.0f;
                this.A0F[i] = 0;
                this.A0D[i] = 0;
                this.A0E[i] = 0;
                this.A05 = (i3 ^ (-1)) & i2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A05(int i, float f, float f2) {
        float[] fArr = this.A09;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.A0A;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.A0B;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.A0C;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.A0F;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.A0D;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.A0E;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.A09 = fArr2;
            fArr = fArr2;
            this.A0A = fArr3;
            this.A0B = fArr4;
            this.A0C = fArr5;
            this.A0F = iArr;
            this.A0D = iArr2;
            this.A0E = iArr3;
        }
        this.A0B[i] = f;
        fArr[i] = f;
        float[] fArr9 = this.A0A;
        this.A0C[i] = f2;
        fArr9[i] = f2;
        int[] iArr7 = this.A0F;
        int i3 = (int) f;
        int i4 = (int) f2;
        ViewGroup viewGroup = this.A0I;
        int left = viewGroup.getLeft();
        int i5 = this.A04;
        boolean zA1W = AbstractC22357AkI.A1W(i3, left + i5);
        int i6 = zA1W;
        if (i4 < viewGroup.getTop() + i5) {
            i6 = (zA1W ? 1 : 0) | 4;
        }
        int i7 = i6;
        if (i3 > viewGroup.getRight() - i5) {
            i7 = (i6 == true ? 1 : 0) | 2;
        }
        int i8 = i7;
        if (i4 > viewGroup.getBottom() - i5) {
            i8 = (i7 == true ? 1 : 0) | 8;
        }
        iArr7[i] = i8;
        this.A05 |= 1 << i;
    }

    private void A06(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (A07(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.A0B[pointerId] = x;
                this.A0C[pointerId] = y;
            }
        }
    }

    private boolean A07(int i) {
        if (((1 << i) & this.A05) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", AbstractC10760Rg.A0i("Ignoring pointerId=", " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.", i));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08(View view, float f, float f2) {
        float fAbs;
        int i;
        if (view == null) {
            return false;
        }
        JBA jba = this.A0J;
        boolean zA1T = C18O.A1T(jba instanceof C37422HqN ? view.getWidth() : 0);
        boolean zA1T2 = C18O.A1T(jba.A00());
        if (zA1T) {
            if (zA1T2) {
                fAbs = (f * f) + (f2 * f2);
                int i2 = this.A06;
                i = i2 * i2;
                return fAbs <= ((float) i);
            }
            fAbs = Math.abs(f);
        } else {
            if (!zA1T2) {
                return false;
            }
            fAbs = Math.abs(f2);
        }
        i = this.A06;
        if (fAbs <= ((float) i)) {
        }
    }

    private boolean A09(View view, int i) {
        if (view == this.A07 && this.A02 == i) {
            return true;
        }
        if (view == null || !this.A0J.A06(view, i)) {
            return false;
        }
        this.A02 = i;
        A0D(view, i);
        return true;
    }

    public static boolean A0A(HW0 hw0, int i, int i2, int i3, int i4) {
        int i5 = i4;
        int i6 = i3;
        int left = hw0.A07.getLeft();
        int top = hw0.A07.getTop();
        int i7 = i - left;
        int i8 = i2 - top;
        if (i7 == 0 && i8 == 0) {
            hw0.A0H.abortAnimation();
            hw0.A0B(0);
            return false;
        }
        View view = hw0.A07;
        int i9 = (int) hw0.A01;
        int i10 = (int) hw0.A00;
        int i11 = i10;
        int iAbs = Math.abs(i6);
        if (iAbs < i9) {
            i6 = 0;
        } else if (iAbs > i10) {
            if (i3 <= 0) {
                i11 = -i10;
            }
            i6 = i11;
        }
        int iAbs2 = Math.abs(i5);
        if (iAbs2 < i9) {
            i5 = 0;
        } else if (iAbs2 > i10) {
            if (i4 <= 0) {
                i10 = -i10;
            }
            i5 = i10;
        }
        int iAbs3 = Math.abs(i7);
        int iAbs4 = Math.abs(i8);
        int iAbs5 = Math.abs(i6);
        int iAbs6 = Math.abs(i5);
        int i12 = iAbs5 + iAbs6;
        float f = iAbs3;
        float f2 = iAbs3 + iAbs4;
        float f3 = f2;
        if (i6 != 0) {
            f = iAbs5;
            f2 = i12;
        }
        float f4 = f / f2;
        float f5 = iAbs4;
        if (i5 != 0) {
            f5 = iAbs6;
            f3 = i12;
        }
        float f6 = f5 / f3;
        hw0.A0H.startScroll(left, top, i7, i8, (int) ((hw0.A00(i7, i6, hw0.A0J instanceof C37422HqN ? view.getWidth() : 0) * f4) + (hw0.A00(i8, i5, r2.A00()) * f6)));
        hw0.A0B(2);
        return true;
    }

    public void A0B(int i) {
        this.A0I.removeCallbacks(this.A0K);
        if (this.A03 != i) {
            this.A03 = i;
            this.A0J.A03(i);
            if (this.A03 == 0) {
                this.A07 = null;
            }
        }
    }

    public void A0C(MotionEvent motionEvent) {
        int pointerId;
        View viewA01;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            A02();
        }
        VelocityTracker velocityTrackerObtain = this.A0G;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.A0G = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        int i = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.A03 != 1) {
                        int pointerCount = motionEvent.getPointerCount();
                        while (i < pointerCount) {
                            int pointerId2 = motionEvent.getPointerId(i);
                            if (A07(pointerId2)) {
                                float x = motionEvent.getX(i);
                                float y = motionEvent.getY(i);
                                float f = x - this.A09[pointerId2];
                                float f2 = y - this.A0A[pointerId2];
                                if (this.A03 == 1) {
                                    break;
                                }
                                View viewA012 = A01((int) x, (int) y);
                                if (A08(viewA012, f, f2) && A09(viewA012, pointerId2)) {
                                    break;
                                }
                            }
                            i++;
                        }
                    } else {
                        if (!A07(this.A02)) {
                            return;
                        }
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.A02);
                        float x2 = motionEvent.getX(iFindPointerIndex);
                        float y2 = motionEvent.getY(iFindPointerIndex);
                        float[] fArr = this.A0B;
                        int i2 = this.A02;
                        int i3 = (int) (x2 - fArr[i2]);
                        int i4 = (int) (y2 - this.A0C[i2]);
                        int left = this.A07.getLeft() + i3;
                        int top = this.A07.getTop() + i4;
                        int left2 = this.A07.getLeft();
                        int top2 = this.A07.getTop();
                        if (i3 != 0) {
                            left = this.A0J.A01(this.A07, left);
                            this.A07.offsetLeftAndRight(left - left2);
                        }
                        if (i4 != 0) {
                            top = this.A0J.A02(this.A07, top);
                            this.A07.offsetTopAndBottom(top - top2);
                        }
                        if (i3 != 0 || i4 != 0) {
                            this.A0J.A05(this.A07, left, top);
                        }
                    }
                    A06(motionEvent);
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked == 6) {
                            int pointerId3 = motionEvent.getPointerId(actionIndex);
                            if (this.A03 == 1 && pointerId3 == this.A02) {
                                int pointerCount2 = motionEvent.getPointerCount();
                                while (true) {
                                    if (i >= pointerCount2) {
                                        break;
                                    }
                                    int pointerId4 = motionEvent.getPointerId(i);
                                    if (pointerId4 != this.A02) {
                                        View viewA013 = A01((int) motionEvent.getX(i), (int) motionEvent.getY(i));
                                        View view = this.A07;
                                        if (viewA013 == view && A09(view, pointerId4)) {
                                            if (this.A02 == -1) {
                                                break;
                                            }
                                        }
                                    }
                                    i++;
                                }
                                A03();
                            }
                            A04(pointerId3);
                            return;
                        }
                        return;
                    }
                    pointerId = motionEvent.getPointerId(actionIndex);
                    float x3 = motionEvent.getX(actionIndex);
                    float y3 = motionEvent.getY(actionIndex);
                    A05(pointerId, x3, y3);
                    int i5 = (int) x3;
                    int i6 = (int) y3;
                    if (this.A03 == 0) {
                        viewA01 = A01(i5, i6);
                    } else {
                        View view2 = this.A07;
                        if (view2 == null || i5 < view2.getLeft() || i5 >= view2.getRight() || i6 < view2.getTop() || i6 >= view2.getBottom()) {
                            return;
                        } else {
                            viewA01 = this.A07;
                        }
                    }
                } else if (this.A03 == 1) {
                    this.A08 = true;
                    this.A0J.A04(this.A07, 0.0f, 0.0f);
                    this.A08 = false;
                    if (this.A03 == 1) {
                        A0B(0);
                    }
                }
            } else if (this.A03 == 1) {
                A03();
            }
            A02();
            return;
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        pointerId = motionEvent.getPointerId(0);
        viewA01 = A01((int) x4, (int) y4);
        A05(pointerId, x4, y4);
        A09(viewA01, pointerId);
    }

    public void A0D(View view, int i) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.A0I;
        if (parent != viewGroup) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
            sbA0k.append(viewGroup);
            throw AnonymousClass001.A0M(")", sbA0k);
        }
        this.A07 = view;
        this.A02 = i;
        JBA jba = this.A0J;
        if (jba instanceof C37422HqN) {
            C37422HqN c37422HqN = (C37422HqN) jba;
            c37422HqN.A00 = i;
            c37422HqN.A01 = view.getLeft();
            ViewParent parent2 = view.getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
        }
        A0B(1);
    }

    public boolean A0E() {
        if (this.A03 == 2) {
            OverScroller overScroller = this.A0H;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.A07.getLeft();
            int top = currY - this.A07.getTop();
            if (left != 0) {
                this.A07.offsetLeftAndRight(left);
            }
            if (top != 0) {
                this.A07.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.A0J.A05(this.A07, currX, currY);
            }
            if (!zComputeScrollOffset) {
                this.A0I.post(this.A0K);
            } else if (currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                this.A0I.post(this.A0K);
            }
        }
        return this.A03 == 2;
    }

    public boolean A0F(int i, int i2) {
        if (this.A08) {
            return A0A(this, i, i2, (int) this.A0G.getXVelocity(this.A02), (int) this.A0G.getYVelocity(this.A02));
        }
        throw AnonymousClass001.A0P("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0G(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        View viewA01;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            A02();
        }
        VelocityTracker velocityTrackerObtain = this.A0G;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.A0G = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            z = false;
            int pointerId = motionEvent.getPointerId(0);
            A05(pointerId, x, y);
            View viewA012 = A01((int) x, (int) y);
            if (viewA012 == this.A07 && this.A03 == 2) {
                A09(viewA012, pointerId);
            }
        } else if (actionMasked == 1) {
            A02();
            z = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        float x2 = motionEvent.getX(actionIndex);
                        float y2 = motionEvent.getY(actionIndex);
                        A05(pointerId2, x2, y2);
                        int i = this.A03;
                        if (i != 0 && i == 2 && (viewA01 = A01((int) x2, (int) y2)) == this.A07) {
                            A09(viewA01, pointerId2);
                        }
                    } else if (actionMasked == 6) {
                        A04(motionEvent.getPointerId(actionIndex));
                    }
                }
            } else if (this.A09 != null && this.A0A != null) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i2 = 0; i2 < pointerCount; i2++) {
                    int pointerId3 = motionEvent.getPointerId(i2);
                    if (A07(pointerId3)) {
                        float x3 = motionEvent.getX(i2);
                        float y3 = motionEvent.getY(i2);
                        float f = x3 - this.A09[pointerId3];
                        float f2 = y3 - this.A0A[pointerId3];
                        View viewA013 = A01((int) x3, (int) y3);
                        if (viewA013 != null && A08(viewA013, f, f2)) {
                            z2 = true;
                            int left = viewA013.getLeft();
                            JBA jba = this.A0J;
                            int iA01 = jba.A01(viewA013, ((int) f) + left);
                            int top = viewA013.getTop();
                            int iA02 = jba.A02(viewA013, ((int) f2) + top);
                            int width = jba instanceof C37422HqN ? viewA013.getWidth() : 0;
                            int iA00 = jba.A00();
                            if ((width != 0 && (width <= 0 || iA01 != left)) || (iA00 != 0 && (iA00 <= 0 || iA02 != top))) {
                                break;
                                break;
                            }
                            break;
                        }
                        z2 = false;
                        if (this.A03 == 1 || (z2 && A09(viewA013, pointerId3))) {
                            break;
                        }
                    }
                }
                A06(motionEvent);
            }
            z = false;
        }
        if (this.A03 == 1) {
            return true;
        }
        return z;
    }
}
