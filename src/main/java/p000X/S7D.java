package p000X;

/* loaded from: classes11.dex */
public final class S7D extends S7F {
    public final /* synthetic */ S80 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S7D(S80 s80) {
        super(s80);
        this.A00 = s80;
    }

    @Override // p000X.UCI
    public TUX Bju(long j) {
        A0V(j);
        C58734Tbl c58734Tbl = ((S7F) this).A05.A0K;
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C56444S6t c56444S6t = ((C58734Tbl) objArr[i2]).A0Y.A05;
            C24750yX.A0F(c56444S6t);
            c56444S6t.A09 = C0RG.A0C;
        }
        S7F.A05(c58734Tbl.A0B.Bjs(this, c58734Tbl.A0H(), j), this);
        return this;
    }
}
