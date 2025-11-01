package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Fge, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32981Fge {
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32981Fge) {
                C32981Fge c32981Fge = (C32981Fge) obj;
                if (!C24750yX.areEqual(this.A01, c32981Fge.A01) || !C24750yX.areEqual(this.A00, c32981Fge.A00) || !C24750yX.areEqual(this.A02, c32981Fge.A02) || !C24750yX.areEqual(this.A03, c32981Fge.A03) || !C24750yX.areEqual(this.A04, c32981Fge.A04) || !C24750yX.areEqual(this.A05, c32981Fge.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01))))));
    }
}
