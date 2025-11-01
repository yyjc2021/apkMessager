package p000X;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Scroller;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.widget.touch.ViewDragHelper$Callback;
import java.util.Arrays;

/* renamed from: X.JuG */
/* loaded from: classes8.dex */
public class C42035JuG {
    public float A00;
    public float A01;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public VelocityTracker A08;
    public View A09;
    public Scroller A0A;
    public Scroller A0B;
    public boolean A0C;
    public float[] A0D;
    public float[] A0E;
    public float[] A0F;
    public float[] A0G;
    public int[] A0H;
    public int[] A0I;
    public int[] A0J;
    public C40868JVu A0K;
    public final ViewGroup A0L;
    public final ViewDragHelper$Callback A0M;
    public int A02 = -1;
    public final Runnable A0N = new KTQ(this);

    public C42035JuG(Context context, ViewGroup viewGroup, ViewDragHelper$Callback viewDragHelper$Callback) {
        this.A0L = viewGroup;
        this.A0M = viewDragHelper$Callback;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.A04 = AbstractC36436HSr.A05(AbstractC36438HSt.A05(context), 20.0f);
        this.A07 = viewConfiguration.getScaledTouchSlop();
        this.A00 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.A01 = viewConfiguration.getScaledMinimumFlingVelocity();
        Scroller scroller = new Scroller(context);
        this.A0B = scroller;
        this.A0A = scroller;
        this.A0K = new C40868JVu(this);
    }

    private int A00(int i, int i2, int i3) {
        int width = this.A0L.getWidth();
        if (i == 0) {
            return 0;
        }
        float fAbs = Math.abs(i);
        float f = width / 2;
        float fSin = f + (((float) Math.sin((float) ((Math.min(1.0f, fAbs / width) - 0.5f) * 0.4712389167638204d))) * f);
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? AbstractC36435HSq.A0A(Math.abs(fSin / iAbs), 1000.0f) * 4 : (int) (((fAbs / i3) + 1.0f) * 256.0f), 600);
    }

    private void A01() {
        VelocityTracker velocityTracker = this.A08;
        float f = this.A00;
        velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, f);
        this.A08.getXVelocity(this.A02);
        float f2 = this.A01;
        float yVelocity = this.A08.getYVelocity(this.A02);
        float fAbs = Math.abs(yVelocity);
        if (fAbs < f2) {
            f = 0.0f;
        } else if (fAbs <= f) {
            f = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f = -f;
        }
        A05(this, f);
    }

    private void A02(int i) {
        float[] fArr = this.A0D;
        if (fArr == null || fArr.length <= i) {
            return;
        }
        fArr[i] = 0.0f;
        this.A0E[i] = 0.0f;
        this.A0F[i] = 0.0f;
        this.A0G[i] = 0.0f;
        this.A0J[i] = 0;
        this.A0H[i] = 0;
        this.A0I[i] = 0;
        this.A06 = ((1 << i) ^ (-1)) & this.A06;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A03(int i, float f, float f2) {
        float[] fArr = this.A0D;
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
                float[] fArr6 = this.A0E;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.A0F;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.A0G;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.A0J;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.A0H;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.A0I;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.A0D = fArr2;
            fArr = fArr2;
            this.A0E = fArr3;
            this.A0F = fArr4;
            this.A0G = fArr5;
            this.A0J = iArr;
            this.A0H = iArr2;
            this.A0I = iArr3;
        }
        this.A0F[i] = f;
        fArr[i] = f;
        float[] fArr9 = this.A0E;
        this.A0G[i] = f2;
        fArr9[i] = f2;
        int[] iArr7 = this.A0J;
        int i3 = (int) f;
        int i4 = (int) f2;
        ViewGroup viewGroup = this.A0L;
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
        this.A06 |= 1 << i;
    }

    private void A04(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (A07(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.A0F[pointerId] = x;
                this.A0G[pointerId] = y;
            }
        }
    }

    public static void A05(C42035JuG c42035JuG, float f) {
        c42035JuG.A0C = true;
        View view = c42035JuG.A09;
        if (view != null) {
            c42035JuG.A0M.A01(view, f);
        }
        c42035JuG.A0C = false;
        if (c42035JuG.A03 == 1) {
            c42035JuG.A0D(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(C42035JuG c42035JuG, int i, int i2, int i3) {
        InterfaceC44231KtD interfaceC44231KtD;
        int iB6c;
        EnumC39713Iti enumC39713Iti;
        int left = c42035JuG.A09.getLeft();
        int top = c42035JuG.A09.getTop();
        if (i2 != 0) {
            c42035JuG.A09.offsetLeftAndRight(-left);
        }
        if (i3 != 0) {
            ViewDragHelper$Callback viewDragHelper$Callback = c42035JuG.A0M;
            View view = c42035JuG.A09;
            if (viewDragHelper$Callback instanceof C39271Il0) {
                C24750yX.A0G(view, 0);
                SlidingViewGroup slidingViewGroup = ((C39271Il0) viewDragHelper$Callback).A00;
                if (slidingViewGroup.A0I != null) {
                    int height = slidingViewGroup.getHeight();
                    InterfaceC44231KtD[] interfaceC44231KtDArr = slidingViewGroup.A0I;
                    InterfaceC44231KtD interfaceC44231KtD2 = null;
                    if (interfaceC44231KtDArr != null) {
                        interfaceC44231KtD = null;
                        for (InterfaceC44231KtD interfaceC44231KtD3 : interfaceC44231KtDArr) {
                            if (interfaceC44231KtD2 == null) {
                                interfaceC44231KtD2 = interfaceC44231KtD3;
                            } else {
                                if (interfaceC44231KtD3 != null) {
                                    int iB6c2 = interfaceC44231KtD3.B6c(view, height);
                                    if (iB6c2 >= (interfaceC44231KtD != null ? interfaceC44231KtD.B6c(view, height) : Integer.MAX_VALUE)) {
                                        if (iB6c2 > interfaceC44231KtD2.B6c(view, height)) {
                                            interfaceC44231KtD2 = interfaceC44231KtD3;
                                        }
                                    }
                                }
                            }
                            interfaceC44231KtD = interfaceC44231KtD3;
                        }
                        if (interfaceC44231KtD2 != null) {
                            iB6c = slidingViewGroup.A0G ? interfaceC44231KtD2.B6c(view, height) : height - slidingViewGroup.A04;
                        }
                        int iB6c3 = interfaceC44231KtD == null ? interfaceC44231KtD.B6c(view, height) : i;
                        enumC39713Iti = slidingViewGroup.A09;
                        if (enumC39713Iti != null) {
                            i = enumC39713Iti instanceof I0K ? height - i : i + view.getMeasuredHeight();
                        }
                        i = (int) Math.max(iB6c3, Math.min(iB6c, i));
                        if (!slidingViewGroup.A0G) {
                            slidingViewGroup.postInvalidate();
                        }
                        if (enumC39713Iti != null) {
                            i = enumC39713Iti instanceof I0K ? height - i : i - view.getMeasuredHeight();
                        }
                    } else {
                        interfaceC44231KtD = null;
                    }
                    iB6c = i;
                    if (interfaceC44231KtD == null) {
                    }
                    enumC39713Iti = slidingViewGroup.A09;
                    if (enumC39713Iti != null) {
                    }
                    i = (int) Math.max(iB6c3, Math.min(iB6c, i));
                    if (!slidingViewGroup.A0G) {
                    }
                    if (enumC39713Iti != null) {
                    }
                }
            }
            c42035JuG.A09.offsetTopAndBottom(i - top);
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        c42035JuG.A0M.A00(c42035JuG.A09);
    }

    private boolean A07(int i) {
        if (((1 << i) & this.A06) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", AbstractC10760Rg.A0i("Ignoring pointerId=", " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.", i));
        return false;
    }

    private boolean A08(View view, int i) {
        if (view == this.A09 && this.A02 == i) {
            return true;
        }
        if (view == null) {
            return false;
        }
        this.A02 = i;
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.A0L;
        if (parent == viewGroup) {
            this.A09 = view;
            this.A02 = i;
            A0D(1);
            return true;
        }
        C18960nH.A0N("ViewDragHelper", "The passed in childView (%s).", view);
        C18960nH.A0N("ViewDragHelper", "The parent of the childView (%s).", view.getParent());
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            C18960nH.A0N("ViewDragHelper", "The child of the parentView at index:%d (%s).", Integer.valueOf(i2), viewGroup.getChildAt(i2));
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
        sbA0k.append(viewGroup);
        throw AnonymousClass001.A0M(")", sbA0k);
    }

    public static boolean A09(C42035JuG c42035JuG, int i, int i2, int i3, int i4) {
        int iA00 = i4;
        int left = c42035JuG.A09.getLeft();
        int top = c42035JuG.A09.getTop();
        int i5 = -left;
        int i6 = i - top;
        if (i5 == 0 && i6 == 0) {
            c42035JuG.A0B.abortAnimation();
            c42035JuG.A0D(0);
            return false;
        }
        if (i4 < 0) {
            int i7 = (int) c42035JuG.A01;
            int i8 = (int) c42035JuG.A00;
            int i9 = i8;
            int iAbs = Math.abs(i2);
            if (iAbs < i7) {
                i2 = 0;
            } else if (iAbs > i8) {
                if (i2 <= 0) {
                    i9 = -i8;
                }
                i2 = i9;
            }
            int iAbs2 = Math.abs(i3);
            if (iAbs2 < i7) {
                i3 = 0;
            } else if (iAbs2 > i8) {
                if (i3 <= 0) {
                    i8 = -i8;
                }
                i3 = i8;
            }
            int iAbs3 = Math.abs(i5);
            int iAbs4 = Math.abs(i6);
            int iAbs5 = Math.abs(i2);
            int iAbs6 = Math.abs(i3);
            int i10 = iAbs5 + iAbs6;
            float f = iAbs3;
            float f2 = iAbs3 + iAbs4;
            float f3 = f2;
            if (i2 != 0) {
                f = iAbs5;
                f2 = i10;
            }
            float f4 = f / f2;
            float f5 = iAbs4;
            if (i3 != 0) {
                f5 = iAbs6;
                f3 = i10;
            }
            iA00 = (int) ((c42035JuG.A00(i5, i2, 0) * f4) + (c42035JuG.A00(i6, i3, (c42035JuG.A0M instanceof C39271Il0 ? ((C39271Il0) r4).A00 : ((C39272Il1) r4).A00).getHeight()) * (f5 / f3)));
        }
        c42035JuG.A0B.startScroll(left, top, i5, i6, iA00);
        c42035JuG.A05 = top + i6;
        c42035JuG.A0D(2);
        return true;
    }

    public int A0A(int i) {
        this.A0B.abortAnimation();
        this.A0B.fling(0, 0, 0, i, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        int finalY = this.A0B.getFinalY();
        this.A0B.abortAnimation();
        return finalY;
    }

    public void A0B() {
        A0C();
        if (this.A03 == 2) {
            this.A0B.getCurrX();
            this.A0B.getCurrY();
            this.A0B.abortAnimation();
            this.A0B.getCurrX();
            this.A0B.getCurrY();
            this.A0M.A00(this.A09);
        }
        A0D(0);
    }

    public void A0C() {
        this.A02 = -1;
        float[] fArr = this.A0D;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.A0E, 0.0f);
            Arrays.fill(this.A0F, 0.0f);
            Arrays.fill(this.A0G, 0.0f);
            Arrays.fill(this.A0J, 0);
            Arrays.fill(this.A0H, 0);
            Arrays.fill(this.A0I, 0);
            this.A06 = 0;
        }
        VelocityTracker velocityTracker = this.A08;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.A08 = null;
        }
    }

    public void A0D(int i) {
        SlidingViewGroup slidingViewGroup;
        View viewA0N;
        AbstractC40271J7q abstractC40271J7q;
        if (this.A03 != i) {
            this.A03 = i;
            ViewDragHelper$Callback viewDragHelper$Callback = this.A0M;
            if (!(viewDragHelper$Callback instanceof C39271Il0) || (viewA0N = AbstractC36436HSr.A0N((slidingViewGroup = ((C39271Il0) viewDragHelper$Callback).A00))) == null || !viewA0N.isLaidOut() || (abstractC40271J7q = slidingViewGroup.A07) == null) {
                if (i != 0) {
                    return;
                }
            } else {
                if (i != 0) {
                    if (i != 1) {
                        if (abstractC40271J7q instanceof I0I) {
                            ((I0I) abstractC40271J7q).A01.A0K = false;
                            return;
                        }
                        return;
                    } else {
                        if (abstractC40271J7q instanceof I0H) {
                            AbstractC1072652a.A01(((I0H) abstractC40271J7q).A00.A0O);
                            return;
                        }
                        return;
                    }
                }
                InterfaceC44231KtD interfaceC44231KtDA01 = SlidingViewGroup.A01(slidingViewGroup);
                slidingViewGroup.A06 = interfaceC44231KtDA01;
                AbstractC40271J7q abstractC40271J7q2 = slidingViewGroup.A07;
                if (abstractC40271J7q2 != null) {
                    abstractC40271J7q2.A01(interfaceC44231KtDA01);
                }
                slidingViewGroup.requestLayout();
            }
            this.A09 = null;
        }
    }

    public void A0E(int i, int i2) {
        if (!this.A0C) {
            throw AnonymousClass001.A0P("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        }
        A09(this, i, (int) this.A08.getXVelocity(this.A02), (int) this.A08.getYVelocity(this.A02), i2);
    }

    public void A0F(MotionEvent motionEvent) {
        int pointerId;
        View viewA00;
        int iFindPointerIndex;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            A0C();
        }
        VelocityTracker velocityTrackerObtain = this.A08;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.A08 = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        int i = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.A03 != 1) {
                        if (this.A0D == null || this.A0E == null) {
                            A03(motionEvent.getPointerId(0), motionEvent.getX(), motionEvent.getY());
                        }
                        int pointerCount = motionEvent.getPointerCount();
                        while (i < pointerCount) {
                            int pointerId2 = motionEvent.getPointerId(i);
                            if (A07(pointerId2)) {
                                float x = motionEvent.getX(i);
                                float y = motionEvent.getY(i);
                                float f = y - this.A0E[pointerId2];
                                if (this.A03 == 1) {
                                    break;
                                }
                                View viewA002 = this.A0K.A00(this.A0L, (int) x, (int) y);
                                if (viewA002 != null) {
                                    ViewDragHelper$Callback viewDragHelper$Callback = this.A0M;
                                    if ((viewDragHelper$Callback instanceof C39271Il0 ? ((C39271Il0) viewDragHelper$Callback).A00 : ((C39272Il1) viewDragHelper$Callback).A00).getHeight() > 0 && Math.abs(f) > this.A07 && A08(viewA002, pointerId2)) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i++;
                        }
                    } else {
                        if (!A07(this.A02) || (iFindPointerIndex = motionEvent.findPointerIndex(this.A02)) == -1) {
                            return;
                        }
                        float x2 = motionEvent.getX(iFindPointerIndex);
                        float y2 = motionEvent.getY(iFindPointerIndex);
                        float[] fArr = this.A0F;
                        int i2 = this.A02;
                        int i3 = (int) (x2 - fArr[i2]);
                        int i4 = (int) (y2 - this.A0G[i2]);
                        this.A09.getLeft();
                        A06(this, this.A09.getTop() + i4, i3, i4);
                    }
                    A04(motionEvent);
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
                                        View viewA003 = this.A0K.A00(this.A0L, (int) motionEvent.getX(i), (int) motionEvent.getY(i));
                                        View view = this.A09;
                                        if (viewA003 == view && A08(view, pointerId4)) {
                                            if (this.A02 == -1) {
                                                break;
                                            }
                                        }
                                    }
                                    i++;
                                }
                                A01();
                            }
                            A02(pointerId3);
                            return;
                        }
                        return;
                    }
                    pointerId = motionEvent.getPointerId(actionIndex);
                    float x3 = motionEvent.getX(actionIndex);
                    float y3 = motionEvent.getY(actionIndex);
                    A03(pointerId, x3, y3);
                    if (this.A03 == 0) {
                        viewA00 = this.A0K.A00(this.A0L, (int) x3, (int) y3);
                    } else {
                        int i5 = (int) x3;
                        int i6 = (int) y3;
                        View view2 = this.A09;
                        if (view2 == null || i5 < view2.getLeft() || i5 >= view2.getRight() || i6 < view2.getTop() || i6 >= view2.getBottom()) {
                            return;
                        } else {
                            viewA00 = this.A09;
                        }
                    }
                } else if (this.A03 == 1) {
                    A05(this, 0.0f);
                }
            } else if (this.A03 == 1) {
                A01();
            }
            A0C();
            return;
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        pointerId = motionEvent.getPointerId(0);
        viewA00 = this.A0K.A00(this.A0L, (int) x4, (int) y4);
        A03(pointerId, x4, y4);
        A08(viewA00, pointerId);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0G() {
        if (this.A03 == 2) {
            if (this.A09 == null) {
                return false;
            }
            boolean zComputeScrollOffset = this.A0B.computeScrollOffset();
            this.A0B.getCurrX();
            int currY = this.A0B.getCurrY();
            this.A09.getLeft();
            int iA0N = AbstractC36435HSq.A0N(this.A09, currY);
            if (iA0N > 0) {
                currY = Math.min(currY, this.A05);
            } else if (iA0N < 0) {
                currY = Math.max(currY, this.A05);
            }
            this.A09.getLeft();
            int iA0N2 = AbstractC36435HSq.A0N(this.A09, currY);
            if (iA0N2 != 0) {
                this.A09.offsetTopAndBottom(iA0N2);
                this.A0M.A00(this.A09);
            }
            if (!zComputeScrollOffset) {
                this.A0L.post(this.A0N);
            } else if (currY == this.A05) {
                this.A0B.abortAnimation();
                if (!this.A0B.isFinished()) {
                }
            }
        }
        return this.A03 == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00fb A[PHI: r1 r6
      0x00fb: PHI (r1v4 android.view.View) = (r1v3 android.view.View), (r1v14 android.view.View) binds: [B:125:0x00f9, B:94:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r6v1 int) = (r6v0 int), (r6v3 int) binds: [B:125:0x00f9, B:94:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0H(MotionEvent motionEvent) {
        int pointerId;
        View viewA00;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            A0C();
        }
        VelocityTracker velocityTrackerObtain = this.A08;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.A08 = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            pointerId = motionEvent.getPointerId(0);
            A03(pointerId, x, y);
            viewA00 = this.A0K.A00(this.A0L, (int) x, (int) y);
            if (viewA00 == this.A09 && this.A03 == 2) {
            }
        } else if (actionMasked == 1) {
            A0C();
        } else if (actionMasked == 2) {
            if (this.A0D == null || this.A0E == null) {
                A03(motionEvent.getPointerId(0), motionEvent.getX(), motionEvent.getY());
            }
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 0; i < pointerCount; i++) {
                int pointerId2 = motionEvent.getPointerId(i);
                if (A07(pointerId2)) {
                    motionEvent.getX(i);
                    float y2 = motionEvent.getY(i);
                    float[] fArr = this.A0D;
                    float[] fArr2 = this.A0E;
                    float f = y2 - fArr2[pointerId2];
                    if (this.A03 == 1) {
                        break;
                    }
                    View viewA002 = this.A0K.A00(this.A0L, (int) fArr[pointerId2], (int) fArr2[pointerId2]);
                    if (viewA002 != null) {
                        ViewDragHelper$Callback viewDragHelper$Callback = this.A0M;
                        if ((viewDragHelper$Callback instanceof C39271Il0 ? ((C39271Il0) viewDragHelper$Callback).A00 : ((C39272Il1) viewDragHelper$Callback).A00).getHeight() > 0 && Math.abs(f) > this.A07 && A08(viewA002, pointerId2)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            A04(motionEvent);
        } else if (actionMasked != 3) {
            if (actionMasked == 5) {
                pointerId = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y3 = motionEvent.getY(actionIndex);
                A03(pointerId, x2, y3);
                int i2 = this.A03;
                if (i2 != 0 && i2 == 2 && (viewA00 = this.A0K.A00(this.A0L, (int) x2, (int) y3)) == this.A09) {
                    A08(viewA00, pointerId);
                }
            } else if (actionMasked == 6) {
                A02(motionEvent.getPointerId(actionIndex));
            }
        }
        return this.A03 == 1;
    }
}
