package p000X;

/* renamed from: X.6ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146076ro implements InterfaceC22186AhF {
    public final int A00;

    public C146076ro(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC22186AhF
    public int Apc() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22186AhF
    public boolean Ar6() {
        return false;
    }

    @Override // p000X.InterfaceC22186AhF
    public boolean Ar7() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C146076ro) && this.A00 == ((C146076ro) obj).A00);
    }

    public int hashCode() {
        return ((((this.A00 + 31) * 31) + 1237) * 31) + 1237;
    }
}
