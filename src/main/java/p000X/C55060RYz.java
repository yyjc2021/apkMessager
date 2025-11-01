package p000X;

import java.util.List;

/* renamed from: X.RYz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55060RYz implements InterfaceC24730yV {
    public InterfaceC24730yV A00;

    @Override // p000X.InterfaceC24730yV
    public List AZe() {
        return this.A00.AZe();
    }

    @Override // p000X.InterfaceC24730yV
    public InterfaceC09180Jh Aek() {
        return this.A00.Aek();
    }

    @Override // p000X.InterfaceC24730yV
    public boolean BZ5() {
        return this.A00.BZ5();
    }

    public boolean equals(Object obj) {
        InterfaceC24730yV interfaceC24730yV;
        InterfaceC09180Jh interfaceC09180JhAek;
        C55060RYz c55060RYz;
        if (obj == null) {
            return false;
        }
        InterfaceC24730yV interfaceC24730yV2 = this.A00;
        InterfaceC24730yV interfaceC24730yV3 = null;
        if ((obj instanceof C55060RYz) && (c55060RYz = (C55060RYz) obj) != null) {
            interfaceC24730yV3 = c55060RYz.A00;
        }
        if (!C24750yX.areEqual(interfaceC24730yV2, interfaceC24730yV3)) {
            return false;
        }
        InterfaceC09180Jh interfaceC09180JhAek2 = this.A00.Aek();
        if ((interfaceC09180JhAek2 instanceof InterfaceC09800Mt) && (obj instanceof InterfaceC24730yV) && (interfaceC24730yV = (InterfaceC24730yV) obj) != null && (interfaceC09180JhAek = interfaceC24730yV.Aek()) != null && (interfaceC09180JhAek instanceof InterfaceC09800Mt)) {
            return C24750yX.areEqual(AbstractC069308o.A00((InterfaceC09800Mt) interfaceC09180JhAek2), AbstractC069308o.A00((InterfaceC09800Mt) interfaceC09180JhAek));
        }
        return false;
    }

    @Override // p000X.InterfaceC09480Ky
    public List getAnnotations() {
        throw C0RU.createAndThrow();
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("KTypeWrapper: ");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
