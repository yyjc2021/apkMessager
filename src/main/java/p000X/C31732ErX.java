package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.ErX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31732ErX extends C0JW {
    public int A00;
    public int A01;
    public C4F8 A02;
    public HeterogeneousMap A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31732ErX) {
                C31732ErX c31732ErX = (C31732ErX) obj;
                if (!C24750yX.areEqual(this.A04, c31732ErX.A04) || !C24750yX.areEqual(this.A02, c31732ErX.A02) || this.A01 != c31732ErX.A01 || this.A00 != c31732ErX.A00 || !C24750yX.areEqual(this.A03, c31732ErX.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, (((((AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A04)) + this.A01) * 31) + this.A00) * 31) + AbstractC56782gY.A00()) * 31);
    }
}
