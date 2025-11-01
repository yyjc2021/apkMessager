package p000X;

/* renamed from: X.6lH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142356lH extends AbstractC187568s0 {
    @Override // p000X.AbstractC187568s0
    public void A02(long j) {
        this.A02.onComponentStartedWithIndex(this, j);
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }

    @Override // p000X.AbstractC187568s0
    public void A03(long j) {
        this.A02.onComponentSucceededWithIndex(this, j);
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }

    @Override // p000X.AbstractC187568s0
    public void A04(long j, boolean z) {
        this.A02.onComponentSucceededWithCache(this, j, z);
        Integer num = C0RG.A0N;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }

    @Override // p000X.AbstractC187568s0
    public void A05(long j, boolean z, boolean z2) {
        this.A02.onComponentSucceededWithNetwork(this, j, z, z2);
        Integer num = C0RG.A0Y;
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }
}
