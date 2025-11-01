package p000X;

import java.io.File;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class R56 implements InterfaceC164187lj {
    public final /* synthetic */ C53711QYs A00;
    public final /* synthetic */ CountDownLatch A01;
    public final /* synthetic */ C0BN A02;

    public R56(C53711QYs c53711QYs, CountDownLatch countDownLatch, C0BN c0bn) {
        this.A02 = c0bn;
        this.A00 = c53711QYs;
        this.A01 = countDownLatch;
    }

    @Override // p000X.InterfaceC164187lj
    public void Bvk(C2D2 c2d2) {
        this.A01.countDown();
    }

    @Override // p000X.InterfaceC164187lj
    public /* synthetic */ void CEJ(C1291466p c1291466p, String str) {
    }

    @Override // p000X.InterfaceC164187lj
    public void CFS(C1290466e c1290466e, String str) {
        if (c1290466e != null) {
            try {
                if (c1290466e.A01 != null) {
                    this.A02.element = true;
                } else {
                    C1291766s c1291766s = c1290466e.A03;
                    if (c1291766s != null) {
                        byte[] bArr = c1291766s.A0C;
                        C24750yX.A0G(bArr, 0);
                        String strA16 = AbstractC44812L6r.A16(bArr);
                        C53711QYs c53711QYs = this.A00;
                        File fileA01 = C5KD.A01(AnonymousClass001.A0G(AbstractC10760Rg.A0x(c53711QYs.A03.getCanonicalPath(), "/media_bank/AdvancedCrypto/", c53711QYs.A04, "/persistent")), strA16, c1290466e.A06, AbstractC1291566q.A00(C0RG.A0C), true, true);
                        if (fileA01.exists() && fileA01.isFile()) {
                            fileA01.getPath();
                            this.A02.element = true;
                        }
                    }
                }
            } finally {
                this.A01.countDown();
            }
        }
    }
}
