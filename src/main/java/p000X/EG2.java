package p000X;

/* loaded from: classes7.dex */
public final class EG2 implements HOU {
    public final InterfaceC163977lN A00;

    @Override // p000X.HOU
    public InterfaceC163977lN Aic() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return (obj instanceof EG2) && C24750yX.areEqual(this.A00, ((EG2) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        InterfaceC163977lN interfaceC163977lN = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Optional(dataSource=");
        return AnonymousClass001.A0a(interfaceC163977lN, sbA0k);
    }
}
