package p000X;

import java.util.Set;

/* renamed from: X.JAs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40349JAs {
    public static volatile String A09;
    public float A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Set A08;

    public String A00() {
        if (this.A08.contains("progressColor")) {
            return this.A01;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                }
            }
        }
        return A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40349JAs) {
                C40349JAs c40349JAs = (C40349JAs) obj;
                if (this.A00 != c40349JAs.A00 || !C24750yX.areEqual(A00(), c40349JAs.A00()) || !C24750yX.areEqual(this.A02, c40349JAs.A02) || !C24750yX.areEqual(this.A03, c40349JAs.A03) || !C24750yX.areEqual(this.A04, c40349JAs.A04) || !C24750yX.areEqual(this.A05, c40349JAs.A05) || !C24750yX.areEqual(this.A06, c40349JAs.A06) || !C24750yX.areEqual(this.A07, c40349JAs.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(A00(), Float.floatToIntBits(this.A00) + 31)))))));
    }
}
