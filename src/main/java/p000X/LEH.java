package p000X;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LEH extends ViewGroup {
    public int A00;
    public View A01;
    public C0B7 A02;
    public C47643Mlm A03;
    public InterfaceC50439OSs A04;
    public ORF A05;
    public ORF A06;
    public LF0 A07;
    public HashMap A08;
    public List A09;
    public List A0A;
    public Set A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public InterfaceC50439OSs[] A0J;
    public int A0K;
    public boolean A0L;
    public boolean A0M;

    public static InterfaceC50439OSs A00(View view, LEH leh, List list, int i, int i2) {
        int iAbs;
        if (leh.A0J == null || view == null || !view.isLaidOut()) {
            return null;
        }
        HashSet hashSetA0y = C18N.A0y(list);
        hashSetA0y.addAll(leh.A0B);
        int i3 = Integer.MAX_VALUE;
        InterfaceC50439OSs interfaceC50439OSs = null;
        for (InterfaceC50439OSs interfaceC50439OSs2 : leh.A0J) {
            if (!hashSetA0y.contains(interfaceC50439OSs2) && (iAbs = Math.abs(interfaceC50439OSs2.B6c(view, i2) - i)) < i3) {
                interfaceC50439OSs = interfaceC50439OSs2;
                i3 = iAbs;
            }
        }
        HashMap map = leh.A08;
        if (map != null) {
            if (!map.containsKey(interfaceC50439OSs)) {
                leh.A09 = null;
                leh.A05 = null;
                return interfaceC50439OSs;
            }
            leh.A09 = (List) leh.A08.get(interfaceC50439OSs);
            leh.A05 = leh.A06;
        }
        return interfaceC50439OSs;
    }

    private boolean A01(int i, int i2) {
        int iB6c;
        View view = this.A01;
        if (getNestedScrollAxes() == 1) {
            if (i2 != 0 && Math.abs(i) / Math.abs(i2) <= 0.7f) {
                return true;
            }
        } else if (view != null) {
            int height = getHeight();
            InterfaceC50439OSs[] interfaceC50439OSsArr = this.A0J;
            if (interfaceC50439OSsArr == null || interfaceC50439OSsArr.length <= 0) {
                iB6c = 0;
            } else {
                iB6c = height - interfaceC50439OSsArr[0].B6c(view, height);
                int length = this.A0J.length;
                for (int i3 = 1; i3 < length; i3++) {
                    iB6c = Math.min(iB6c, height - this.A0J[i3].B6c(view, height));
                }
            }
            if (view.getBottom() > height && view.getTop() > iB6c) {
                return true;
            }
        }
        return false;
    }

    public void A02(InterfaceC50439OSs interfaceC50439OSs, final int i, final boolean z) {
        final View view = this.A01;
        if (view != null) {
            this.A04 = interfaceC50439OSs;
            Runnable runnable = new Runnable() { // from class: X.LF4
                public static final String __redex_internal_original_name = "FoaSlidingViewGroup$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    LEH leh = this;
                    View view2 = view;
                    boolean z2 = z;
                    int i2 = i;
                    if (leh.A04 != null) {
                        int height = leh.getHeight();
                        int iB6c = height - leh.A04.B6c(view2, height);
                        LF0 lf0 = leh.A07;
                        int i3 = lf0.A03;
                        if (z2) {
                            view2.offsetTopAndBottom(iB6c - view2.getTop());
                            Iterator it = leh.A0A.iterator();
                            while (it.hasNext()) {
                                ((OXU) it.next()).CLC(view2, leh.getHeight());
                            }
                            return;
                        }
                        lf0.A08 = view2;
                        lf0.A02 = -1;
                        if (LF0.A07(lf0, iB6c, 0, i2)) {
                            leh.postInvalidateOnAnimation();
                            return;
                        }
                        List list = leh.A0A;
                        if (list.isEmpty() || i3 != 0) {
                            return;
                        }
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((OXU) it2.next()).CLH(view2, leh.A04);
                        }
                    }
                }
            };
            if (isLaidOut()) {
                runnable.run();
            } else {
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC22584Ao3(0, viewTreeObserver, runnable, this));
            }
        }
    }

    public void A03(InterfaceC50439OSs[] interfaceC50439OSsArr, boolean z) {
        InterfaceC50439OSs interfaceC50439OSsA00 = null;
        this.A0J = (InterfaceC50439OSs[]) Arrays.copyOf(interfaceC50439OSsArr, interfaceC50439OSsArr.length);
        InterfaceC50439OSs interfaceC50439OSsA002 = this.A04;
        if (interfaceC50439OSsA002 != null) {
            if (this.A01 != null) {
                int height = getHeight();
                List listEmptyList = Collections.emptyList();
                View view = this.A01;
                interfaceC50439OSsA00 = A00(view, this, listEmptyList, this.A04.B6c(view, height), height);
            }
            this.A04 = interfaceC50439OSsA00;
            interfaceC50439OSsA002 = interfaceC50439OSsA00;
        }
        if (z) {
            if (interfaceC50439OSsA002 == null) {
                List listEmptyList2 = Collections.emptyList();
                View view2 = this.A01;
                if (view2 == null || !view2.isLaidOut()) {
                    return;
                }
                int height2 = getHeight();
                interfaceC50439OSsA002 = A00(view2, this, listEmptyList2, height2 - view2.getTop(), height2);
                if (interfaceC50439OSsA002 == null) {
                    return;
                }
            }
            A02(interfaceC50439OSsA002, this.A00, false);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw AnonymousClass001.A0P("FoaSlidingViewGroup only supports a single child");
        }
        if (this.A0K > 0) {
            view.setTop(getHeight() - this.A0K);
        }
        this.A0K = 0;
        super.addView(view, i, layoutParams);
        this.A01 = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0050  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void computeScroll() {
        LF0 lf0 = this.A07;
        if (lf0.A03 == 2) {
            if (lf0.A08 == null) {
                return;
            }
            boolean zComputeScrollOffset = lf0.A0B.computeScrollOffset();
            int currY = lf0.A0B.getCurrY();
            int top = currY - lf0.A08.getTop();
            if (top > 0) {
                currY = Math.min(currY, lf0.A04);
            } else if (top < 0) {
                currY = Math.max(currY, lf0.A04);
            }
            int top2 = currY - lf0.A08.getTop();
            if (top2 != 0) {
                lf0.A08.offsetTopAndBottom(top2);
                lf0.A0C.A00(lf0.A08);
            }
            if (!zComputeScrollOffset) {
                lf0.A09.post(lf0.A0D);
            } else if (currY == lf0.A04) {
                lf0.A0B.abortAnimation();
                if (!lf0.A0B.isFinished()) {
                }
            }
        }
        if (lf0.A03 == 2) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0B7 c0b7 = this.A02;
        return c0b7.A01 | c0b7.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00ed A[PHI: r1 r3
      0x00ed: PHI (r1v4 android.view.View) = (r1v3 android.view.View), (r1v12 android.view.View) binds: [B:125:0x00cd, B:130:0x00eb] A[DONT_GENERATE, DONT_INLINE]
      0x00ed: PHI (r3v2 int) = (r3v1 int), (r3v5 int) binds: [B:125:0x00cd, B:130:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int pointerId;
        View viewA00;
        View viewA002;
        if (this.A0F) {
            if (this.A0M || !this.A0C) {
                return false;
            }
            LF0 lf0 = this.A07;
            int actionMasked = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            if (actionMasked == 0) {
                lf0.A08();
            }
            VelocityTracker velocityTrackerObtain = lf0.A07;
            if (velocityTrackerObtain == null) {
                velocityTrackerObtain = VelocityTracker.obtain();
                lf0.A07 = velocityTrackerObtain;
            }
            velocityTrackerObtain.addMovement(motionEvent);
            if (actionMasked == 0) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                pointerId = motionEvent.getPointerId(0);
                LF0.A03(lf0, x, y, pointerId);
                viewA00 = LF0.A00(lf0, (int) x, (int) y);
                if (viewA00 == lf0.A08 && lf0.A03 == 2) {
                }
                if (lf0.A03 != 1) {
                }
            } else if (actionMasked == 1) {
                lf0.A08();
                if (lf0.A03 != 1) {
                    return false;
                }
            } else {
                if (actionMasked == 2) {
                    if (lf0.A0F == null || lf0.A0G == null) {
                        LF0.A03(lf0, motionEvent.getX(), motionEvent.getY(), motionEvent.getPointerId(0));
                    }
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i = 0; i < pointerCount; i++) {
                        int pointerId2 = motionEvent.getPointerId(i);
                        if (((1 << pointerId2) & lf0.A05) != 0) {
                            motionEvent.getX(i);
                            float y2 = motionEvent.getY(i);
                            float f = lf0.A0F[pointerId2];
                            float f2 = lf0.A0G[pointerId2];
                            float f3 = y2 - f2;
                            if (lf0.A03 == 1 || ((viewA002 = LF0.A00(lf0, (int) f, (int) f2)) != null && ((LN4) lf0.A0C).A00.getHeight() > 0 && Math.abs(f3) > lf0.A06 && LF0.A06(viewA002, lf0, pointerId2))) {
                                break;
                            }
                        }
                    }
                    LF0.A01(motionEvent, lf0);
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        pointerId = motionEvent.getPointerId(actionIndex);
                        float x2 = motionEvent.getX(actionIndex);
                        float y3 = motionEvent.getY(actionIndex);
                        LF0.A03(lf0, x2, y3, pointerId);
                        if (lf0.A03 == 2 && (viewA00 = LF0.A00(lf0, (int) x2, (int) y3)) == lf0.A08) {
                            LF0.A06(viewA00, lf0, pointerId);
                        }
                    } else if (actionMasked == 6) {
                        LF0.A04(lf0, motionEvent.getPointerId(actionIndex));
                    }
                }
                if (lf0.A03 != 1) {
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC50439OSs interfaceC50439OSs;
        View view = this.A01;
        if (view != null) {
            int top = !this.A0G ? view.getTop() : getHeight();
            int measuredHeight = view.getMeasuredHeight() + top;
            if (this.A0I) {
                measuredHeight = Math.max(getHeight(), measuredHeight);
            }
            view.layout(0, top, getWidth(), measuredHeight);
            boolean zA1U = AbstractC93754aD.A1U(view.getMeasuredHeight(), this.A0K);
            this.A0K = view.getMeasuredHeight();
            if ((z || zA1U) && (interfaceC50439OSs = this.A04) != null) {
                A02(interfaceC50439OSs, this.A00, this.A0H);
            }
            List list = this.A0A;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((OXU) it.next()).CLC(view, getHeight());
                }
            }
            this.A0G = false;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMax;
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        if (this.A0E) {
            View view = this.A01;
            if (this.A0J == null || view == null) {
                iMax = 0;
            } else {
                int measuredHeight = getMeasuredHeight();
                iMax = 0;
                for (InterfaceC50439OSs interfaceC50439OSs : this.A0J) {
                    iMax = Math.max(iMax, interfaceC50439OSs.B6c(view, measuredHeight));
                }
            }
            measureChildren(i, View.MeasureSpec.makeMeasureSpec(iMax, Integer.MIN_VALUE));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.A0C || z) {
            return false;
        }
        LF0 lf0 = this.A07;
        View view2 = this.A01;
        lf0.A08 = view2;
        lf0.A0E = true;
        lf0.A0C.A01(view2, -f2);
        lf0.A0E = false;
        if (lf0.A03 == 1) {
            lf0.A09(0);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.A0C || !A01((int) f, (int) f2)) {
            return false;
        }
        LF0 lf0 = this.A07;
        View view2 = this.A01;
        lf0.A08 = view2;
        lf0.A0E = true;
        lf0.A0C.A01(view2, -f2);
        lf0.A0E = false;
        if (lf0.A03 == 1) {
            lf0.A09(0);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (this.A0C && A01(i, i2)) {
            LF0 lf0 = this.A07;
            int i3 = -i;
            int i4 = -i2;
            View view2 = lf0.A08;
            if (view2 != null) {
                int left = view2.getLeft() + i3;
                int top = lf0.A08.getTop() + i4;
                LF0.A05(lf0, i3, i4);
                View view3 = lf0.A08;
                if (view3 != null && iArr != null) {
                    int left2 = left - view3.getLeft();
                    int top2 = top - lf0.A08.getTop();
                    iArr[0] = left2 - i3;
                    iArr[1] = top2 - i4;
                }
            }
            if (getNestedScrollAxes() != 1 || iArr[1] == 0) {
                return;
            }
            iArr[0] = i;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        if (this.A0C) {
            LF0 lf0 = this.A07;
            int i5 = -i3;
            int i6 = -i4;
            View view2 = lf0.A08;
            if (view2 != null) {
                view2.getLeft();
                lf0.A08.getTop();
                LF0.A05(lf0, i5, i6);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.A02.A01 = i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if (this.A0M) {
            return false;
        }
        this.A0M = true;
        LF0 lf0 = this.A07;
        View view3 = this.A01;
        if (lf0.A07 == null) {
            lf0.A07 = VelocityTracker.obtain();
        }
        lf0.A09(1);
        lf0.A08 = view3;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.A02.A01 = 0;
        this.A0M = false;
        LF0 lf0 = this.A07;
        lf0.A08 = this.A01;
        if (lf0.A03 != 2) {
            LF0.A02(lf0, 0.0f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:204:0x0087, code lost:
    
        r0 = r5.A07;
        r4 = r5.A00;
        r0.computeCurrentVelocity(com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, r4);
        r5.A07.getXVelocity(r5.A02);
        r10 = r5.A01;
        r3 = r5.A07.getYVelocity(r5.A02);
        r2 = java.lang.Math.abs(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x00a6, code lost:
    
        if (r2 >= r10) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x00a8, code lost:
    
        r4 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x00a9, code lost:
    
        p000X.LF0.A02(r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0120, code lost:
    
        if (r2 <= r4) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0124, code lost:
    
        if (r3 > 0.0f) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0126, code lost:
    
        r4 = -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0128, code lost:
    
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x01fc, code lost:
    
        if (r5.A03 == 1) goto L290;
     */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0119  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        C47643Mlm c47643Mlm;
        int pointerId;
        View viewA00;
        View viewA002;
        int iFindPointerIndex;
        int iA05 = C0DX.A05(-1336736984);
        boolean z2 = true;
        if (this.A0F) {
            if (this.A01 == null) {
                z2 = this.A0D;
                i = 257816114;
            } else {
                if (this.A0C) {
                    LF0 lf0 = this.A07;
                    int actionMasked = motionEvent.getActionMasked();
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionMasked == 0) {
                        lf0.A08();
                    }
                    VelocityTracker velocityTrackerObtain = lf0.A07;
                    if (velocityTrackerObtain == null) {
                        velocityTrackerObtain = VelocityTracker.obtain();
                        lf0.A07 = velocityTrackerObtain;
                    }
                    velocityTrackerObtain.addMovement(motionEvent);
                    int i2 = 0;
                    if (actionMasked == 0) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        pointerId = motionEvent.getPointerId(0);
                        viewA00 = LF0.A00(lf0, (int) x, (int) y);
                        LF0.A03(lf0, x, y, pointerId);
                    } else if (actionMasked == 1) {
                        if (lf0.A03 == 1) {
                            VelocityTracker velocityTracker = lf0.A07;
                            float f = lf0.A00;
                            velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, f);
                            lf0.A07.getXVelocity(lf0.A02);
                            float f2 = lf0.A01;
                            float yVelocity = lf0.A07.getYVelocity(lf0.A02);
                            float fAbs = Math.abs(yVelocity);
                            if (fAbs < f2) {
                                f = 0.0f;
                            } else if (fAbs <= f) {
                                f = yVelocity;
                            } else if (yVelocity <= 0.0f) {
                                f = -f;
                            }
                            LF0.A02(lf0, f);
                        }
                        lf0.A08();
                    } else if (actionMasked == 2) {
                        if (lf0.A03 == 1) {
                            int i3 = lf0.A02;
                            if (((1 << i3) & lf0.A05) != 0 && (iFindPointerIndex = motionEvent.findPointerIndex(i3)) != -1) {
                                float x2 = motionEvent.getX(iFindPointerIndex);
                                float y2 = motionEvent.getY(iFindPointerIndex);
                                float[] fArr = lf0.A0H;
                                int i4 = lf0.A02;
                                LF0.A05(lf0, (int) (x2 - fArr[i4]), (int) (y2 - lf0.A0I[i4]));
                            }
                        } else {
                            if (lf0.A0F == null || lf0.A0G == null) {
                                LF0.A03(lf0, motionEvent.getX(), motionEvent.getY(), motionEvent.getPointerId(0));
                            }
                            int pointerCount = motionEvent.getPointerCount();
                            while (i2 < pointerCount) {
                                int pointerId2 = motionEvent.getPointerId(i2);
                                if (((1 << pointerId2) & lf0.A05) != 0) {
                                    float x3 = motionEvent.getX(i2);
                                    float y3 = motionEvent.getY(i2);
                                    float f3 = y3 - lf0.A0G[pointerId2];
                                    if (lf0.A03 == 1 || ((viewA002 = LF0.A00(lf0, (int) x3, (int) y3)) != null && ((LN4) lf0.A0C).A00.getHeight() > 0 && Math.abs(f3) > lf0.A06 && LF0.A06(viewA002, lf0, pointerId2))) {
                                        break;
                                    }
                                }
                                i2++;
                            }
                        }
                        LF0.A01(motionEvent, lf0);
                    } else if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            pointerId = motionEvent.getPointerId(actionIndex);
                            float x4 = motionEvent.getX(actionIndex);
                            float y4 = motionEvent.getY(actionIndex);
                            LF0.A03(lf0, x4, y4, pointerId);
                            int i5 = (int) x4;
                            int i6 = (int) y4;
                            if (lf0.A03 == 0) {
                                viewA00 = LF0.A00(lf0, i5, i6);
                            } else {
                                View view = lf0.A08;
                                if (view != null && i5 >= view.getLeft() && i5 < view.getRight() && i6 >= view.getTop() && i6 < view.getBottom()) {
                                    viewA00 = lf0.A08;
                                }
                            }
                        } else if (actionMasked == 6) {
                            int pointerId3 = motionEvent.getPointerId(actionIndex);
                            if (lf0.A03 == 1 && pointerId3 == lf0.A02) {
                                int pointerCount2 = motionEvent.getPointerCount();
                                while (true) {
                                    if (i2 >= pointerCount2) {
                                        break;
                                    }
                                    int pointerId4 = motionEvent.getPointerId(i2);
                                    if (pointerId4 != lf0.A02) {
                                        View viewA003 = LF0.A00(lf0, (int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                        View view2 = lf0.A08;
                                        if (viewA003 == view2 && LF0.A06(view2, lf0, pointerId4)) {
                                            if (lf0.A02 == -1) {
                                                break;
                                            }
                                        }
                                    }
                                    i2++;
                                }
                            }
                            LF0.A04(lf0, pointerId3);
                        }
                    }
                    LF0.A06(viewA00, lf0, pointerId);
                }
                int iRound = Math.round(motionEvent.getX());
                int iRound2 = Math.round(motionEvent.getY());
                int actionMasked2 = motionEvent.getActionMasked();
                float f4 = iRound;
                float f5 = iRound2;
                if (f4 < r6.getLeft() || f4 > r6.getRight() || f5 < r6.getTop()) {
                    z = false;
                    boolean z3 = false;
                    if (actionMasked2 != 0) {
                        z3 = !z;
                    } else if (actionMasked2 != 1) {
                        if (actionMasked2 == 3) {
                        }
                        if (!z && !this.A0D) {
                            z2 = false;
                        }
                        i = 924773953;
                    } else if (this.A0L && !z && (c47643Mlm = this.A03) != null) {
                        LEK lek = c47643Mlm.A00;
                        if (lek.A0F && lek.A0E) {
                            lek.A07(C0RG.A0C);
                        }
                    }
                    this.A0L = z3;
                    if (!z) {
                        z2 = false;
                    }
                    i = 924773953;
                } else {
                    z = true;
                    if (f5 > r6.getBottom()) {
                    }
                    boolean z32 = false;
                    if (actionMasked2 != 0) {
                    }
                    this.A0L = z32;
                    if (!z) {
                    }
                    i = 924773953;
                }
            }
        } else {
            i = 297517290;
        }
        C0DX.A0B(i, iA05);
        return z2;
    }
}
