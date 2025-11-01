package com.facebook.fbui.draggable.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Scroller;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.popover.SimplePopoverFragment;
import p000X.AbstractC1072652a;
import p000X.AbstractC29061Hl;
import p000X.AbstractC30289EGt;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1SJ;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C30288EGs;
import p000X.C35221fa;
import p000X.C40154J2t;
import p000X.C40696JOn;
import p000X.C55592e6;
import p000X.C62112rg;
import p000X.HXP;
import p000X.InterfaceC36333HOi;
import p000X.InterfaceC36388HQn;
import p000X.InterfaceC90164Io;

/* loaded from: classes8.dex */
public final class DismissibleFrameLayout extends CustomFrameLayout implements InterfaceC36388HQn, InterfaceC36333HOi {
    public Handler A00;
    public Scroller A01;
    public C30288EGs A02;
    public C273418w A03;
    public C40696JOn A04;
    public Integer A05;
    public Runnable A06;
    public boolean A07;
    public boolean A08;
    public Integer A09;

    private final boolean A00(View view, FbUserSession fbUserSession, Integer num, int i, int i2, int i3, int i4, boolean z) {
        int i5;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (num == C0RG.A0C || num == C0RG.A0N) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (mobileConfigUnsafeContext.Ac4(36310813181216256L)) {
                C24750yX.A0K(view, "null cannot be cast to non-null type android.view.ViewGroup");
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310813182854662L);
                boolean zA0U = C24750yX.A0U(fbUserSession, view);
                return HXP.A01(view, HXP.A00, num, i3, i4, zA0U, zA0U, zAc4, zA0U);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = viewGroup.getScrollX();
            int scrollY = viewGroup.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && A00(childAt, fbUserSession, num, i, i2, i6 - childAt.getLeft(), AbstractC36435HSq.A0N(childAt, i5), true)) {
                    return true;
                }
            }
        }
        if (!z) {
            return false;
        }
        if (i != 0) {
            return view.canScrollHorizontally(-i);
        }
        if (i2 != 0) {
            return view.canScrollVertically(-i2);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0U(int i, int i2) {
        String str;
        C273418w c273418w;
        if (this.A01 == null) {
            str = "scroller";
        } else if (!r0.isFinished()) {
            Scroller scroller = this.A01;
            if (scroller != null) {
                scroller.abortAnimation();
                int scrollX = getScrollX();
                int i3 = i - scrollX;
                int scrollY = getScrollY();
                int i4 = i2 - scrollY;
                c273418w = this.A03;
                if (c273418w != null) {
                }
            }
            str = "scroller";
        } else {
            int scrollX2 = getScrollX();
            int i32 = i - scrollX2;
            int scrollY2 = getScrollY();
            int i42 = i2 - scrollY2;
            c273418w = this.A03;
            if (c273418w != null) {
                str = "scrollDurationCalculator";
            } else {
                int iAbs = (int) (Math.abs((int) Math.max(Math.abs(i32), Math.abs(i42))) * ((C40154J2t) C273418w.A0D(c273418w)).A00);
                Scroller scroller2 = this.A01;
                if (scroller2 != null) {
                    scroller2.startScroll(scrollX2, scrollY2, i32, i42, iAbs);
                    invalidate();
                    return;
                }
                str = "scroller";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private void A0V(int i, int i2, boolean z) {
        if (z) {
            this.A08 = true;
            super.scrollTo(i, i2);
            this.A08 = false;
            postInvalidate();
        } else {
            super.scrollTo(i, i2);
        }
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        Integer num = this.A05;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        C30288EGs c30288EGs = this.A02;
        if (c30288EGs == null) {
            throw AnonymousClass001.A0O();
        }
        Integer num2 = c30288EGs.A0B;
        Integer num3 = C0RG.A0C;
        if (num2 != num3) {
            if (this.A01 == null) {
                C24750yX.A0O("scroller");
                throw C0RU.createAndThrow();
            }
            if (!(!r0.isFinished())) {
                if (Math.abs(scrollX) >= width || Math.abs(scrollY) >= height) {
                    if (num != num3) {
                        this.A05 = num3;
                        C40696JOn c40696JOn = this.A04;
                        if (c40696JOn == null) {
                            Context contextA0B = AbstractC93734aB.A0B(this);
                            if (contextA0B instanceof Activity) {
                                ((Activity) contextA0B).finish();
                                return;
                            }
                            return;
                        }
                        SimplePopoverFragment simplePopoverFragment = c40696JOn.A00;
                        C1SJ c1sj = (C1SJ) simplePopoverFragment.A0A.get();
                        FbUserSession fbUserSession = simplePopoverFragment.A02;
                        AnonymousClass066.A00(fbUserSession);
                        c1sj.A0C(fbUserSession, "swipe_back");
                        ((C35221fa) simplePopoverFragment.A0B.get()).A07(C18M.A00(77), "swipe_back");
                        simplePopoverFragment.A0z();
                        return;
                    }
                    return;
                }
                if (scrollX == 0 && scrollY == 0) {
                    Integer num4 = C0RG.A00;
                    if (num != num4) {
                        this.A05 = num4;
                        return;
                    }
                    return;
                }
            }
        }
        this.A05 = C0RG.A01;
        if (z) {
            Handler handler = this.A00;
            if (handler == null) {
                throw AnonymousClass001.A0O();
            }
            handler.post(this.A06);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016 A[RETURN] */
    @Override // p000X.InterfaceC36333HOi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bc1(float f, float f2) {
        int i;
        double dAbs;
        double d;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (scrollX >= 0) {
            if (scrollX > 0) {
                i = (f > (getWidth() - scrollX) ? 1 : (f == (getWidth() - scrollX) ? 0 : -1));
            } else {
                if (scrollY >= 0) {
                    if (scrollY > 0) {
                        i = (f2 > (getHeight() - scrollY) ? 1 : (f2 == (getHeight() - scrollY) ? 0 : -1));
                    }
                }
                dAbs = Math.abs(scrollY);
                d = f2;
            }
            return i > 0;
        }
        dAbs = Math.abs(scrollX);
        d = f;
        i = (dAbs > d ? 1 : (dAbs == d ? 0 : -1));
        if (i > 0) {
        }
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1v() {
        this.A05 = C0RG.A00;
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1w() {
        int height;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i = 0;
        if (scrollX == 0) {
            if (scrollY != 0) {
                height = getHeight();
                if (Math.abs(scrollY) > height / 2) {
                    if (scrollY < 0) {
                        height = -height;
                    }
                }
            }
            A0U(i, height);
        }
        int width = getWidth();
        if (Math.abs(scrollX) > width / 2) {
            if (scrollX < 0) {
                width = -width;
            }
            i = width;
        }
        height = 0;
        A0U(i, height);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    @Override // p000X.InterfaceC36388HQn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C1x(Integer num, int i) {
        int height;
        int width;
        Object obj;
        String str;
        C24750yX.A0G(num, 2);
        C30288EGs c30288EGs = this.A02;
        if (c30288EGs == null) {
            throw AnonymousClass001.A0O();
        }
        int i2 = c30288EGs.A04;
        int iA00 = AbstractC30289EGt.A00(num);
        if ((i2 & iA00) != iA00) {
            A0U(0, 0);
            return;
        }
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            if (getScrollY() > 0) {
                height = getHeight();
            }
            getScrollY();
            getHeight();
            getHeight();
            getScrollY();
            width = 0;
        } else if (iIntValue != 1) {
            int scrollX = getScrollX();
            if (iIntValue != 2) {
                width = scrollX < 0 ? -getWidth() : 0;
                getScrollX();
                getWidth();
                getWidth();
                getScrollX();
                height = 0;
            } else {
                if (scrollX > 0) {
                    width = getWidth();
                }
                getScrollX();
                getWidth();
                getWidth();
                getScrollX();
                height = 0;
            }
        } else {
            height = getScrollY() < 0 ? -getHeight() : 0;
            getScrollY();
            getHeight();
            getHeight();
            getScrollY();
            width = 0;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "navigation_gesture");
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA0H, 65831);
        if (c62112rgA0A.isSampled()) {
            C55592e6 c55592e6 = (C55592e6) C273418w.A0D(c273418wA02);
            synchronized (c55592e6) {
                obj = c55592e6.A03;
            }
            if (obj == null) {
                obj = C17700kr.A00;
            }
            String string = obj.toString();
            if (string == null) {
                string = "";
            }
            c62112rgA0A.A7f("attribution_id_v2", string);
            c62112rgA0A.A0D("committed");
            c62112rgA0A.A7f("gesture", "swipe");
            switch (iIntValue) {
                case 0:
                    str = "UP";
                    break;
                case 1:
                    str = "DOWN";
                    break;
                case 2:
                    str = "LEFT";
                    break;
                default:
                    str = "RIGHT";
                    break;
            }
            c62112rgA0A.A7f("direction", str);
            c62112rgA0A.Beo();
        }
        A0U(width, height);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0047, code lost:
    
        if (r2 < 0) goto L14;
     */
    @Override // p000X.InterfaceC36388HQn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C1y(Integer num, float f, float f2) {
        int scrollX;
        int scrollY;
        int iIntValue;
        C24750yX.A0G(num, 2);
        if (this.A09 != null) {
            if (num != C0RG.A0C && num != C0RG.A0N) {
                scrollY = getScrollY() - ((int) f2);
                Integer num2 = this.A09;
                if (num2 != null && ((iIntValue = num2.intValue()) == 0 ? scrollY < 0 : !(iIntValue != 1 || scrollY <= 0))) {
                }
                scrollX = 0;
                A0V(scrollX, scrollY, false);
            }
            scrollX = getScrollX() - ((int) f);
            Integer num3 = this.A09;
            if (num3 != null) {
                int iIntValue2 = num3.intValue();
                if (iIntValue2 != 2) {
                    if (iIntValue2 == 3 && scrollX > 0) {
                        scrollX = 0;
                    }
                }
            }
            scrollY = 0;
            A0V(scrollX, scrollY, false);
            scrollY = 0;
            scrollX = 0;
            A0V(scrollX, scrollY, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    @Override // p000X.InterfaceC36388HQn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean C1z(Integer num, float f, float f2) {
        boolean z;
        int i;
        int i2;
        Integer num2 = C0RG.A0C;
        if (num != num2) {
            z = num == C0RG.A0N;
        }
        if (z) {
            i = 1;
            if (num == num2) {
                i = -1;
            }
        } else {
            i = 0;
        }
        Integer num3 = C0RG.A00;
        if (num == num3 || num == C0RG.A01) {
            i2 = 1;
            if (num == num3) {
                i2 = -1;
            }
        } else {
            i2 = 0;
        }
        if (A00(this, C1BN.A02(), num, i, i2, (int) f, (int) f2, false)) {
            return false;
        }
        this.A09 = num;
        if (this.A01 != null) {
            if (!r0.isFinished()) {
                Scroller scroller = this.A01;
                if (scroller != null) {
                    scroller.abortAnimation();
                }
            }
            C40696JOn c40696JOn = this.A04;
            if (c40696JOn != null) {
                SimplePopoverFragment simplePopoverFragment = c40696JOn.A00;
                if (simplePopoverFragment.A1M()) {
                    AbstractC1072652a.A01(simplePopoverFragment.mView);
                }
            }
            return true;
        }
        C24750yX.A0O("scroller");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36333HOi
    public boolean D7z() {
        if (this.A01 != null) {
            return !r0.isFinished();
        }
        C24750yX.A0O("scroller");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void computeScroll() {
        Scroller scroller = this.A01;
        if (scroller != null) {
            if (!scroller.computeScrollOffset()) {
                return;
            }
            Scroller scroller2 = this.A01;
            if (scroller2 != null) {
                int currX = scroller2.getCurrX();
                Scroller scroller3 = this.A01;
                if (scroller3 != null) {
                    int currY = scroller3.getCurrY();
                    Scroller scroller4 = this.A01;
                    if (scroller4 != null) {
                        if (currX == scroller4.getFinalX()) {
                            Scroller scroller5 = this.A01;
                            if (scroller5 != null) {
                                if (currY == scroller5.getFinalY()) {
                                    Scroller scroller6 = this.A01;
                                    if (scroller6 != null) {
                                        scroller6.abortAnimation();
                                    }
                                }
                            }
                        }
                        A0V(currX, currY, true);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("scroller");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void invalidate(Rect rect) {
        C24750yX.A0G(rect, 0);
        if (this.A08) {
            return;
        }
        super.invalidate(rect);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(337005603);
        Handler handler = this.A00;
        if (handler == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(1909322779, iA06);
            throw illegalStateExceptionA0O;
        }
        handler.removeCallbacks(this.A06);
        super.onDetachedFromWindow();
        C0DX.A0C(1610558719, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        if (!this.A07 || motionEvent.getPointerCount() > 1) {
            return false;
        }
        C30288EGs c30288EGs = this.A02;
        if (c30288EGs != null) {
            return C30288EGs.A01(motionEvent, c30288EGs);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA05 = C0DX.A05(1406823630);
        boolean zA02 = false;
        C24750yX.A0G(motionEvent, 0);
        if (!this.A07) {
            i = -1113664877;
        } else if (motionEvent.getPointerCount() > 1) {
            i = 600903144;
        } else {
            C30288EGs c30288EGs = this.A02;
            if (c30288EGs == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A0B(1265140505, iA05);
                throw illegalStateExceptionA0O;
            }
            zA02 = C30288EGs.A02(motionEvent, c30288EGs);
            i = 118887036;
        }
        C0DX.A0B(i, iA05);
        return zA02;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        A0V(i, i2, false);
    }

    @Override // android.view.View
    public void invalidate(int i, int i2, int i3, int i4) {
        if (!this.A08) {
            super.invalidate(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void invalidate() {
        if (!this.A08) {
            super.invalidate();
        }
    }
}
