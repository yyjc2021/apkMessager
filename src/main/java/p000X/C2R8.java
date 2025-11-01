package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: X.2R8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2R8 extends C4IQ {
    public static final C2R8[] A00;
    public final int _value;

    static {
        C2R8[] c2r8Arr = new C2R8[12];
        A00 = c2r8Arr;
        int i = 0;
        do {
            c2r8Arr[i] = new C2R8(i - 1);
            i++;
        } while (i < 12);
    }

    public C2R8(int i) {
        this._value = i;
    }

    public static C2R8 A00(int i) {
        return (i > 10 || i < -1) ? new C2R8(i) : A00[i - (-1)];
    }

    @Override // p000X.AbstractC38141kx
    public double A05() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public int A07() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public long A0B() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public Number A0J() {
        return Integer.valueOf(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        int i = this._value;
        return (i >= 11 || i < 0) ? C83193tS.A0C(i) : C83193tS.A03[i];
    }

    @Override // p000X.AbstractC38141kx
    public BigDecimal A0M() {
        return BigDecimal.valueOf(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public BigInteger A0N() {
        return BigInteger.valueOf(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0T() {
        return true;
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0V() {
        return true;
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0W() {
        return true;
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0f(boolean z) {
        return this._value != 0;
    }

    @Override // p000X.C4IQ
    public boolean A0h() {
        return true;
    }

    @Override // p000X.AbstractC90344Jm, p000X.InterfaceC89754Go
    public EnumC39391nP AAH() {
        return EnumC39391nP.A0B;
    }

    @Override // p000X.C45C, p000X.InterfaceC89754Go
    public EnumC39101mb Bmu() {
        return EnumC39101mb.INT;
    }

    @Override // p000X.C45C, p000X.C4L4
    public final void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        c4mk.A0q(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        return obj == this || (obj != null && (obj instanceof C2R8) && ((C2R8) obj)._value == this._value);
    }

    @Override // p000X.C45C
    public int hashCode() {
        return this._value;
    }
}
