package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class RIS implements InterfaceC55891Rrs {
    public long A00;
    public C53740Qa6 A01;

    public RIS(long j) {
        this.A00 = j;
        C53745QaB c53745QaB = C53745QaB.A02;
        this.A01 = new C53740Qa6(c53745QaB, c53745QaB);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(InterfaceC56085Rva interfaceC56085Rva) {
        interfaceC56085Rva.CuW(new RIS(-9223372036854775807L));
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        return this.A01;
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return false;
    }
}
