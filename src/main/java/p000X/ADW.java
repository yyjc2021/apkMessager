package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class ADW implements InterfaceC21880Abz {
    public ImmutableList A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ADW) {
                ADW adw = (ADW) obj;
                if (this.A02 != adw.A02 || this.A03 != adw.A03 || this.A04 != adw.A04 || this.A05 != adw.A05 || !C24750yX.areEqual(this.A00, adw.A00) || !C24750yX.areEqual(this.A01, adw.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A02), this.A03), this.A04), this.A05)));
    }
}
