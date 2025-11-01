package p000X;

/* loaded from: classes11.dex */
public final class S7E extends S7F {
    public final /* synthetic */ S81 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S7E(S81 s81) {
        super(s81);
        this.A00 = s81;
    }

    @Override // p000X.UCI
    public TUX Bju(long j) {
        S81 s81 = this.A00;
        A0V(j);
        S7F.A05(s81.A01.Bjt(TUX.A0P(s81), this, j), this);
        return this;
    }
}
