package p000X;

import android.content.Context;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.RAr */
/* loaded from: classes10.dex */
public final class C54556RAr implements InterfaceC55874RrT {
    public final QZ6 A00;
    public final Context A01;
    public final InterfaceC55716RnH A02;
    public final C53917Qif A03;
    public final InterfaceC55724RnP A04;
    public final C54070Qnh A05;
    public final InterfaceC56077RvR A06;
    public final InterfaceC55875RrU A07;
    public final InterfaceC55726RnR A08;
    public final InterfaceC55877RrW A09;
    public final InterfaceC55918RsM A0A;
    public final C53913QiV A0B;
    public final InterfaceC55735Rna A0C;
    public volatile boolean A0D;
    public volatile C54557RAs A0E;

    public C54556RAr(Context context, InterfaceC55716RnH interfaceC55716RnH, C53917Qif c53917Qif, InterfaceC55724RnP interfaceC55724RnP, C54070Qnh c54070Qnh, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55875RrU interfaceC55875RrU, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, C54583RBs c54583RBs, QZ6 qz6, InterfaceC55735Rna interfaceC55735Rna, File file) {
        InterfaceC55716RnH interfaceC55716RnH2 = interfaceC55716RnH;
        AbstractC93764aE.A0k(2, interfaceC56077RvR, interfaceC55918RsM, interfaceC55726RnR);
        AbstractC165617oR.A1V(interfaceC55735Rna, 6, c53917Qif);
        C24750yX.A0G(interfaceC55875RrU, 13);
        this.A01 = context;
        this.A06 = interfaceC56077RvR;
        this.A0A = interfaceC55918RsM;
        this.A08 = interfaceC55726RnR;
        this.A09 = interfaceC55877RrW;
        this.A0C = interfaceC55735Rna;
        this.A04 = interfaceC55724RnP;
        this.A05 = c54070Qnh;
        this.A00 = qz6;
        this.A03 = c53917Qif;
        this.A07 = interfaceC55875RrU;
        this.A0B = new C53913QiV(context, c53917Qif, c54070Qnh, interfaceC56077RvR, interfaceC55726RnR, interfaceC55877RrW, interfaceC55918RsM, c54583RBs, qz6, file, C0RG.A01);
        this.A02 = interfaceC55716RnH == null ? new RAA() : interfaceC55716RnH2;
    }

    @Override // p000X.InterfaceC55874RrT
    public void ADu(String str) {
        this.A0B.A03();
        C54557RAs c54557RAs = this.A0E;
        if (c54557RAs != null) {
            c54557RAs.ADu(str);
        }
        this.A0D = true;
    }

    @Override // p000X.InterfaceC55874RrT
    public int Aye() {
        return 0;
    }

    @Override // p000X.InterfaceC55874RrT
    public void run() {
        QZ6 qz6 = this.A00;
        InterfaceC55970RtT interfaceC55970RtT = qz6.A0B;
        C52477Po1 c52477Po1 = new C52477Po1();
        c52477Po1.A00 = interfaceC55970RtT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C54044Qmv c54044QmvA02 = this.A0B.A02(new C54562RAx(c52477Po1, 1), false);
        C54562RAx c54562RAx = new C54562RAx(c52477Po1, 2);
        C53692QXa c53692QXa = new C53692QXa(qz6);
        c53692QXa.A0A = c54044QmvA02;
        c53692QXa.A09 = c54562RAx;
        QZ6 qz62 = new QZ6(c53692QXa);
        InterfaceC56077RvR interfaceC56077RvR = this.A06;
        C53733QZw c53733QZwA05 = AbstractC54083QoE.A05(interfaceC56077RvR, qz62);
        Context context = this.A01;
        InterfaceC55918RsM interfaceC55918RsM = this.A0A;
        InterfaceC55726RnR interfaceC55726RnR = this.A08;
        InterfaceC55877RrW interfaceC55877RrW = this.A09;
        InterfaceC55735Rna interfaceC55735Rna = this.A0C;
        InterfaceC55724RnP interfaceC55724RnP = this.A04;
        C54070Qnh c54070Qnh = this.A05;
        InterfaceC55875RrU interfaceC55875RrU = this.A07;
        C54557RAs c54557RAs = new C54557RAs(context, this.A02, this.A03, interfaceC55724RnP, c54070Qnh, c53733QZwA05, interfaceC56077RvR, interfaceC55875RrU, interfaceC55726RnR, interfaceC55877RrW, interfaceC55918RsM, qz62, interfaceC55735Rna);
        if (this.A0D) {
            return;
        }
        if (qz6.A0E.A0V()) {
            this.A0E = c54557RAs;
        }
        c54557RAs.run();
    }
}
