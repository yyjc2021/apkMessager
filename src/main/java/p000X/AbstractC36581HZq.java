package p000X;

import android.content.Context;
import android.graphics.Rect;

/* renamed from: X.HZq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36581HZq extends C36585HZv implements L6O {
    public C2IB A00;
    public final C42131sw A01;

    public AbstractC36581HZq(Context context) {
        super(context);
        this.A01 = new C42131sw(null, this, AbstractC40851qU.A01);
    }

    @Override // p000X.C36585HZv
    public void A0Z(boolean z, int i, int i2, int i3, int i4) {
        C2IB c2ib = this.A00;
        if (c2ib != null) {
            C36633Hai c36633Hai = ((C36590Ha1) this).A00;
            c36633Hai.A0J(C2JP.A00(), c2ib);
            int i5 = 0;
            while (true) {
                C2IB c2ib2 = this.A00;
                if (c2ib == c2ib2) {
                    break;
                }
                if (i5 > 4) {
                    C28901Gt.A01(C1HA.A03, "RenderTreeHostView", "More than 4 recursive mount attempts. Skipping mounting the latest version.", null);
                    return;
                } else {
                    c36633Hai.A0J(C2JP.A00(), c2ib2);
                    i5++;
                    c2ib = c2ib2;
                }
            }
        }
        AbstractC22739Aqn.A00(this);
    }

    @Override // p000X.InterfaceC75923eB
    public void Bmq() {
        C36633Hai c36633Hai = ((C36590Ha1) this).A00;
        C24750yX.A0G(c36633Hai, 0);
        C20Z c20z = c36633Hai.A01;
        if (c20z != null) {
            Rect rect = new Rect();
            getLocalVisibleRect(rect);
            c20z.A04(rect);
        }
    }

    public void D40(C2IB c2ib) {
        if (this.A00 != c2ib) {
            if (c2ib == null) {
                ((C36590Ha1) this).A00.A0G();
            }
            this.A00 = c2ib;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void offsetLeftAndRight(int i) {
        if (i != 0) {
            super.offsetLeftAndRight(i);
            Bmq();
        }
    }

    @Override // android.view.View
    public void offsetTopAndBottom(int i) {
        if (i != 0) {
            super.offsetTopAndBottom(i);
            Bmq();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1115170156);
        super.onAttachedToWindow();
        ((C36590Ha1) this).A00.A0E();
        C0DX.A0C(-1519291372, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-2004419988);
        super.onDetachedFromWindow();
        ((C36590Ha1) this).A00.A0F();
        C0DX.A0C(1180704309, iA06);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C2IB c2ib = this.A00;
        if (c2ib == null) {
            setMeasuredDimension(0, 0);
        } else {
            setMeasuredDimension(c2ib.A01(), c2ib.A00());
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
            Bmq();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            Bmq();
        }
    }
}
