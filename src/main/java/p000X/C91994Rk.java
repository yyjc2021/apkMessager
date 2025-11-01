package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Rk */
/* loaded from: classes3.dex */
public final class C91994Rk extends C4IQ {
    public float _value;

    public C91994Rk(float f) {
        this._value = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C91994Rk A00(float f) {
        C91994Rk c91994Rk = new C91994Rk();
        c91994Rk._value = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c91994Rk;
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
        return Float.valueOf(this._value);
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        float f = this._value;
        String[] strArr = C83193tS.A04;
        return Float.toString(f);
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
        float f = this._value;
        return f >= -2.1474836E9f && f <= 2.1474836E9f;
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && (obj instanceof C91994Rk)) {
                if (Float.compare(this._value, ((C91994Rk) obj)._value) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C45C
    public int hashCode() {
        return Float.floatToIntBits(this._value);
    }
}
