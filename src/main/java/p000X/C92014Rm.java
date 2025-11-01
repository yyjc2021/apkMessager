package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C92014Rm extends C4IQ {
    public BigInteger _value;
    public static final BigInteger A02 = BigInteger.valueOf(-2147483648L);
    public static final BigInteger A00 = BigInteger.valueOf(2147483647L);
    public static final BigInteger A03 = BigInteger.valueOf(Long.MIN_VALUE);
    public static final BigInteger A01 = BigInteger.valueOf(Long.MAX_VALUE);

    public static C92014Rm A00(BigInteger bigInteger) {
        C92014Rm c92014Rm = new C92014Rm();
        c92014Rm._value = bigInteger;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c92014Rm;
    }

    @Override // p000X.AbstractC38141kx
    public double A05() {
        return this._value.doubleValue();
    }

    @Override // p000X.AbstractC38141kx
    public int A07() {
        return this._value.intValue();
    }

    @Override // p000X.AbstractC38141kx
    public long A0B() {
        return this._value.longValue();
    }

    @Override // p000X.AbstractC38141kx
    public Number A0J() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        return this._value.toString();
    }

    @Override // p000X.AbstractC38141kx
    public BigDecimal A0M() {
        return new BigDecimal(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public BigInteger A0N() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0T() {
        return this._value.compareTo(A02) >= 0 && this._value.compareTo(A00) <= 0;
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0W() {
        return true;
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0f(boolean z) {
        return !BigInteger.ZERO.equals(this._value);
    }

    @Override // p000X.C4IQ
    public boolean A0h() {
        return this._value.compareTo(A03) >= 0 && this._value.compareTo(A01) <= 0;
    }

    @Override // p000X.AbstractC90344Jm, p000X.InterfaceC89754Go
    public EnumC39391nP AAH() {
        return EnumC39391nP.A0B;
    }

    @Override // p000X.C45C, p000X.InterfaceC89754Go
    public EnumC39101mb Bmu() {
        return EnumC39101mb.BIG_INTEGER;
    }

    @Override // p000X.C45C, p000X.C4L4
    public final void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        c4mk.A1C(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C92014Rm)) {
            return false;
        }
        return AbstractC57752iI.A00(((C92014Rm) obj)._value, this._value);
    }

    @Override // p000X.C45C
    public int hashCode() {
        BigInteger bigInteger = this._value;
        if (bigInteger == null) {
            return 0;
        }
        return bigInteger.hashCode();
    }
}
