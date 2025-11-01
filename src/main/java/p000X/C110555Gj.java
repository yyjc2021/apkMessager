package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: X.5Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110555Gj extends C4IQ {
    public final double _value;

    public C110555Gj(double d) {
        this._value = d;
    }

    public static C110555Gj A00(double d) {
        return new C110555Gj(d);
    }

    @Override // p000X.AbstractC38141kx
    public double A05() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public int A07() {
        return (int) this._value;
    }

    @Override // p000X.AbstractC38141kx
    public long A0B() {
        return (long) this._value;
    }

    @Override // p000X.AbstractC38141kx
    public Number A0J() {
        return Double.valueOf(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        double d = this._value;
        String[] strArr = C83193tS.A04;
        return Double.toString(d);
    }

    @Override // p000X.AbstractC38141kx
    public BigDecimal A0M() {
        return BigDecimal.valueOf(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public BigInteger A0N() {
        return BigDecimal.valueOf(this._value).toBigInteger();
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0T() {
        double d = this._value;
        return d >= -2.147483648E9d && d <= 2.147483647E9d;
    }

    @Override // p000X.C4IQ
    public boolean A0h() {
        double d = this._value;
        return d >= -9.223372036854776E18d && d <= 9.223372036854776E18d;
    }

    @Override // p000X.C4IQ
    public boolean A0i() {
        double d = this._value;
        return Double.isNaN(d) || Double.isInfinite(d);
    }

    @Override // p000X.AbstractC90344Jm, p000X.InterfaceC89754Go
    public EnumC39391nP AAH() {
        return EnumC39391nP.A0A;
    }

    @Override // p000X.C45C, p000X.InterfaceC89754Go
    public EnumC39101mb Bmu() {
        return EnumC39101mb.DOUBLE;
    }

    @Override // p000X.C45C, p000X.C4L4
    public final void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        c4mk.A0o(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && (obj instanceof C110555Gj)) {
                if (Double.compare(this._value, ((C110555Gj) obj)._value) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C45C
    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this._value);
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }
}
