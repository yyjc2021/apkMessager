package p000X;

/* renamed from: X.GrC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35388GrC implements E88 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC36423HSd A01;
    public final /* synthetic */ C35347GqU A02;
    public final /* synthetic */ EMU A03;

    public C35388GrC(InterfaceC36423HSd interfaceC36423HSd, C35347GqU c35347GqU, EMU emu, int i) {
        this.A02 = c35347GqU;
        this.A01 = interfaceC36423HSd;
        this.A00 = i;
        this.A03 = emu;
    }

    @Override // p000X.E88
    public void Bum(C30246EEu c30246EEu, int i, int i2) {
        C35347GqU c35347GqU = this.A02;
        HRI hri = c35347GqU.A0C;
        if (hri != null) {
            hri.CSJ(c35347GqU.A09, this.A01, c30246EEu, i, i, i2, this.A00, this.A03.A00());
        }
    }
}
