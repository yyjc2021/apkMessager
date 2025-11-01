package p000X;

/* renamed from: X.32x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C672632x extends C0JW implements InterfaceC16840jB {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C672632x) && C24750yX.areEqual(this.A00, ((C672632x) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // p000X.InterfaceC16840jB
    public byte[] toByteArray() {
        String strA0Z = AbstractC10760Rg.A0Z("1;", this.A00);
        C24750yX.A0G(strA0Z, 0);
        byte[] bytes = strA0Z.getBytes(AnonymousClass062.A05);
        C24750yX.A0C(bytes);
        return bytes;
    }
}
