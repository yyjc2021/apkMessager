package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class BQQ extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQQ) {
                BQQ bqq = (BQQ) obj;
                if (this.A00 != bqq.A00 || this.A03 != bqq.A03 || !C24750yX.areEqual(this.A07, bqq.A07) || !C24750yX.areEqual(this.A04, bqq.A04) || !C24750yX.areEqual(this.A05, bqq.A05) || this.A02 != bqq.A02 || this.A01 != bqq.A01 || !C24750yX.areEqual(this.A06, bqq.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A06, (((((AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A07, AbstractC22364AkP.A00(this.A03, this.A00 * 31))) + C18P.A05(this.A05)) * 31) + this.A02) * 31) + this.A01) * 31);
    }
}
