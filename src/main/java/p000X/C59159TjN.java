package p000X;

/* renamed from: X.TjN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59159TjN implements InterfaceC16840jB {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C59159TjN) && C24750yX.areEqual(this.A00, ((C59159TjN) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // p000X.InterfaceC16840jB
    public byte[] toByteArray() {
        String strA0Z = AbstractC10760Rg.A0Z("1:", this.A00);
        C24750yX.A0G(strA0Z, 0);
        return AbstractC44812L6r.A1Z(strA0Z);
    }

    public String toString() {
        return AbstractC93764aE.A0b("RecoveryCodeModel(recoveryCode=", this.A00);
    }
}
