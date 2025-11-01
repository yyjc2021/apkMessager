package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.GpP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35282GpP implements InterfaceC21880Abz {
    public ImmutableList A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C35282GpP) {
                C35282GpP c35282GpP = (C35282GpP) obj;
                if (this.A03 != c35282GpP.A03 || this.A04 != c35282GpP.A04 || this.A05 != c35282GpP.A05 || !C24750yX.areEqual(this.A00, c35282GpP.A00) || !C24750yX.areEqual(this.A01, c35282GpP.A01) || !C24750yX.areEqual(this.A02, c35282GpP.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A05(this.A03), this.A04), this.A05))));
    }
}
