package p000X;

import java.util.List;

/* renamed from: X.EsA */
/* loaded from: classes7.dex */
public final class C31760EsA extends C0JW {
    public static final GJW A05 = new GJW();
    public EEv A00;
    public List A01;
    public List A02;
    public List A03;
    public List A04;

    public final int A00() {
        int iA05 = (AnonymousClass001.A1S(this.A00) ? 1 : 0) + AbstractC22359AkK.A05(this.A02) + AbstractC22359AkK.A05(this.A01) + AbstractC22359AkK.A05(this.A03);
        List list = this.A04;
        return iA05 + (list != null ? list.size() : 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31760EsA) {
                C31760EsA c31760EsA = (C31760EsA) obj;
                if (!C24750yX.areEqual(this.A00, c31760EsA.A00) || !C24750yX.areEqual(this.A02, c31760EsA.A02) || !C24750yX.areEqual(this.A01, c31760EsA.A01) || !C24750yX.areEqual(this.A03, c31760EsA.A03) || !C24750yX.areEqual(this.A04, c31760EsA.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A04);
    }
}
