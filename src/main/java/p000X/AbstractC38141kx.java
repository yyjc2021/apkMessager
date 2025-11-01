package p000X;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;

/* renamed from: X.1kx */
/* loaded from: classes2.dex */
public abstract class AbstractC38141kx extends C4Fz implements Iterable, InterfaceC89754Go {
    public double A03() {
        return A04();
    }

    public double A04() {
        return 0.0d;
    }

    public double A05() {
        return 0.0d;
    }

    public int A06() {
        return A09(0);
    }

    public int A07() {
        return 0;
    }

    public int A08() {
        return 0;
    }

    public int A09(int i) {
        return i;
    }

    public long A0A() {
        return A0C(0L);
    }

    public long A0B() {
        return 0L;
    }

    public long A0C(long j) {
        return j;
    }

    public abstract AbstractC38141kx A0D();

    public abstract AbstractC38141kx A0E(int i);

    public abstract AbstractC38141kx A0F(String str);

    public abstract AbstractC38141kx A0G(String str);

    public abstract AbstractC38141kx A0H(String str);

    public abstract EnumC56012eo A0I();

    public Number A0J() {
        return null;
    }

    public String A0K() {
        return null;
    }

    public abstract String A0L();

    public BigDecimal A0M() {
        return BigDecimal.ZERO;
    }

    public BigInteger A0N() {
        return BigInteger.ZERO;
    }

    public Iterator A0O() {
        return C38991mN.A00;
    }

    public Iterator A0P() {
        return C38991mN.A00;
    }

    public Iterator A0Q() {
        return C38991mN.A00;
    }

    public boolean A0R() {
        return A0f(false);
    }

    public boolean A0S() {
        return false;
    }

    public boolean A0T() {
        return false;
    }

    public boolean A0U() {
        return false;
    }

    public boolean A0V() {
        return false;
    }

    public boolean A0W() {
        return false;
    }

    public boolean A0X() {
        return false;
    }

    public boolean A0Y() {
        return false;
    }

    public final boolean A0Z() {
        return A0I() == EnumC56012eo.BOOLEAN;
    }

    public final boolean A0a() {
        return A0I() == EnumC56012eo.NULL;
    }

    public final boolean A0b() {
        return A0I() == EnumC56012eo.NUMBER;
    }

    public final boolean A0c() {
        return A0I() == EnumC56012eo.STRING;
    }

    public boolean A0d(String str) {
        return A0G(str) != null;
    }

    public boolean A0e(String str) {
        AbstractC38141kx abstractC38141kxA0G = A0G(str);
        return (abstractC38141kxA0G == null || abstractC38141kxA0G.A0a()) ? false : true;
    }

    public boolean A0f(boolean z) {
        return z;
    }

    public byte[] A0g() {
        return null;
    }

    public abstract boolean equals(Object obj);

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return A0O();
    }

    public abstract String toString();
}
