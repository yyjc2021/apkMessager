package p000X;

/* renamed from: X.S5h, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56413S5h extends AbstractC58722TbZ implements UCW {
    public InterfaceC60051U5l A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.UCW
    public void APU(UCD ucd) {
        long j;
        AbstractC57097Sdo abstractC57097Sdo;
        float f;
        ucd.APe();
        if (this.A03) {
            j = TVs.A01;
            abstractC57097Sdo = null;
            f = 0.3f;
        } else {
            if (!this.A02 && !this.A01) {
                return;
            }
            j = TVs.A01;
            abstractC57097Sdo = null;
            f = 0.1f;
        }
        AbstractC57400Sme.A00(abstractC57097Sdo, ucd, 0.0f, 122, TSS.A02(f, j), ucd.BEG());
    }

    @Override // p000X.UCW
    public /* synthetic */ void CDs() {
    }
}
