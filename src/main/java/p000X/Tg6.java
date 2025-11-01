package p000X;

import android.graphics.Rect;

/* loaded from: classes11.dex */
public class Tg6 implements InterfaceC22257Aid {
    public int A00;
    public int A01;
    public int A02;
    public Rect A03;
    public Rect A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.InterfaceC22257Aid
    public int B4b() {
        if (!this.A06) {
            return AbstractC58313T9a.A03;
        }
        int i = AbstractC58313T9a.A09;
        return AbstractC81593qX.A02((-this.A02) + 14);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4d() {
        if (this.A06) {
            return 0;
        }
        return AbstractC58313T9a.A05;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4e() {
        if (this.A06) {
            int iB4g = B4g();
            if (this.A02 > 3 || this.A05) {
                return iB4g;
            }
            int i = AbstractC58313T9a.A09;
            return (int) (iB4g * 1.6666666f);
        }
        int i2 = this.A02;
        if (i2 == 0) {
            C78343kV.A03.A09("RtcMediaGridDefaultLayoutHelper", "NumParticipants is 0 when calculating height for CoWatch Participant", new Object[0]);
            return 0;
        }
        int iB4j = (B4j() - (B4d() * i2)) / i2;
        boolean z = this.A05;
        int iB4n = B4n();
        if (!z) {
            float f = iB4n;
            int i3 = AbstractC58313T9a.A09;
            iB4n = (int) (f * 1.6666666f);
        }
        return Math.min(iB4n, iB4j);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4f() {
        if (!this.A06) {
            return 0;
        }
        int i = AbstractC58313T9a.A09;
        return AbstractC81593qX.A02(((-0.6666667f) * this.A02) + 9.333333f);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4g() {
        if (this.A06) {
            int iB4f = B4f();
            int i = this.A01;
            Rect rect = this.A04;
            int i2 = ((i - rect.left) - rect.right) - (AbstractC58313T9a.A00 * 2);
            int iMax = Math.max(3, this.A02);
            return (i2 - (iB4f * (iMax - 1))) / iMax;
        }
        if (this.A02 > 3 || this.A05) {
            return B4e();
        }
        float fB4e = B4e();
        int i3 = AbstractC58313T9a.A09;
        return (int) (fB4e / 1.6666666f);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4h(int i, int i2, int i3, boolean z) {
        Rect rect = this.A03;
        if (rect != null) {
            return rect.height() / 2;
        }
        if (!this.A06) {
            return this.A02 > 3 ? AbstractC58313T9a.A07 : AbstractC58313T9a.A06;
        }
        if (i3 <= 0) {
            if (!z) {
                int i4 = this.A04.bottom;
                return AbstractC50863Ofy.A07(i + i4 + AbstractC58313T9a.A01, this.A02 <= 3 ? 0 : (B4j() - B4e()) / 2, i2 + i4 + AbstractC58313T9a.A0C);
            }
            i3 = AbstractC58313T9a.A0B;
        }
        return (i3 + this.A04.bottom) - (this.A02 <= 3 ? 0 : (B4j() - B4e()) / 2);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4i() {
        if (!(this instanceof C56570SIc)) {
            return this.A06 ? 80 : 8388629;
        }
        C56570SIc c56570SIc = (C56570SIc) this;
        return c56570SIc.A07 ? C273418w.A0D(c56570SIc.A06) != null ? 48 : 80 : C56570SIc.A00(c56570SIc) ? 8388627 : 8388629;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4j() {
        Rect rect = this.A03;
        if (rect != null) {
            return rect.top;
        }
        if (!this.A06) {
            return this.A00 - ((this.A02 > 3 ? AbstractC58313T9a.A07 : AbstractC58313T9a.A06) * 2);
        }
        int i = this.A01;
        Rect rect2 = this.A04;
        int iB4f = ((((i - rect2.left) - rect2.right) - (AbstractC58313T9a.A00 * 2)) - (B4f() * 2)) / 3;
        return this.A05 ? iB4f : (int) (iB4f * 1.6666666f);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4k() {
        return this.A06 ? AbstractC58313T9a.A00 : AbstractC58313T9a.A0A;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4l() {
        return this.A06 ? AbstractC58313T9a.A00 : Math.max(AbstractC58313T9a.A0A, this.A04.right + AbstractC58313T9a.A04);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4m() {
        int i;
        if (this instanceof C56570SIc) {
            C56570SIc c56570SIc = (C56570SIc) this;
            if (c56570SIc.A07) {
                if (C273418w.A0D(c56570SIc.A06) != null) {
                    return c56570SIc.A04.top;
                }
                return 0;
            }
            i = ((Tg6) c56570SIc).A02;
        } else {
            Rect rect = this.A03;
            if (rect != null) {
                return rect.top;
            }
            if (this.A06) {
                return AbstractC58313T9a.A0C;
            }
            i = this.A02;
        }
        return i > 3 ? AbstractC58313T9a.A07 : AbstractC58313T9a.A06;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4n() {
        if (this.A06) {
            return -1;
        }
        return (int) (((((this.A01 - B6D()) - B6E()) - B4k()) - B4l()) * 0.14999998f);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6A() {
        if (this instanceof C56570SIc) {
            C56570SIc c56570SIc = (C56570SIc) this;
            if (c56570SIc.A07 && C273418w.A0D(c56570SIc.A06) == null) {
                return AbstractC58313T9a.A09 / 3;
            }
            return 0;
        }
        Rect rect = this.A03;
        if (rect != null) {
            return rect.bottom;
        }
        if (this.A06) {
            return 0;
        }
        return AbstractC58313T9a.A09;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6B() {
        return this.A06 ? 49 : 8388627;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6C() {
        int iB6F;
        int iB6A;
        boolean z = this.A06;
        int i = this.A00;
        if (z) {
            Rect rect = this.A04;
            iB6F = ((i - rect.top) - B4j()) - (AbstractC58313T9a.A0C * 2);
            if (this.A03 != null) {
                return iB6F;
            }
            iB6A = rect.bottom;
        } else {
            iB6F = i - B6F();
            iB6A = B6A();
        }
        return iB6F - iB6A;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6D() {
        if (!(this instanceof C56570SIc)) {
            if (this.A06) {
                return 0;
            }
            return Math.max(AbstractC58313T9a.A08, this.A04.left + AbstractC58313T9a.A04);
        }
        C56570SIc c56570SIc = (C56570SIc) this;
        if (c56570SIc.A07) {
            return 0;
        }
        if (!C56570SIc.A00(c56570SIc)) {
            return (AbstractC58313T9a.A09 / 6) + c56570SIc.A04.left;
        }
        if (C56570SIc.A01(c56570SIc)) {
            return c56570SIc.A04.left;
        }
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6E() {
        if (!(this instanceof C56570SIc)) {
            return 0;
        }
        C56570SIc c56570SIc = (C56570SIc) this;
        if (c56570SIc.A07) {
            return 0;
        }
        return C56570SIc.A00(c56570SIc) ? Math.max(AbstractC58313T9a.A0A, c56570SIc.A04.right + AbstractC58313T9a.A04) : AbstractC58313T9a.A09 / 6;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6F() {
        int iB4m;
        int i;
        if (!(this instanceof C56570SIc)) {
            return this.A06 ? this.A04.top : AbstractC58313T9a.A09;
        }
        C56570SIc c56570SIc = (C56570SIc) this;
        if (!c56570SIc.A07) {
            return 0;
        }
        if (C273418w.A0D(c56570SIc.A06) != null) {
            iB4m = c56570SIc.B4m() + c56570SIc.B4j();
            i = AbstractC58313T9a.A09;
        } else {
            iB4m = c56570SIc.A04.top;
            i = AbstractC58313T9a.A09 / 6;
        }
        return iB4m + i;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6G() {
        if (!(this instanceof C56570SIc)) {
            if (this.A06) {
                return -1;
            }
            return (int) (((((this.A01 - B6D()) - B6E()) - B4k()) - B4l()) * 0.85f);
        }
        C56570SIc c56570SIc = (C56570SIc) this;
        if (c56570SIc.A07) {
            return c56570SIc.A01;
        }
        return (((C56570SIc.A00(c56570SIc) && C56570SIc.A01(c56570SIc)) ? c56570SIc.A01 : (int) (((c56570SIc.A01 - c56570SIc.B4k()) - c56570SIc.B4l()) * 0.85f)) - c56570SIc.B6D()) - c56570SIc.B6E();
    }
}
