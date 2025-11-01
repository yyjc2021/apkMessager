package p000X;

/* renamed from: X.EtK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31784EtK extends C0JW implements E92 {
    public String A00;
    public String A01;

    @Override // p000X.E92
    public String BF6() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31784EtK) && C24750yX.areEqual(this.A01, ((C31784EtK) obj).A01));
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01);
    }
}
