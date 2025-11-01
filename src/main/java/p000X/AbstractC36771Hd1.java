package p000X;

import android.content.Context;

/* renamed from: X.Hd1 */
/* loaded from: classes8.dex */
public abstract class AbstractC36771Hd1 extends C36585HZv implements InterfaceC75923eB {
    public static final int[] A01 = AbstractC36435HSq.A1Z();
    public final C36784HdE A00;

    public AbstractC36771Hd1(Context context) {
        super(context);
        this.A00 = new C36784HdE(this);
    }

    @Override // p000X.C36585HZv
    public void A0Z(boolean z, int i, int i2, int i3, int i4) {
        C36784HdE c36784HdE = ((C36783HdD) this).A00;
        C36773Hd3 c36773Hd3 = c36784HdE.A00;
        int i5 = 0;
        if (c36784HdE.A02 && c36773Hd3 != null) {
            C49502Gb c49502Gb = C49502Gb.$redex_init_class;
            int i6 = i3 - i;
            int i7 = i4 - i2;
            c36773Hd3.A04(AbstractC49512Gc.A04(i6, i6, i7, i7), null);
            c36784HdE.A02 = false;
        }
        C2IB c2ib = c36784HdE.A01;
        if (c2ib != null) {
            C42131sw c42131sw = c36784HdE instanceof C36785HdF ? ((C36785HdF) c36784HdE).A00 : c36784HdE.A04;
            c42131sw.A0J(C2JP.A00(), c2ib);
            while (true) {
                if (C24750yX.areEqual(c2ib, c36784HdE.A01)) {
                    break;
                }
                if (i5 > 4) {
                    C28901Gt.A01(C1HA.A03, "RootHostDelegate", "More than 4 recursive mount attempts. Skipping mounting the latest version.", null);
                    break;
                } else {
                    c2ib = c36784HdE.A01;
                    c42131sw.A0J(C2JP.A00(), c2ib);
                    i5++;
                }
            }
        }
        AbstractC22739Aqn.A00(this);
    }

    public void A0a(C36773Hd3 c36773Hd3) {
        C2IB c2ib;
        C36784HdE c36784HdE = ((C36783HdD) this).A00;
        if (C24750yX.areEqual(c36784HdE.A00, c36773Hd3)) {
            return;
        }
        C36773Hd3 c36773Hd32 = c36784HdE.A00;
        if (c36773Hd32 != null) {
            c36773Hd32.A04 = null;
        }
        c36784HdE.A00 = c36773Hd3;
        if (c36773Hd3 != null) {
            C36784HdE c36784HdE2 = c36773Hd3.A04;
            if (c36784HdE2 != null && !c36784HdE2.equals(c36784HdE)) {
                throw AnonymousClass001.A0T("Must detach from previous host listener first");
            }
            c36773Hd3.A04 = c36784HdE;
            c2ib = c36773Hd3.A03;
        } else {
            c2ib = null;
        }
        if (C24750yX.areEqual(c36784HdE.A01, c2ib)) {
            return;
        }
        if (c2ib == null) {
            (c36784HdE instanceof C36785HdF ? ((C36785HdF) c36784HdE).A00 : c36784HdE.A04).A0G();
        }
        c36784HdE.A01 = c2ib;
        c36784HdE.A03.requestLayout();
    }

    @Override // p000X.InterfaceC75923eB
    public void Bmq() {
        ((C36783HdD) this).A00.Bmq();
    }

    @Override // android.view.View
    public void offsetLeftAndRight(int i) {
        super.offsetLeftAndRight(i);
        Bmq();
    }

    @Override // android.view.View
    public void offsetTopAndBottom(int i) {
        super.offsetTopAndBottom(i);
        Bmq();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1522178918);
        super.onAttachedToWindow();
        C36784HdE c36784HdE = ((C36783HdD) this).A00;
        (c36784HdE instanceof C36785HdF ? ((C36785HdF) c36784HdE).A00 : c36784HdE.A04).A0E();
        C0DX.A0C(-2142187806, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1729796356);
        super.onDetachedFromWindow();
        C36784HdE c36784HdE = ((C36783HdD) this).A00;
        (c36784HdE instanceof C36785HdF ? ((C36785HdF) c36784HdE).A00 : c36784HdE.A04).A0F();
        C0DX.A0C(1596863422, iA06);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C36784HdE c36784HdE = ((C36783HdD) this).A00;
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        long jA00 = AbstractC49552Gg.A00(i, i2);
        int[] iArr = A01;
        C24750yX.A0G(iArr, 1);
        if (C49502Gb.A08(jA00) && C49502Gb.A07(jA00)) {
            c36784HdE.A02 = true;
            iArr[0] = C49502Gb.A01(jA00);
            iArr[1] = C49502Gb.A00(jA00);
        } else {
            C36773Hd3 c36773Hd3 = c36784HdE.A00;
            if (c36773Hd3 == null) {
                super.onMeasure(i, i2);
                return;
            } else {
                c36773Hd3.A04(jA00, iArr);
                c36784HdE.A02 = false;
            }
        }
        setMeasuredDimension(iArr[0], iArr[1]);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        Bmq();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Bmq();
    }
}
