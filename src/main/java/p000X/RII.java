package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public abstract class RII implements InterfaceC55891Rrs {
    public InterfaceC55891Rrs A00;

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        if (!(this instanceof Pc7)) {
            return this.A00.Aks();
        }
        RIF rif = ((Pc7) this).A00;
        Map map = RIF.A0e;
        return rif.A03;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        if (!(this instanceof Pc8)) {
            return this.A00.BCb(j);
        }
        Pc8 pc8 = (Pc8) this;
        C53740Qa6 c53740Qa6BCb = pc8.A00.BCb(j);
        C53745QaB c53745QaB = c53740Qa6BCb.A00;
        long j2 = c53745QaB.A01;
        long j3 = c53745QaB.A00;
        long j4 = pc8.A01.A00;
        C53745QaB c53745QaB2 = new C53745QaB(j2, j3 + j4);
        C53745QaB c53745QaB3 = c53740Qa6BCb.A01;
        return C53740Qa6.A00(c53745QaB2, c53745QaB3.A01, c53745QaB3.A00 + j4);
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return this.A00.Bb5();
    }
}
