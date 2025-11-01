package p000X;

/* loaded from: classes8.dex */
public final class IXH extends AbstractC37117Hio {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;

    @Override // p000X.C4BZ
    /* renamed from: BX4 */
    public boolean isEquivalentTo(C4E4 c4e4) {
        if (!(c4e4 instanceof IXH)) {
            return false;
        }
        IXH ixh = (IXH) c4e4;
        return this.A02 == ixh.A02 && this.A03 == ixh.A03 && this.A01 == ixh.A01 && this.A00 == ixh.A00 && this.A04 == ixh.A04;
    }
}
