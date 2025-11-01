package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: X.2L9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2L9 extends C4IQ {
    public final long _value;

    public C2L9(long j) {
        this._value = j;
    }

    public static C2L9 A00(long j) {
        return new C2L9(j);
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
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public Number A0J() {
        return Long.valueOf(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        long j = this._value;
        String[] strArr = C83193tS.A03;
        return (j > 2147483647L || j < -2147483648L) ? Long.toString(j) : C83193tS.A0C((int) j);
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
        long j = this._value;
        return j >= -2147483648L && j <= 2147483647L;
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
        return EnumC39101mb.LONG;
    }

    @Override // p000X.C45C, p000X.C4L4
    public final void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        c4mk.A0u(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        return obj == this || (obj != null && (obj instanceof C2L9) && ((C2L9) obj)._value == this._value);
    }

    @Override // p000X.C45C
    public int hashCode() {
        long j = this._value;
        return ((int) j) ^ ((int) (j >> 32));
    }
}
