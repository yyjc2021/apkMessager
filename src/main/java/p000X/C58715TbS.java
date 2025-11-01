package p000X;

import java.util.Arrays;

/* renamed from: X.TbS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58715TbS implements L0F {
    public long A00 = 9223372034707292159L;
    public long A01 = 0;
    public boolean A02;
    public final /* synthetic */ AbstractC56446S6v A03;

    public C58715TbS(AbstractC56446S6v abstractC56446S6v) {
        this.A03 = abstractC56446S6v;
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A03.AjX();
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A03.ApI();
    }

    @Override // p000X.L0F
    public void Cjj(AbstractC57232SjJ abstractC57232SjJ, float f) {
        AbstractC56446S6v abstractC56446S6v = this.A03;
        TDU tdu = abstractC56446S6v.A01;
        if (tdu == null) {
            tdu = new TDU();
            abstractC56446S6v.A01 = tdu;
        }
        int iA00 = AbstractC061004r.A00(tdu.A04, abstractC57232SjJ);
        if (iA00 >= 0) {
            float[] fArr = tdu.A03;
            if (fArr[iA00] != f) {
                fArr[iA00] = f;
                tdu.A02[iA00] = 1;
                return;
            } else {
                byte[] bArr = tdu.A02;
                if (bArr[iA00] == 2) {
                    bArr[iA00] = 0;
                    return;
                }
                return;
            }
        }
        int i = tdu.A00;
        AbstractC57232SjJ[] abstractC57232SjJArr = tdu.A04;
        if (i == abstractC57232SjJArr.length) {
            int i2 = i * 2;
            tdu.A04 = (AbstractC57232SjJ[]) AbstractC56224RyX.A1b(abstractC57232SjJArr, i2);
            float[] fArrCopyOf = Arrays.copyOf(tdu.A03, i2);
            C24750yX.A0C(fArrCopyOf);
            tdu.A03 = fArrCopyOf;
            byte[] bArrCopyOf = Arrays.copyOf(tdu.A02, i2);
            C24750yX.A0C(bArrCopyOf);
            tdu.A02 = bArrCopyOf;
        }
        tdu.A04[i] = abstractC57232SjJ;
        tdu.A02[i] = 3;
        tdu.A03[i] = f;
        tdu.A00++;
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ int Csv(float f) {
        return AbstractC58547TNg.A01(this, f);
    }

    @Override // p000X.UAA
    public /* synthetic */ float DF4(long j) {
        return AbstractC58469THq.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF5(float f) {
        return f / this.A03.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF9(long j) {
        return AbstractC58547TNg.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DFA(float f) {
        return f * this.A03.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFD(long j) {
        return AbstractC58547TNg.A02(this, j);
    }

    @Override // p000X.UAA
    public /* synthetic */ long DFE(float f) {
        return AbstractC58469THq.A01(this, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFF(float f) {
        return InterfaceC60178UCi.A00(this, f);
    }
}
