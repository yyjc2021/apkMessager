package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class RCA implements InterfaceC55827RqN {
    public C53733QZw A00;
    public C54044Qmv A01;
    public int A02;
    public final C53928Qj7 A03;
    public final C52402Pmi A04;
    public final InterfaceC55827RqN A05;
    public final C53769Qah A06;
    public final Integer A07;
    public final /* synthetic */ RCF A08;

    public RCA(C53928Qj7 c53928Qj7, C52402Pmi c52402Pmi, InterfaceC55827RqN interfaceC55827RqN, RCF rcf, C53769Qah c53769Qah, Integer num) {
        C24750yX.A0G(num, 2);
        this.A08 = rcf;
        this.A07 = num;
        this.A05 = interfaceC55827RqN;
        this.A04 = c52402Pmi;
        this.A06 = c53769Qah;
        this.A03 = c53928Qj7;
    }

    @Override // p000X.InterfaceC55827RqN
    public synchronized void Bwl(String str, int i, Map map) {
        this.A05.Bwl(str, i, map);
    }

    @Override // p000X.InterfaceC55827RqN
    public synchronized void C4m(Exception exc, Map map, int i, boolean z) {
        int i2;
        C24750yX.A0G(map, 3);
        if (!z || (i2 = this.A02) >= 5) {
            this.A05.C4m(exc, map, i, z);
        } else {
            this.A02 = i2 + 1;
            int iIntValue = this.A07.intValue();
            if (iIntValue == 0) {
                this.A08.A00.CvY(this.A00, this.A01, this);
            } else if (iIntValue != 1) {
                InterfaceC55943Rsu interfaceC55943Rsu = this.A08.A00;
                C52402Pmi c52402Pmi = this.A04;
                if (c52402Pmi == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC55943Rsu.Cv0(c52402Pmi, this);
            } else {
                this.A08.A00.CvU(this.A03, this.A04, this, this.A06);
            }
        }
    }
}
