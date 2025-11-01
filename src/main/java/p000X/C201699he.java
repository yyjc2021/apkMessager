package p000X;

import java.util.Set;

/* renamed from: X.9he, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201699he {
    public static volatile String A06;
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public Set A05;

    public String A00() {
        if (this.A05.contains("actionLink")) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = C33651cP.A0k;
                }
            }
        }
        return A06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201699he) {
                C201699he c201699he = (C201699he) obj;
                if (!C24750yX.areEqual(this.A00, c201699he.A00) || !C24750yX.areEqual(A00(), c201699he.A00()) || !C24750yX.areEqual(this.A02, c201699he.A02) || !C24750yX.areEqual(this.A03, c201699he.A03) || !C24750yX.areEqual(this.A04, c201699he.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(A00(), C2N6.A03(this.A00)))));
    }
}
