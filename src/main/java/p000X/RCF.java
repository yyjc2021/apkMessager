package p000X;

/* loaded from: classes10.dex */
public final class RCF implements InterfaceC55943Rsu {
    public InterfaceC55943Rsu A00;

    @Override // p000X.InterfaceC55943Rsu
    public InterfaceC55942Rst BAJ() {
        return this.A00.BAJ();
    }

    @Override // p000X.InterfaceC55943Rsu
    public void Cut(C52402Pmi c52402Pmi, InterfaceC55827RqN interfaceC55827RqN) {
        this.A00.Cut(c52402Pmi, interfaceC55827RqN);
    }

    @Override // p000X.InterfaceC55943Rsu
    public void Cv0(C52402Pmi c52402Pmi, InterfaceC55827RqN interfaceC55827RqN) {
        this.A00.Cv0(c52402Pmi, new RCA(null, c52402Pmi, interfaceC55827RqN, this, null, C0RG.A0C));
    }

    @Override // p000X.InterfaceC55943Rsu
    public void CvU(C53928Qj7 c53928Qj7, C52402Pmi c52402Pmi, InterfaceC55827RqN interfaceC55827RqN, C53769Qah c53769Qah) {
        this.A00.CvU(c53928Qj7, c52402Pmi, new RCA(c53928Qj7, c52402Pmi, interfaceC55827RqN, this, c53769Qah, C0RG.A01), c53769Qah);
    }

    @Override // p000X.InterfaceC55943Rsu
    public void CvY(C53733QZw c53733QZw, C54044Qmv c54044Qmv, InterfaceC55827RqN interfaceC55827RqN) {
        InterfaceC55943Rsu interfaceC55943Rsu = this.A00;
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 4);
        RCA rca = new RCA(null, null, interfaceC55827RqN, this, null, num);
        rca.A00 = c53733QZw;
        rca.A01 = c54044Qmv;
        interfaceC55943Rsu.CvY(c53733QZw, c54044Qmv, rca);
    }
}
