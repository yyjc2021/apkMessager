package com.facebook.common.draggableview;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.facebook.common.draggableview.DraggableViewContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.APC;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC1932299r;
import p000X.AbstractC28309DUd;
import p000X.AbstractC58773TcR;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C08Q;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C175418Gv;
import p000X.C175428Gw;
import p000X.C175438Gx;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C51033Oir;
import p000X.C56343S1r;
import p000X.C8H0;
import p000X.InterfaceC22196AhU;
import p000X.S8m;

/* loaded from: classes5.dex */
public class DraggableViewContainer extends FrameLayout {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public Point A09;
    public View A0A;
    public Integer A0B;
    public C08Q A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public ViewGroup.LayoutParams A0G;
    public Integer A0H;
    public boolean A0I;
    public final C175438Gx A0J;
    public final C175438Gx A0K;
    public final List A0L;
    public final GestureDetector A0M;
    public final C8H0 A0N;
    public final C175428Gw A0O;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DraggableViewContainer(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public static final C51033Oir A00(DraggableViewContainer draggableViewContainer) {
        return new C51033Oir((draggableViewContainer.A02 / 2) + draggableViewContainer.A05, (draggableViewContainer.A01 / 2) + draggableViewContainer.A08, (draggableViewContainer.getWidth() - draggableViewContainer.A07) - (draggableViewContainer.A02 / 2), (draggableViewContainer.getHeight() - draggableViewContainer.A00) - (draggableViewContainer.A01 / 2));
    }

    private final void A01() {
        this.A0D = false;
        C175438Gx c175438Gx = this.A0J;
        c175438Gx.A01(c175438Gx.A01);
        C175438Gx c175438Gx2 = this.A0K;
        c175438Gx2.A01(c175438Gx2.A01);
        C56343S1r.A02(this);
    }

    private final void A02() {
        this.A0J.A01(0.0d);
        this.A0K.A01(0.0d);
        View view = this.A0A;
        if (view != null) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public static final void A03(Point point, View view, C51033Oir c51033Oir, DraggableViewContainer draggableViewContainer, Integer num, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        boolean z2;
        C02M.A05("DraggableViewContainer.update", 1082865386);
        try {
            if (i3 == draggableViewContainer.A05 && i4 == draggableViewContainer.A08 && i5 == draggableViewContainer.A07 && i6 == draggableViewContainer.A00) {
                z2 = false;
            } else {
                draggableViewContainer.A05 = i3;
                draggableViewContainer.A08 = i4;
                draggableViewContainer.A07 = i5;
                draggableViewContainer.A00 = i6;
                z2 = true;
            }
            if (num != draggableViewContainer.A0H) {
                if (num != null) {
                    draggableViewContainer.A0B = num;
                }
                draggableViewContainer.A0H = num;
                z2 = true;
            }
            if (i != draggableViewContainer.A02 || i2 != draggableViewContainer.A01) {
                draggableViewContainer.A02 = i;
                draggableViewContainer.A01 = i2;
                z2 = true;
            }
            if (num == C0RG.A00 && !C24750yX.areEqual(draggableViewContainer.A09, point) && point != null) {
                draggableViewContainer.A09 = point;
                z2 = true;
            }
            View view2 = draggableViewContainer.A0A;
            if (view2 == view) {
                if (z2) {
                }
                C02M.A00(1844933909);
            } else {
                if (view2 != null) {
                    draggableViewContainer.removeView(view2);
                }
                draggableViewContainer.A0G = view.getLayoutParams();
                draggableViewContainer.A0A = view;
                draggableViewContainer.addView(view, draggableViewContainer.generateDefaultLayoutParams());
            }
            if (z) {
                if (c51033Oir == null) {
                    int translationX = (int) view.getTranslationX();
                    int translationY = (int) view.getTranslationY();
                    c51033Oir = new C51033Oir(view.getLeft() + translationX, view.getTop() + translationY, view.getRight() + translationX, view.getBottom() + translationY);
                }
                draggableViewContainer.A0D = true;
                draggableViewContainer.A04(c51033Oir, false);
                draggableViewContainer.post(new APC(draggableViewContainer));
            } else {
                A07(draggableViewContainer, false);
            }
            C02M.A00(1844933909);
        } catch (Throwable th) {
            C02M.A00(518850426);
            throw th;
        }
    }

    private final void A04(C51033Oir c51033Oir, boolean z) {
        C02M.A05("DraggableViewContainer.moveToFrame", 655361040);
        try {
            View view = this.A0A;
            if (view != null) {
                A02();
                if (z) {
                    C02M.A05("DraggableViewContainer.beginDelayedTransition", 1670718631);
                    try {
                        S8m s8m = new S8m();
                        s8m.A0P(200L);
                        s8m.A0c(new AbstractC58773TcR() { // from class: X.9AX
                            @Override // p000X.AbstractC58773TcR
                            public void A01() {
                                this.A00.A06++;
                            }

                            @Override // p000X.AbstractC58773TcR
                            /* renamed from: A02 */
                            public void CbT(AbstractC59561TsQ abstractC59561TsQ) {
                                r1.A06--;
                                DraggableViewContainer.A07(this.A00, false);
                            }

                            @Override // p000X.AbstractC58773TcR, p000X.UAk
                            public void CbS(AbstractC59561TsQ abstractC59561TsQ) {
                                r1.A06--;
                                DraggableViewContainer.A07(this.A00, false);
                            }
                        });
                        C56343S1r.A03(this, s8m);
                        C02M.A00(-498801123);
                    } catch (Throwable th) {
                        C02M.A00(107486168);
                        throw th;
                    }
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int i = c51033Oir.A01;
                marginLayoutParams.leftMargin = i;
                int i2 = c51033Oir.A03;
                marginLayoutParams.topMargin = i2;
                int width = getWidth();
                int i3 = c51033Oir.A02;
                marginLayoutParams.rightMargin = width - i3;
                marginLayoutParams.bottomMargin = getHeight() - i3;
                ((ViewGroup.LayoutParams) marginLayoutParams).width = i3 - i;
                ((ViewGroup.LayoutParams) marginLayoutParams).height = c51033Oir.A00 - i2;
                view.setLayoutParams(marginLayoutParams);
            }
            C02M.A00(1161051742);
        } catch (Throwable th2) {
            C02M.A00(1911307671);
            throw th2;
        }
    }

    public static final void A05(DraggableViewContainer draggableViewContainer, Double d, Double d2, int i, int i2) {
        if (draggableViewContainer.A0A != null) {
            C51033Oir c51033OirA00 = A00(draggableViewContainer);
            int i3 = c51033OirA00.A01;
            int i4 = c51033OirA00.A02;
            int i5 = i3;
            if (Math.abs(i - i3) >= Math.abs(i - i4)) {
                i5 = i4;
            }
            int i6 = c51033OirA00.A03;
            int i7 = c51033OirA00.A00;
            int i8 = i6;
            if (Math.abs(i2 - i6) >= Math.abs(i2 - i7)) {
                i8 = i7;
            }
            boolean zA1P = AnonymousClass001.A1P(i5, i3);
            boolean z = i8 == i6;
            A06(draggableViewContainer, zA1P ? z ? C0RG.A01 : C0RG.A0N : z ? C0RG.A0C : C0RG.A0Y, false, false);
            if (d != null) {
                draggableViewContainer.A0J.A03(d.doubleValue());
            }
            if (d2 != null) {
                draggableViewContainer.A0K.A03(d2.doubleValue());
            }
            draggableViewContainer.A0J.A02(r3.getTranslationX() + (i - AbstractC165637oT.A01(r3)));
            draggableViewContainer.A0K.A02(r3.getTranslationY() + (i2 - AbstractC165647oU.A04(r3)));
        }
    }

    public static final void A06(DraggableViewContainer draggableViewContainer, Integer num, boolean z, boolean z2) {
        C02M.A05("DraggableViewContainer.setCorner", -711763862);
        try {
            if (draggableViewContainer.A0B != num) {
                draggableViewContainer.A0B = num;
                if (z) {
                    A07(draggableViewContainer, z2);
                }
            }
            C02M.A00(-1287657697);
        } catch (Throwable th) {
            C02M.A00(285698293);
            throw th;
        }
    }

    public static final void A07(DraggableViewContainer draggableViewContainer, boolean z) {
        int i;
        int i2;
        Point point;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Point point2;
        if (draggableViewContainer.A0D) {
            return;
        }
        if (draggableViewContainer.A0B != C0RG.A00 || (point2 = draggableViewContainer.A09) == null) {
            C51033Oir c51033OirA00 = A00(draggableViewContainer);
            int iIntValue = draggableViewContainer.A0B.intValue();
            if (iIntValue == 1) {
                i = c51033OirA00.A01;
            } else if (iIntValue != 2) {
                if (iIntValue == 3) {
                    i = c51033OirA00.A01;
                } else if (iIntValue == 4) {
                    i = c51033OirA00.A02;
                } else {
                    if (iIntValue != 0) {
                        throw C18N.A16();
                    }
                    Point point3 = draggableViewContainer.A09;
                    int i8 = 0;
                    if (point3 != null) {
                        i7 = point3.x;
                        i8 = point3.y;
                    } else {
                        i7 = 0;
                    }
                    point = new Point(i7, i8);
                    int i9 = point.x;
                    int i10 = draggableViewContainer.A02 / 2;
                    i3 = i9 - i10;
                    int i11 = point.y;
                    int i12 = draggableViewContainer.A01 / 2;
                    i4 = i11 - i12;
                    i5 = i9 + i10;
                    i6 = i11 + i12;
                }
                i2 = c51033OirA00.A00;
                point = new Point(i, i2);
                int i92 = point.x;
                int i102 = draggableViewContainer.A02 / 2;
                i3 = i92 - i102;
                int i112 = point.y;
                int i122 = draggableViewContainer.A01 / 2;
                i4 = i112 - i122;
                i5 = i92 + i102;
                i6 = i112 + i122;
            } else {
                i = c51033OirA00.A02;
            }
            i2 = c51033OirA00.A03;
            point = new Point(i, i2);
            int i922 = point.x;
            int i1022 = draggableViewContainer.A02 / 2;
            i3 = i922 - i1022;
            int i1122 = point.y;
            int i1222 = draggableViewContainer.A01 / 2;
            i4 = i1122 - i1222;
            i5 = i922 + i1022;
            i6 = i1122 + i1222;
        } else {
            i3 = point2.x;
            i4 = point2.y;
            i5 = i3 + draggableViewContainer.A02;
            i6 = i4 + draggableViewContainer.A01;
        }
        draggableViewContainer.A04(new C51033Oir(i3, i4, i5, i6), z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view = this.A0A;
        if (view == null || motionEvent == null || this.A06 != 0) {
            return false;
        }
        float x = motionEvent.getX() - view.getTranslationX();
        float y = motionEvent.getY() - view.getTranslationY();
        if (this.A0I || (view.getLeft() <= x && x <= view.getRight() && view.getTop() <= y && y <= view.getBottom())) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(652006985);
        super.onAttachedToWindow();
        C175438Gx c175438Gx = this.A0J;
        C8H0 c8h0 = this.A0N;
        c175438Gx.A05(c8h0);
        this.A0K.A05(c8h0);
        C0DX.A0C(1926936154, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-600353369);
        A01();
        C175438Gx c175438Gx = this.A0J;
        C8H0 c8h0 = this.A0N;
        if (c8h0 == null) {
            throw AnonymousClass001.A0L("listenerToRemove is required");
        }
        c175438Gx.A0D.remove(c8h0);
        this.A0K.A0D.remove(c8h0);
        super.onDetachedFromWindow();
        C0DX.A0C(-265175903, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.A0F) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.A06 > 0) {
            A02();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1577179644);
        super.onSizeChanged(i, i2, i3, i4);
        A01();
        post(new Runnable() { // from class: X.98O
            public static final String __redex_internal_original_name = "DraggableViewContainer$onSizeChanged$1";

            @Override // java.lang.Runnable
            public final void run() {
                DraggableViewContainer.A07(this.A00, false);
            }
        });
        C08Q c08q = this.A0C;
        if (c08q != null) {
            c08q.invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        C0DX.A0C(-1056570532, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA05 = C0DX.A05(-888600730);
        boolean zOnTouchEvent = false;
        if (motionEvent == null || this.A0E) {
            i = -98724687;
        } else {
            int action = motionEvent.getAction();
            if (action == 0) {
                requestDisallowInterceptTouchEvent(true);
                this.A0I = true;
                Iterator it = this.A0L.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22196AhU) it.next()).AOD(motionEvent.getX(), motionEvent.getY());
                }
            } else if (action == 1 || action == 3) {
                requestDisallowInterceptTouchEvent(false);
                this.A0I = false;
                Iterator it2 = this.A0L.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC22196AhU) it2.next()).AOE(motionEvent.getX(), motionEvent.getY());
                }
            }
            zOnTouchEvent = this.A0M.onTouchEvent(motionEvent);
            View view = this.A0A;
            if (view != null && ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && !zOnTouchEvent)) {
                C51033Oir c51033OirA00 = A00(this);
                int iA01 = AbstractC165637oT.A01(view);
                int i2 = c51033OirA00.A01;
                int i3 = c51033OirA00.A02;
                if (Math.abs(iA01 - i2) >= Math.abs(iA01 - i3)) {
                    i2 = i3;
                }
                int iA04 = AbstractC165647oU.A04(view);
                int i4 = c51033OirA00.A03;
                int i5 = c51033OirA00.A00;
                if (Math.abs(iA04 - i4) >= Math.abs(iA04 - i5)) {
                    i4 = i5;
                }
                A05(this, null, null, i2, i4);
            }
            i = -1022691056;
        }
        C0DX.A0B(i, iA05);
        return zOnTouchEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    @Override // android.view.ViewGroup, android.view.ViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void removeView(View view) {
        int i;
        C02M.A05("DraggableViewContainer.removeView", -1602354141);
        if (view != null) {
            try {
                View view2 = this.A0A;
                if (view2 == null || view2 != view) {
                    i = 497492323;
                } else {
                    A01();
                    ViewGroup.LayoutParams layoutParams = this.A0G;
                    if (layoutParams != null) {
                        view.setLayoutParams(layoutParams);
                    }
                    this.A0G = null;
                    A02();
                    super.removeView(this.A0A);
                    this.A0A = null;
                    i = 648716430;
                }
            } catch (Throwable th) {
                C02M.A00(-1240913838);
                throw th;
            }
        }
        C02M.A00(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.8H0] */
    public DraggableViewContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C175428Gw c175428Gw = new C175428Gw(new C175418Gv(Choreographer.getInstance()));
        this.A0O = c175428Gw;
        C175438Gx c175438GxA00 = c175428Gw.A00();
        c175438GxA00.A02 = 0.3d;
        c175438GxA00.A00 = 0.3d;
        this.A0J = c175438GxA00;
        C175438Gx c175438GxA002 = c175428Gw.A00();
        c175438GxA002.A02 = 0.3d;
        c175438GxA002.A00 = 0.3d;
        this.A0K = c175438GxA002;
        this.A0N = new AbstractC28309DUd() { // from class: X.8H0
            @Override // p000X.AbstractC28309DUd, p000X.InterfaceC60125U9o
            public void CVZ(C175438Gx c175438Gx) {
                View view;
                C24750yX.A0G(c175438Gx, 0);
                DraggableViewContainer draggableViewContainer = this.A00;
                if (draggableViewContainer.A06 <= 0) {
                    C175438Gx c175438Gx2 = draggableViewContainer.A0J;
                    if (c175438Gx.equals(c175438Gx2)) {
                        View view2 = draggableViewContainer.A0A;
                        if (view2 != null) {
                            view2.setTranslationX((float) c175438Gx2.A09.A00);
                            return;
                        }
                        return;
                    }
                    C175438Gx c175438Gx3 = draggableViewContainer.A0K;
                    if (!c175438Gx.equals(c175438Gx3) || (view = draggableViewContainer.A0A) == null) {
                        return;
                    }
                    view.setTranslationY((float) c175438Gx3.A09.A00);
                }
            }
        };
        this.A0B = C0RG.A0C;
        this.A0M = new GestureDetector(context, new AbstractC1932299r() { // from class: X.8H1
            public final Scroller A00;

            {
                this.A00 = new Scroller(this.A01.getContext());
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                C24750yX.A0G(motionEvent, 0);
                DraggableViewContainer draggableViewContainer = this.A01;
                draggableViewContainer.A03 = (int) motionEvent.getX();
                draggableViewContainer.A04 = (int) motionEvent.getY();
                return true;
            }

            @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                DraggableViewContainer draggableViewContainer = this.A01;
                C51033Oir c51033OirA00 = DraggableViewContainer.A00(draggableViewContainer);
                Scroller scroller = this.A00;
                scroller.abortAnimation();
                View view = draggableViewContainer.A0A;
                if (view != null) {
                    int i2 = c51033OirA00.A01;
                    int i3 = c51033OirA00.A02;
                    int i4 = c51033OirA00.A03;
                    int i5 = c51033OirA00.A00;
                    scroller.fling(AbstractC165637oT.A01(view), AbstractC165647oU.A04(view), (int) f, (int) f2, i2, i3, i4, i5);
                    if (scroller.getFinalX() > ((i2 + i3) >> 1)) {
                        i2 = i3;
                    }
                    if (scroller.getFinalY() > ((i4 + i5) >> 1)) {
                        i4 = i5;
                    }
                    scroller.getFinalX();
                    DraggableViewContainer.A05(draggableViewContainer, Double.valueOf(f), Double.valueOf(f2), i2, i4);
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                Iterator it = this.A01.A0L.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22196AhU) it.next()).AOF();
                }
            }

            @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                C24750yX.A0G(motionEvent2, 1);
                int x = (int) motionEvent2.getX();
                int y = (int) motionEvent2.getY();
                DraggableViewContainer draggableViewContainer = this.A01;
                if (draggableViewContainer.A0A == null) {
                    return false;
                }
                double d = x - draggableViewContainer.A03;
                double d2 = y - draggableViewContainer.A04;
                draggableViewContainer.A03 = x;
                draggableViewContainer.A04 = y;
                C175438Gx c175438Gx = draggableViewContainer.A0J;
                double d3 = c175438Gx.A09.A00 + d;
                C175438Gx c175438Gx2 = draggableViewContainer.A0K;
                double d4 = c175438Gx2.A09.A00 + d2;
                c175438Gx.A01(d3);
                c175438Gx2.A01(d4);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                Iterator it = this.A01.A0L.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22196AhU) it.next()).AOH();
                }
                return false;
            }
        });
        this.A0L = new ArrayList();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DraggableViewContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ DraggableViewContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
