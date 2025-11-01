package p000X;

/* renamed from: X.GrB, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35387GrB implements InterfaceC36301HNc {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C35341GqN A01;
    public final /* synthetic */ C33759FvD A02;
    public final /* synthetic */ InterfaceC36423HSd A03;
    public final /* synthetic */ C30246EEu A04;

    public C35387GrB(C35341GqN c35341GqN, C33759FvD c33759FvD, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i) {
        this.A04 = c30246EEu;
        this.A01 = c35341GqN;
        this.A03 = interfaceC36423HSd;
        this.A00 = i;
        this.A02 = c33759FvD;
    }

    @Override // p000X.InterfaceC36301HNc
    public void CXF(long j) {
        C30246EEu c30246EEu = this.A04;
        if (c30246EEu != null) {
            C35341GqN c35341GqN = this.A01;
            HRI hri = c35341GqN.A02;
            InterfaceC36423HSd interfaceC36423HSd = this.A03;
            FN5 fn5 = c35341GqN.A01;
            int i = this.A00;
            if (this.A02.A00 == -1) {
                throw AnonymousClass001.A0P("mNumTotalItems was never set!");
            }
            hri.CXG(fn5, interfaceC36423HSd, c30246EEu, i, i, -1, j);
        }
    }
}
