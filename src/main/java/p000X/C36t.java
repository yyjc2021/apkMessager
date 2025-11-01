package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.36t, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C36t extends C4IQ {
    public short _value;

    public static C36t A00(short s) {
        C36t c36t = new C36t();
        c36t._value = s;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c36t;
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
        return Short.valueOf(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        return C83193tS.A0C(this._value);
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
        c4mk.A0g(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        return obj == this || (obj != null && (obj instanceof C36t) && ((C36t) obj)._value == this._value);
    }

    @Override // p000X.C45C
    public int hashCode() {
        return this._value;
    }
}
