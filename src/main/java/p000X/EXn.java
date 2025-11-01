package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class EXn extends C48Q {
    public C0M4 A00;
    public GKS A01;

    /* JADX WARN: Removed duplicated region for block: B:79:0x0046  */
    @Override // p000X.C48Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C36801iO A02(Object obj) {
        boolean zA1T;
        boolean z;
        C58462jc c58462jc;
        boolean z2;
        long j;
        FXD fxd = (FXD) obj;
        GKS gks = this.A01;
        synchronized (gks) {
            zA1T = C18O.A1T((gks.A00 > 0L ? 1 : (gks.A00 == 0L ? 0 : -1)));
        }
        if (!zA1T) {
            return AbstractC100334mJ.A00();
        }
        Integer num = C0RG.A00;
        Preconditions.checkNotNull(fxd);
        if (!num.equals(fxd.A02)) {
            synchronized (gks) {
                z2 = gks.A0A;
            }
            if (!z2) {
                long jA0D = C18P.A0D(this.A00);
                GKS gks2 = this.A01;
                synchronized (gks2) {
                    j = gks2.A00;
                }
                z = jA0D - j > 14400000;
            }
        }
        synchronized (gks) {
            c58462jc = gks.A05;
        }
        return new C36801iO(z ? C0RG.A01 : C0RG.A0C, c58462jc);
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ ListenableFuture A04(Object obj) {
        ListenableFuture listenableFutureA00;
        FXD fxd = (FXD) obj;
        GKS gks = this.A01;
        Integer num = fxd.A02;
        int i = fxd.A00;
        int i2 = fxd.A01;
        synchronized (gks) {
            C32669FUv c32669FUv = gks.A08;
            listenableFutureA00 = (c32669FUv == null || (C0RG.A00.equals(num) && C0RG.A01.equals(c32669FUv.A01))) ? GKS.A00(gks, num, i, i2) : C1E6.A07(c32669FUv.A00);
        }
        return listenableFutureA00;
    }
}
