package p000X;

import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9hS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201599hS {
    public int A00;
    public CurrencyAmount A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201599hS) {
                C201599hS c201599hS = (C201599hS) obj;
                if (!C24750yX.areEqual(this.A03, c201599hS.A03) || !C24750yX.areEqual(this.A04, c201599hS.A04) || !C24750yX.areEqual(this.A02, c201599hS.A02) || !C24750yX.areEqual(this.A05, c201599hS.A05) || this.A00 != c201599hS.A00 || !C24750yX.areEqual(this.A06, c201599hS.A06) || !C24750yX.areEqual(this.A01, c201599hS.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A02, C2N6.A04(this.A04, C2N6.A03(this.A03)))) * 31) + this.A00));
    }
}
