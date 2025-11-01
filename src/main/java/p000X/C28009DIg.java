package p000X;

/* renamed from: X.DIg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28009DIg implements InterfaceC50456OTm {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C27282Crv A01;
    public final /* synthetic */ E9Y A02;
    public final /* synthetic */ String A03;

    public C28009DIg(C27282Crv c27282Crv, E9Y e9y, String str, long j) {
        this.A01 = c27282Crv;
        this.A03 = str;
        this.A00 = j;
        this.A02 = e9y;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        C27282Crv c27282Crv = this.A01;
        String str = this.A03;
        long j = this.A00;
        C27282Crv.A00(c27282Crv, this.A02, CLJ.A03, str, j);
    }
}
