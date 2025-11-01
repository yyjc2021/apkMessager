package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Rl */
/* loaded from: classes3.dex */
public final class C92004Rl extends C4IQ {
    public static final C92004Rl A00;
    public static final BigDecimal A01;
    public static final BigDecimal A02;
    public static final BigDecimal A03;
    public static final BigDecimal A04;
    public BigDecimal _value;

    static {
        BigDecimal bigDecimal = BigDecimal.ZERO;
        C92004Rl c92004Rl = new C92004Rl();
        c92004Rl._value = bigDecimal;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c92004Rl;
        A04 = BigDecimal.valueOf(-2147483648L);
        A03 = BigDecimal.valueOf(2147483647L);
        A02 = BigDecimal.valueOf(Long.MIN_VALUE);
        A01 = BigDecimal.valueOf(Long.MAX_VALUE);
    }

    public static C92004Rl A00(BigDecimal bigDecimal) {
        C92004Rl c92004Rl = new C92004Rl();
        c92004Rl._value = bigDecimal;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c92004Rl;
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
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public BigInteger A0N() throws C79403mW {
        BigDecimal bigDecimal = this._value;
        try {
            C38551lc.A00.A01(bigDecimal.scale());
            return bigDecimal.toBigInteger();
        } catch (C79403mW e) {
            throw e;
        }
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0T() {
        return this._value.compareTo(A04) >= 0 && this._value.compareTo(A03) <= 0;
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && (obj instanceof C92004Rl)) {
                BigDecimal bigDecimal = ((C92004Rl) obj)._value;
                BigDecimal bigDecimal2 = this._value;
                if (bigDecimal == null) {
                    if (bigDecimal2 == null) {
                    }
                } else if (bigDecimal2 != null && bigDecimal.compareTo(bigDecimal2) == 0) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C45C
    public int hashCode() {
        BigDecimal bigDecimal = this._value;
        if (bigDecimal == null) {
            return 0;
        }
        return AbstractC123145qx.A00(bigDecimal.doubleValue());
    }
}
