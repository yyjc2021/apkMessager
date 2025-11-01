package p000X;

/* loaded from: classes11.dex */
public final class TYG implements U7G {
    public final TYR[] A00;

    public TYG(AbstractC57330SlU abstractC57330SlU, float f, float f2) {
        int iA02 = abstractC57330SlU.A02();
        TYR[] tyrArr = new TYR[iA02];
        for (int i = 0; i < iA02; i++) {
            tyrArr[i] = new TYR(f, f2, abstractC57330SlU.A01(i));
        }
        this.A00 = tyrArr;
    }

    @Override // p000X.U7G
    public /* bridge */ /* synthetic */ InterfaceC60156UBl AW0(int i) {
        return this.A00[i];
    }
}
