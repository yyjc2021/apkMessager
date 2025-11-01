package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.Dip, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class CallableC28914Dip implements Callable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C36667HbG A01;
    public final /* synthetic */ C118825ig A02;
    public final /* synthetic */ HTZ A03;
    public final /* synthetic */ C41973Jsq A04;

    public CallableC28914Dip(C36667HbG c36667HbG, C118825ig c118825ig, HTZ htz, C41973Jsq c41973Jsq, long j) {
        this.A03 = htz;
        this.A04 = c41973Jsq;
        this.A02 = c118825ig;
        this.A00 = j;
        this.A01 = c36667HbG;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        HTZ htz = this.A03;
        C41973Jsq c41973Jsq = this.A04;
        return AbstractC41833JqD.A01(this.A01, this.A02, htz, c41973Jsq, this.A00);
    }
}
