package p000X;

/* renamed from: X.Otl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51464Otl extends R06 {
    public C6M3 A00;

    @Override // p000X.InterfaceC55949Rt4
    public C6M3 BKd() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C51464Otl) {
            return this.A00.equals(((C51464Otl) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.A00, 527);
    }
}
