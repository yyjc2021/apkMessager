package p000X;

import java.util.List;

/* renamed from: X.7JI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JI extends C0JW {
    public long A00;
    public long A01;
    public Long A02;
    public Long A03;
    public String A04;
    public List A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JI) {
                C7JI c7ji = (C7JI) obj;
                if (this.A00 != c7ji.A00 || this.A01 != c7ji.A01 || !C24750yX.areEqual(this.A02, c7ji.A02) || !C24750yX.areEqual(this.A03, c7ji.A03) || !C24750yX.areEqual(this.A05, c7ji.A05) || !C24750yX.areEqual(this.A04, c7ji.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((int) this.A00) * 31) + ((int) this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31 * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A04(this.A04);
    }
}
