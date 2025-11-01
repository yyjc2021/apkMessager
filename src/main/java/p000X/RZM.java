package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZM implements InterfaceC56218RyM {
    public final InterfaceC55896Rrx A00;

    public RZM(InterfaceC55896Rrx interfaceC55896Rrx) {
        this.A00 = interfaceC55896Rrx;
    }

    public static RZM A00(InterfaceC55896Rrx interfaceC55896Rrx) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new RZM(interfaceC55896Rrx);
    }

    @Override // p000X.InterfaceC55845Rqs
    public Rl4 AVZ() {
        return this.A00.AVZ();
    }

    @Override // p000X.InterfaceC55845Rqs
    public QNR Cga() {
        return this.A00.Cga();
    }

    public boolean equals(Object obj) {
        return (obj instanceof RZM) && C24750yX.areEqual(this.A00, ((RZM) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BasicFormatStructure(");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
