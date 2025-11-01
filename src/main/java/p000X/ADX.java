package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class ADX implements InterfaceC21880Abz {
    public ImmutableList A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ADX) {
                ADX adx = (ADX) obj;
                if (this.A02 != adx.A02 || this.A03 != adx.A03 || !C24750yX.areEqual(this.A00, adx.A00) || !C24750yX.areEqual(this.A01, adx.A01) || this.A04 != adx.A04 || this.A05 != adx.A05 || this.A06 != adx.A06 || this.A07 != adx.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A02(C2N6.A05(this.A02), this.A03))), this.A04), this.A05), this.A06), this.A07);
    }
}
