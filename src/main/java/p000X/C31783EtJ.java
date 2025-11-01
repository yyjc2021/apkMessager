package p000X;

/* renamed from: X.EtJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31783EtJ extends C0JW implements E92 {
    public String A00;
    public String A01;

    @Override // p000X.E92
    public String BF6() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31783EtJ) && C24750yX.areEqual(this.A00, ((C31783EtJ) obj).A00));
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) * 31 * 31;
    }
}
