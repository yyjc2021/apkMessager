package p000X;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.OhC */
/* loaded from: classes10.dex */
public abstract class AbstractC50930OhC {
    public C50936OhI A02;
    public final InterfaceC55950Rt5 A06;
    public final List A07 = new ArrayList(1);
    public boolean A03 = false;
    public float A01 = 0.0f;
    public Object A05 = null;
    public float A00 = -1.0f;
    public float A04 = -1.0f;

    public AbstractC50930OhC(final List list) {
        this.A06 = list.isEmpty() ? new C127725zz() : list.size() == 1 ? new InterfaceC55950Rt5(list) { // from class: X.5zw
            public float A00 = -1.0f;
            public final C112065Mx A01;

            {
                this.A01 = (C112065Mx) list.get(0);
            }

            @Override // p000X.InterfaceC55950Rt5
            public C112065Mx Ahg() {
                return this.A01;
            }

            @Override // p000X.InterfaceC55950Rt5
            public float AmF() {
                return this.A01.A00();
            }

            @Override // p000X.InterfaceC55950Rt5
            public float BFB() {
                return this.A01.A01();
            }

            @Override // p000X.InterfaceC55950Rt5
            public boolean BVn(float f) {
                if (this.A00 == f) {
                    return true;
                }
                this.A00 = f;
                return false;
            }

            @Override // p000X.InterfaceC55950Rt5
            public boolean BcW(float f) {
                return !this.A01.A02();
            }

            @Override // p000X.InterfaceC55950Rt5
            public boolean isEmpty() {
                return false;
            }
        } : new InterfaceC55950Rt5(list) { // from class: X.603
            public final List A03;
            public C112065Mx A01 = null;
            public float A00 = -1.0f;
            public C112065Mx A02 = A00(0.0f);

            {
                this.A03 = list;
            }

            private C112065Mx A00(float f) {
                List list2 = this.A03;
                C112065Mx c112065Mx = (C112065Mx) list2.get(list2.size() - 1);
                if (f < c112065Mx.A01()) {
                    for (int size = list2.size() - 2; size >= 1; size--) {
                        c112065Mx = (C112065Mx) list2.get(size);
                        if (this.A02 == c112065Mx || f < c112065Mx.A01() || f >= c112065Mx.A00()) {
                        }
                    }
                    return (C112065Mx) list2.get(0);
                }
                return c112065Mx;
            }

            @Override // p000X.InterfaceC55950Rt5
            public C112065Mx Ahg() {
                return this.A02;
            }

            @Override // p000X.InterfaceC55950Rt5
            public float AmF() {
                return ((C112065Mx) this.A03.get(r1.size() - 1)).A00();
            }

            @Override // p000X.InterfaceC55950Rt5
            public float BFB() {
                return ((C112065Mx) this.A03.get(0)).A01();
            }

            @Override // p000X.InterfaceC55950Rt5
            public boolean BVn(float f) {
                C112065Mx c112065Mx = this.A01;
                C112065Mx c112065Mx2 = this.A02;
                if (c112065Mx == c112065Mx2 && this.A00 == f) {
                    return true;
                }
                this.A01 = c112065Mx2;
                this.A00 = f;
                return false;
            }

            @Override // p000X.InterfaceC55950Rt5
            public boolean BcW(float f) {
                C112065Mx c112065Mx = this.A02;
                if (f >= c112065Mx.A01() && f < c112065Mx.A00()) {
                    return !c112065Mx.A02();
                }
                this.A02 = A00(f);
                return true;
            }

            @Override // p000X.InterfaceC55950Rt5
            public boolean isEmpty() {
                return false;
            }
        };
    }

    public static float A01(AbstractC50930OhC abstractC50930OhC) {
        return ((Number) abstractC50930OhC.A06()).floatValue();
    }

    public static C127705zx A02(C7BG c7bg) {
        return new C127705zx(c7bg.A00);
    }

    public float A03() {
        float f = this.A04;
        if (f != -1.0f) {
            return f;
        }
        float fAmF = this.A06.AmF();
        this.A04 = fAmF;
        return fAmF;
    }

    public float A04() {
        C112065Mx c112065MxAhg = this.A06.Ahg();
        if (c112065MxAhg == null || c112065MxAhg.A02()) {
            return 0.0f;
        }
        return c112065MxAhg.A0B.getInterpolation(A05());
    }

    public float A05() {
        if (this.A03) {
            return 0.0f;
        }
        C112065Mx c112065MxAhg = this.A06.Ahg();
        if (c112065MxAhg.A02()) {
            return 0.0f;
        }
        return (this.A01 - c112065MxAhg.A01()) / (c112065MxAhg.A00() - c112065MxAhg.A01());
    }

    public Object A06() {
        Interpolator interpolator;
        float fA05 = A05();
        if (this.A02 == null && this.A06.BVn(fA05)) {
            return this.A05;
        }
        C112065Mx c112065MxAhg = this.A06.Ahg();
        Interpolator interpolator2 = c112065MxAhg.A0C;
        Object objA07 = (interpolator2 == null || (interpolator = c112065MxAhg.A0D) == null) ? A07(c112065MxAhg, A04()) : A08(c112065MxAhg, fA05, interpolator2.getInterpolation(fA05), interpolator.getInterpolation(fA05));
        this.A05 = objA07;
        return objA07;
    }

    public abstract Object A07(C112065Mx c112065Mx, float f);

    public Object A08(C112065Mx c112065Mx, float f, float f2, float f3) {
        throw AnonymousClass001.A0q("This animation does not support split dimensions!");
    }

    public void A09() {
        int i = 0;
        while (true) {
            List list = this.A07;
            if (i >= list.size()) {
                return;
            }
            ((InterfaceC55614Rlb) list.get(i)).CdE();
            i++;
        }
    }

    public void A0A(float f) {
        InterfaceC55950Rt5 interfaceC55950Rt5 = this.A06;
        if (interfaceC55950Rt5.isEmpty()) {
            return;
        }
        float fBFB = this.A00;
        float fBFB2 = fBFB;
        if (fBFB == -1.0f) {
            fBFB = interfaceC55950Rt5.BFB();
            this.A00 = fBFB;
            fBFB2 = fBFB;
        }
        if (f < fBFB) {
            if (fBFB == -1.0f) {
                fBFB2 = interfaceC55950Rt5.BFB();
                this.A00 = fBFB2;
            }
            f = fBFB2;
        } else if (f > A03()) {
            f = A03();
        }
        if (f != this.A01) {
            this.A01 = f;
            if (interfaceC55950Rt5.BcW(f)) {
                A09();
            }
        }
    }

    public void A0B(InterfaceC55614Rlb interfaceC55614Rlb) {
        this.A07.add(interfaceC55614Rlb);
    }

    public void A0C(C50936OhI c50936OhI) {
        C50936OhI c50936OhI2 = this.A02;
        if (c50936OhI2 != null) {
            c50936OhI2.A00 = null;
        }
        this.A02 = c50936OhI;
        if (c50936OhI != null) {
            c50936OhI.A00 = this;
        }
    }
}
