package com.facebook.litho.widget;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import androidx.core.widget.NestedScrollView;
import com.facebook.litho.BaseMountingView;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.C0DX;
import p000X.C1HA;
import p000X.C24750yX;
import p000X.C28901Gt;
import p000X.C40286J8h;
import p000X.C79313mN;
import p000X.InterfaceC44262Ktj;
import p000X.InterfaceC44629Kzn;
import p000X.InterfaceC75713dV;

/* loaded from: classes8.dex */
public final class LithoScrollView extends NestedScrollView implements InterfaceC75713dV {
    public ViewTreeObserver.OnPreDrawListener A00;
    public BaseMountingView A01;
    public InterfaceC44262Ktj A02;
    public C40286J8h A03;
    public Integer A04;

    @Override // androidx.core.widget.NestedScrollView
    public void A0M(int i) {
        super.A0M(i);
        C40286J8h c40286J8h = this.A03;
        if (c40286J8h != null) {
            c40286J8h.A02 = true;
        }
    }

    @Override // p000X.InterfaceC75713dV
    public void Bmw(List list) {
        list.add(this.A01);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return super.dispatchNestedFling(f, f2, true);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        try {
            super.draw(canvas);
            C40286J8h c40286J8h = this.A03;
            if (c40286J8h != null) {
                c40286J8h.A00();
            }
        } catch (Throwable th) {
            C28901Gt.A01(C1HA.A03, "LITHO:NPE:LITHO_SCROLL_VIEW_DRAW", AbstractC10760Rg.A0Z("Root component: ", null), th);
            throw new C79313mN(null, null, null, th);
        }
    }

    @Override // android.view.View
    public int getSolidColor() {
        Integer num = this.A04;
        return num != null ? num.intValue() : super.getSolidColor();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        InterfaceC44262Ktj interfaceC44262Ktj = this.A02;
        return (interfaceC44262Ktj != null && interfaceC44262Ktj.C9k(motionEvent, this)) || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.A01.Bmq();
        C40286J8h c40286J8h = this.A03;
        if (c40286J8h != null) {
            if (!c40286J8h.A04 && !c40286J8h.A05) {
                c40286J8h.A04 = true;
                InterfaceC44629Kzn interfaceC44629Kzn = c40286J8h.A01;
                if (interfaceC44629Kzn != null) {
                    interfaceC44629Kzn.CS0(c40286J8h.A00, 0);
                }
            }
            c40286J8h.A03 = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA09 = AbstractC165627oS.A09(motionEvent, 1924110773);
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C40286J8h c40286J8h = this.A03;
        if (c40286J8h != null) {
            c40286J8h.A01(motionEvent);
        }
        C0DX.A0B(-1495992153, iA09);
        return zOnTouchEvent;
    }
}
