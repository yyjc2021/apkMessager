package p000X;

import java.util.Set;

/* loaded from: classes7.dex */
public final class GL6 {
    public static volatile String A08;
    public static volatile String A09;
    public int A00;
    public int A01;
    public FL5 A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Set A07;

    private String A00() {
        if (this.A07.contains("entryPoint")) {
            return null;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = "people_tab";
                }
            }
        }
        return A08;
    }

    private String A01() {
        if (this.A07.contains("uiSection")) {
            return null;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = "life_events";
                }
            }
        }
        return A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GL6) {
                GL6 gl6 = (GL6) obj;
                if (this.A00 != gl6.A00 || !C24750yX.areEqual(this.A03, gl6.A03) || !C24750yX.areEqual(this.A04, gl6.A04) || this.A01 != gl6.A01 || !C24750yX.areEqual(A00(), gl6.A00()) || !C24750yX.areEqual(this.A05, gl6.A05) || !C24750yX.areEqual(this.A06, gl6.A06) || this.A02 != gl6.A02 || !C24750yX.areEqual(A01(), gl6.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), (C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(A00(), (C2N6.A04(this.A04, C2N6.A04(this.A03, this.A00 + 31)) * 31) + this.A01))) * 31) + AbstractC165647oU.A08(this.A02));
    }
}
