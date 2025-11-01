package p000X;

/* loaded from: classes11.dex */
public final class TFC {
    public int A00;
    public C59779TxW A01;
    public C59779TxW A02;
    public AbstractC58722TbZ A03;
    public boolean A04;
    public final /* synthetic */ TV7 A05;

    public TFC(C59779TxW c59779TxW, C59779TxW c59779TxW2, AbstractC58722TbZ abstractC58722TbZ, TV7 tv7, int i, boolean z) {
        this.A05 = tv7;
        this.A03 = abstractC58722TbZ;
        this.A00 = i;
        this.A02 = c59779TxW;
        this.A01 = c59779TxW2;
        this.A04 = z;
    }

    public boolean A00(int i, int i2) {
        C59779TxW c59779TxW = this.A02;
        int i3 = this.A00;
        Object obj = c59779TxW.A01[i3 + i];
        Object obj2 = this.A01.A01[i3 + i2];
        return C24750yX.areEqual(obj, obj2) || obj.getClass() == obj2.getClass();
    }
}
