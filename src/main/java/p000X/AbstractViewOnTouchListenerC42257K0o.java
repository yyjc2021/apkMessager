package p000X;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* renamed from: X.K0o */
/* loaded from: classes8.dex */
public abstract class AbstractViewOnTouchListenerC42257K0o implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public int A00;
    public Runnable A01;
    public Runnable A02;
    public boolean A03;
    public final float A04;
    public final int A05;
    public final int A06;
    public final View A07;
    public final int[] A08 = new int[2];

    public AbstractViewOnTouchListenerC42257K0o(View view) {
        this.A07 = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.A04 = AbstractC36437HSs.A08(view.getContext());
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.A06 = tapTimeout;
        this.A05 = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    public static void A00(AbstractViewOnTouchListenerC42257K0o abstractViewOnTouchListenerC42257K0o) {
        Runnable runnable = abstractViewOnTouchListenerC42257K0o.A02;
        if (runnable != null) {
            abstractViewOnTouchListenerC42257K0o.A07.removeCallbacks(runnable);
        }
        Runnable runnable2 = abstractViewOnTouchListenerC42257K0o.A01;
        if (runnable2 != null) {
            abstractViewOnTouchListenerC42257K0o.A07.removeCallbacks(runnable2);
        }
    }

    private InterfaceC44546KyS A01() {
        C40981JaB c40981JaB;
        if (this instanceof C37387HpN) {
            return ((C37387HpN) this).A00;
        }
        if (this instanceof C37386HpM) {
            c40981JaB = ((C37386HpM) this).A00.A00.A0C;
            if (c40981JaB == null) {
                return null;
            }
        } else {
            C41566Jji c41566Jji = ((C37385HpL) this).A00.A04;
            if (c41566Jji == null || (c40981JaB = c41566Jji.A00.A08) == null) {
                return null;
            }
        }
        return c40981JaB.A00();
    }

    public boolean A02() {
        InterfaceC44546KyS interfaceC44546KySA01;
        if (this instanceof C37387HpN) {
            C37347HoQ c37347HoQ = ((C37387HpN) this).A01;
            L01.A00(c37347HoQ.A05, c37347HoQ);
        } else if (this instanceof C37386HpM) {
            ((C37386HpM) this).A00.A00.A03();
        } else {
            C37385HpL c37385HpL = (C37385HpL) this;
            ActionMenuItemView actionMenuItemView = c37385HpL.A00;
            InterfaceC44199Ksh interfaceC44199Ksh = actionMenuItemView.A02;
            if (interfaceC44199Ksh == null || !interfaceC44199Ksh.BUq(actionMenuItemView.A03) || (interfaceC44546KySA01 = c37385HpL.A01()) == null || !interfaceC44546KySA01.BbF()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0063  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        C37335Ho0 c37335Ho0AwL;
        boolean z2 = this.A03;
        if (z2) {
            View view2 = this.A07;
            InterfaceC44546KyS interfaceC44546KySA01 = A01();
            if (interfaceC44546KySA01 == null || !interfaceC44546KySA01.BbF() || (c37335Ho0AwL = interfaceC44546KySA01.AwL()) == null || !c37335Ho0AwL.isShown()) {
                if (this instanceof C37386HpM) {
                    K23 k23 = ((C37386HpM) this).A00.A00;
                    if (k23.A0A == null) {
                        k23.A01();
                    }
                    z = true;
                } else {
                    InterfaceC44546KyS interfaceC44546KySA012 = A01();
                    if (interfaceC44546KySA012 != null && interfaceC44546KySA012.BbF()) {
                        interfaceC44546KySA012.dismiss();
                    }
                }
                z = false;
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.A08;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                c37335Ho0AwL.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zA01 = c37335Ho0AwL.A01(motionEventObtainNoHistory, this.A00);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 1) {
                    boolean z3 = actionMasked != 3;
                    if (!zA01 || !z3) {
                    }
                    z = true;
                }
            }
        } else {
            View view3 = this.A07;
            if (view3.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.A00 = motionEvent.getPointerId(0);
                    Runnable kqo = this.A01;
                    if (kqo == null) {
                        kqo = new KQO(this);
                        this.A01 = kqo;
                    }
                    view3.postDelayed(kqo, this.A06);
                    Runnable kqp = this.A02;
                    if (kqp == null) {
                        kqp = new KQP(this);
                        this.A02 = kqp;
                    }
                    view3.postDelayed(kqp, this.A05);
                } else if (actionMasked2 == 1) {
                    A00(this);
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.A00);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.A04;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view3.getRight() - view3.getLeft()) + f || y >= AbstractC36435HSq.A0N(view3, view3.getBottom()) + f) {
                            A00(this);
                            AbstractC36436HSr.A1D(view3, true);
                            if (A02()) {
                                z = true;
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                view3.onTouchEvent(motionEventObtain);
                                motionEventObtain.recycle();
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                }
                z = false;
            } else {
                z = false;
            }
        }
        this.A03 = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.A03 = false;
        this.A00 = -1;
        Runnable runnable = this.A01;
        if (runnable != null) {
            this.A07.removeCallbacks(runnable);
        }
    }
}
