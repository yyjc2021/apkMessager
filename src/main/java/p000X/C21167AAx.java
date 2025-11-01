package p000X;

/* renamed from: X.AAx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21167AAx implements InterfaceC50456OTm {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C56308S0a A01;
    public final /* synthetic */ C1721481w A02;
    public final /* synthetic */ C37781kC A03;

    public C21167AAx(C56308S0a c56308S0a, C1721481w c1721481w, C37781kC c37781kC, long j) {
        this.A02 = c1721481w;
        this.A00 = j;
        this.A03 = c37781kC;
        this.A01 = c56308S0a;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        C1721481w c1721481w = this.A02;
        long j = this.A00;
        C1721481w.A03(this.A03, 2, j);
        C1721481w.A01(this.A01, c1721481w, th.getMessage(), j, false);
    }
}
