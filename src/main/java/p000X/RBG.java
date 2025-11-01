package p000X;

/* loaded from: classes10.dex */
public final class RBG implements InterfaceC55727RnS {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public String A08;

    @Override // p000X.InterfaceC55727RnS
    public boolean BX3(InterfaceC55727RnS interfaceC55727RnS) {
        if (!(interfaceC55727RnS instanceof RBG)) {
            return false;
        }
        RBG rbg = (RBG) interfaceC55727RnS;
        return this.A04 == rbg.A04 && this.A06 == rbg.A06 && this.A05 == rbg.A05 && this.A02 == rbg.A02 && this.A01 == rbg.A01 && C24750yX.areEqual(this.A08, rbg.A08);
    }
}
