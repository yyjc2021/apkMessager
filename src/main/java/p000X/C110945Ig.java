package p000X;

/* renamed from: X.5Ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110945Ig extends C0JW implements InterfaceC163817l6 {
    public final String A00;

    public C110945Ig(String str) {
        this.A00 = str;
    }

    @Override // p000X.InterfaceC163817l6
    public byte[] BMf() {
        return AbstractC93744aC.A1Z(this.A00, AnonymousClass062.A05);
    }

    @Override // p000X.InterfaceC163817l6
    public String BMg() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C110945Ig) && C24750yX.areEqual(this.A00, ((C110945Ig) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("String(value=", this.A00);
    }
}
