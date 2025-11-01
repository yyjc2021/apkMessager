package p000X;

import java.util.Set;

/* loaded from: classes7.dex */
public final class Fh5 {
    public EnumC32466FLi A00;
    public C30721Eau A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Set A06;

    private C30721Eau A00() {
        if (this.A06.contains("textFormatMetadata")) {
            return this.A01;
        }
        synchronized (this) {
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Fh5) {
                Fh5 fh5 = (Fh5) obj;
                if (this.A00 != fh5.A00 || !C24750yX.areEqual(this.A02, fh5.A02) || !C24750yX.areEqual(this.A03, fh5.A03) || !C24750yX.areEqual(this.A04, fh5.A04) || !C24750yX.areEqual(A00(), fh5.A00()) || !C24750yX.areEqual(this.A05, fh5.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(A00(), C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, AbstractC165647oU.A08(this.A00) + 31)))));
    }
}
