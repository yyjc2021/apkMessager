package p000X;

import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;
import java.util.Set;

/* renamed from: X.9hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201709hf {
    public static volatile CurrencyAmount A0P;
    public C209459xb A00;
    public C201369gx A01;
    public C201369gx A02;
    public CurrencyAmount A03;
    public SY0 A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public Integer A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public Set A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public CurrencyAmount A00() {
        if (this.A0L.contains("totalPrice")) {
            return this.A03;
        }
        if (A0P == null) {
            synchronized (this) {
                if (A0P == null) {
                    A0P = new CurrencyAmount("USD", BigDecimal.ZERO);
                }
            }
        }
        return A0P;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201709hf) {
                C201709hf c201709hf = (C201709hf) obj;
                if (!C24750yX.areEqual(this.A05, c201709hf.A05) || !C24750yX.areEqual(this.A0B, c201709hf.A0B) || !C24750yX.areEqual(this.A06, c201709hf.A06) || !C24750yX.areEqual(this.A00, c201709hf.A00) || !C24750yX.areEqual(this.A0C, c201709hf.A0C) || !C24750yX.areEqual(this.A01, c201709hf.A01) || !C24750yX.areEqual(this.A0D, c201709hf.A0D) || !C24750yX.areEqual(this.A0E, c201709hf.A0E) || !C24750yX.areEqual(this.A0F, c201709hf.A0F) || !C24750yX.areEqual(this.A02, c201709hf.A02) || !C24750yX.areEqual(this.A0A, c201709hf.A0A) || this.A0M != c201709hf.A0M || this.A0N != c201709hf.A0N || !C24750yX.areEqual(this.A07, c201709hf.A07) || !C24750yX.areEqual(this.A0G, c201709hf.A0G) || this.A04 != c201709hf.A04 || !C24750yX.areEqual(this.A0H, c201709hf.A0H) || !C24750yX.areEqual(this.A08, c201709hf.A08) || !C24750yX.areEqual(this.A0I, c201709hf.A0I) || !C24750yX.areEqual(this.A0J, c201709hf.A0J) || !C24750yX.areEqual(this.A09, c201709hf.A09) || this.A0O != c201709hf.A0O || !C24750yX.areEqual(this.A0K, c201709hf.A0K) || !C24750yX.areEqual(A00(), c201709hf.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A0K, C2N6.A02(C2N6.A04(this.A09, C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A04(this.A08, C2N6.A04(this.A0H, (C2N6.A04(this.A0G, C2N6.A04(this.A07, C2N6.A02(C2N6.A02(C2N6.A04(this.A0A, C2N6.A04(this.A02, C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A01, C2N6.A04(this.A0C, C2N6.A04(this.A00, C2N6.A04(this.A06, C2N6.A04(this.A0B, C2N6.A03(this.A05))))))))))), this.A0M), this.A0N))) * 31) + AbstractC165647oU.A08(this.A04)))))), this.A0O)));
    }
}
