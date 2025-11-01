package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Fgf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32982Fgf {
    public long A00;
    public long A01;
    public C32421FJo A02;
    public ImmutableList A03;
    public Float A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32982Fgf) {
                C32982Fgf c32982Fgf = (C32982Fgf) obj;
                if (!C24750yX.areEqual(this.A02, c32982Fgf.A02) || this.A00 != c32982Fgf.A00 || this.A01 != c32982Fgf.A01 || !C24750yX.areEqual(this.A03, c32982Fgf.A03) || !C24750yX.areEqual(this.A04, c32982Fgf.A04) || !C24750yX.areEqual(this.A05, c32982Fgf.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A01(C2N6.A01(C2N6.A03(this.A02), this.A00), this.A01))));
    }
}
