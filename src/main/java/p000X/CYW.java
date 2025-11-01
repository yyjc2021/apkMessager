package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class CYW {
    public InterfaceC78183kB A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CYW) {
                CYW cyw = (CYW) obj;
                if (!C24750yX.areEqual(this.A04, cyw.A04) || !C24750yX.areEqual(this.A01, cyw.A01) || !C24750yX.areEqual(this.A02, cyw.A02) || !C24750yX.areEqual(this.A03, cyw.A03) || !C24750yX.areEqual(this.A00, cyw.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A04)))));
    }
}
