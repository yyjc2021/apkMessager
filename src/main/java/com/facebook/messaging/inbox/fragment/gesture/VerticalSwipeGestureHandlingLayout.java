package com.facebook.messaging.inbox.fragment.gesture;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.xapp.messaging.threadlist.events.OnThreadListFilterVisible;
import p000X.AbstractC066207a;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C34871er;
import p000X.C35401fu;
import p000X.C44591xc;
import p000X.C57142hB;
import p000X.InterfaceC875945w;

/* loaded from: classes2.dex */
public final class VerticalSwipeGestureHandlingLayout extends FrameLayout {
    public View A00;
    public C57142hB A01;
    public float A02;
    public float A03;
    public int A04;
    public boolean A05;
    public final int A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalSwipeGestureHandlingLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A06 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.A04 = -1;
    }

    private final void A00(float f) {
        C02M.A05("VerticalSwipeGestureHandlingLayout.startDragging", -433147226);
        try {
            float f2 = this.A02;
            float f3 = f - f2;
            float f4 = this.A06;
            if (f3 > f4 && !this.A05) {
                this.A03 = f2 + f4;
                this.A05 = true;
            }
            C02M.A00(687624705);
        } catch (Throwable th) {
            C02M.A00(75842193);
            throw th;
        }
    }

    private final void A01(MotionEvent motionEvent) {
        C02M.A05("VerticalSwipeGestureHandlingLayout.onSecondaryPointerUp", 1053127880);
        try {
            int actionIndex = motionEvent.getActionIndex();
            if (motionEvent.getPointerId(actionIndex) == this.A04) {
                this.A04 = motionEvent.getPointerId(AnonymousClass001.A1O(actionIndex) ? 1 : 0);
            }
            C02M.A00(-337407716);
        } catch (Throwable th) {
            C02M.A00(372470969);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044 A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:3:0x000c, B:5:0x0016, B:7:0x001a, B:19:0x0031, B:32:0x0069, B:20:0x0035, B:23:0x003a, B:31:0x0062, B:26:0x0044, B:27:0x0049, B:30:0x005b), top: B:42:0x000c }] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i;
        View view;
        C24750yX.A0G(motionEvent, 0);
        C02M.A05("VerticalSwipeGestureHandlingLayout.onInterceptTouchEvent", -1200964408);
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (!isEnabled() || ((view = this.A00) != null && view.canScrollVertically(-1))) {
                i = -542979261;
            } else {
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.A05 = false;
                        this.A04 = -1;
                    } else if (actionMasked == 2) {
                        int i2 = this.A04;
                        if (i2 == -1) {
                            i = -1638118901;
                        } else {
                            int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                            if (iFindPointerIndex < 0) {
                                i = -1233905612;
                            } else {
                                A00(motionEvent.getY(iFindPointerIndex));
                            }
                        }
                    } else if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            A01(motionEvent);
                        }
                    }
                    boolean z = this.A05;
                    C02M.A00(-605900802);
                    return z;
                }
                int pointerId = motionEvent.getPointerId(0);
                this.A04 = pointerId;
                this.A05 = false;
                int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
                if (iFindPointerIndex2 >= 0) {
                    this.A02 = motionEvent.getY(iFindPointerIndex2);
                    boolean z2 = this.A05;
                    C02M.A00(-605900802);
                    return z2;
                }
                i = -354941793;
            }
            C02M.A00(i);
            return false;
        } catch (Throwable th) {
            C02M.A00(366101954);
            throw th;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C02M.A05("VerticalSwipeGestureHandlingLayout.onLayout", 1559806582);
        try {
            if (this.A00 == null && getChildCount() > 0) {
                this.A00 = getChildAt(0);
            }
            super.onLayout(z, i, i2, i3, i4);
            C02M.A00(1905853244);
        } catch (Throwable th) {
            C02M.A00(-1734345318);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0158 A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:56:0x0102, B:58:0x0106, B:60:0x010a, B:63:0x011e, B:66:0x0123, B:78:0x016d, B:69:0x014a, B:81:0x017a, B:82:0x0181, B:70:0x0152, B:72:0x0158, B:74:0x015e, B:75:0x0163, B:77:0x0167), top: B:100:0x0102 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        View view;
        int i2;
        C35401fu c35401fu;
        int iA05 = C0DX.A05(358902573);
        C24750yX.A0G(motionEvent, 0);
        C02M.A05("VerticalSwipeGestureHandlingLayout.onTouchEvent", 573089822);
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (isEnabled() && ((view = this.A00) == null || !view.canScrollVertically(-1))) {
                if (actionMasked == 0) {
                    this.A04 = motionEvent.getPointerId(0);
                    this.A05 = false;
                } else if (actionMasked == 1) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.A04);
                    if (iFindPointerIndex < 0) {
                        C02M.A00(-127780404);
                        i = -2104037913;
                    } else {
                        if (this.A05) {
                            this.A05 = false;
                            float y = (motionEvent.getY(iFindPointerIndex) - this.A03) * 0.5f;
                            C02M.A05("VerticalSwipeGestureHandlingLayout.stopDragging", -695475824);
                            try {
                                final C57142hB c57142hB = this.A01;
                                if (c57142hB != null && c57142hB.A01) {
                                    float f = y - c57142hB.A00;
                                    int i3 = c57142hB.A02;
                                    float f2 = i3;
                                    float fA01 = AbstractC066207a.A01(f, 0.0f, f2);
                                    String str = "inboxFilterTypeHandler";
                                    boolean z = fA01 >= f2 * 0.5f;
                                    int i4 = (int) fA01;
                                    final int i5 = z ? i3 : 0;
                                    long jAbs = (Math.abs(i4 - i5) * 350) / i3;
                                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i4, i5);
                                    final C34871er c34871er = c57142hB.A04;
                                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.5zi
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                            C24750yX.A0G(valueAnimator, 0);
                                            Object animatedValue = valueAnimator.getAnimatedValue();
                                            if (animatedValue == null) {
                                                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                                            } else {
                                                float fIntValue = ((Number) animatedValue).intValue() - c57142hB.A02;
                                                C34871er c34871er2 = c34871er;
                                                CallerContext callerContext = C34871er.A1R;
                                                C35401fu c35401fu2 = c34871er2.A0F;
                                                if (c35401fu2 != null) {
                                                    c35401fu2.A00(i5, fIntValue);
                                                    return;
                                                }
                                                C24750yX.A0O("inboxFilterTypeHandler");
                                            }
                                            throw C0RU.createAndThrow();
                                        }
                                    });
                                    valueAnimatorOfInt.setDuration(jAbs);
                                    C0ID.A00(valueAnimatorOfInt);
                                    if (!z) {
                                        CallerContext callerContext = C34871er.A1R;
                                        c35401fu = c34871er.A0F;
                                        if (c35401fu != null) {
                                        }
                                        C24750yX.A0O(str);
                                        throw C0RU.createAndThrow();
                                    }
                                    c57142hB.A03.performHapticFeedback(1);
                                    CallerContext callerContext2 = C34871er.A1R;
                                    InterfaceC875945w interfaceC875945w = c34871er.A0b;
                                    if (interfaceC875945w == null) {
                                        str = "publisher";
                                        C24750yX.A0O(str);
                                        throw C0RU.createAndThrow();
                                    }
                                    interfaceC875945w.Cjl(new OnThreadListFilterVisible());
                                    CallerContext callerContext3 = C34871er.A1R;
                                    c35401fu = c34871er.A0F;
                                    if (c35401fu != null) {
                                        c35401fu.A01 = z;
                                        C44591xc c44591xc = c34871er.A0G;
                                        if (c44591xc != null) {
                                            c44591xc.A01.setEnabled(z);
                                        }
                                        VerticalSwipeGestureHandlingLayout verticalSwipeGestureHandlingLayout = c34871er.A0H;
                                        if (verticalSwipeGestureHandlingLayout != null) {
                                            verticalSwipeGestureHandlingLayout.setEnabled(!z);
                                        }
                                    }
                                    C24750yX.A0O(str);
                                    throw C0RU.createAndThrow();
                                }
                                C02M.A00(-1542041492);
                            } catch (Throwable th) {
                                th = th;
                                i2 = -480459550;
                                C02M.A00(i2);
                                throw th;
                            }
                        }
                        this.A04 = -1;
                        C02M.A00(-1503044367);
                        i = -312324766;
                    }
                } else if (actionMasked == 2) {
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.A04);
                    if (iFindPointerIndex2 < 0) {
                        C02M.A00(172764344);
                        i = -1253424071;
                    } else {
                        float y2 = motionEvent.getY(iFindPointerIndex2);
                        A00(y2);
                        if (this.A05) {
                            float f3 = (y2 - this.A03) * 0.5f;
                            if (f3 > 0.0f) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                C02M.A05("VerticalSwipeGestureHandlingLayout.moveLayoutToDrag", 1458077371);
                                try {
                                    C57142hB c57142hB2 = this.A01;
                                    if (c57142hB2 != null) {
                                        if (!c57142hB2.A01) {
                                            c57142hB2.A01 = true;
                                            c57142hB2.A00 = f3;
                                        }
                                        float f4 = f3 - c57142hB2.A00;
                                        float f5 = c57142hB2.A02;
                                        float fA012 = AbstractC066207a.A01(f4, 0.0f, f5);
                                        float f6 = fA012 - f5;
                                        C34871er c34871er2 = c57142hB2.A04;
                                        CallerContext callerContext4 = C34871er.A1R;
                                        C35401fu c35401fu2 = c34871er2.A0F;
                                        if (c35401fu2 == null) {
                                            C24750yX.A0O("inboxFilterTypeHandler");
                                            throw C0RU.createAndThrow();
                                        }
                                        c35401fu2.A00(fA012, f6);
                                    }
                                    C02M.A00(-1323244371);
                                } catch (Throwable th2) {
                                    th = th2;
                                    i2 = -822253026;
                                    C02M.A00(i2);
                                    throw th;
                                }
                            } else {
                                C02M.A00(1805990675);
                                i = 446012160;
                            }
                        }
                    }
                } else if (actionMasked == 3) {
                    C02M.A00(-1736899627);
                    i = -899753071;
                } else if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        C02M.A00(-1822961599);
                        i = 1932868264;
                    } else {
                        this.A04 = motionEvent.getPointerId(actionIndex);
                    }
                } else if (actionMasked == 6) {
                    A01(motionEvent);
                }
                C02M.A00(966800275);
                C0DX.A0B(-1467589044, iA05);
                return true;
            }
            C02M.A00(-1415342049);
            i = 1147743319;
            C0DX.A0B(i, iA05);
            return false;
        } catch (Throwable th3) {
            C02M.A00(850265287);
            C0DX.A0B(1775987374, iA05);
            throw th3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalSwipeGestureHandlingLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A06 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.A04 = -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalSwipeGestureHandlingLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A06 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.A04 = -1;
    }
}
