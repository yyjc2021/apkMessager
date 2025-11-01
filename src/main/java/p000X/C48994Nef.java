package p000X;

import java.util.concurrent.BlockingQueue;

/* renamed from: X.Nef */
/* loaded from: classes9.dex */
public final class C48994Nef implements InterfaceC55855Rr7 {
    public BlockingQueue A00;
    public OKT[] A01;

    @Override // p000X.InterfaceC55855Rr7
    public void A4v(OGP ogp) {
        this.A00.add(ogp);
    }

    @Override // p000X.InterfaceC55855Rr7
    public void AE2(OGP ogp) {
        BlockingQueue<OGP> blockingQueue = this.A00;
        for (OGP ogp2 : blockingQueue) {
            if (ogp2 == ogp) {
                blockingQueue.remove(ogp2);
                ogp2.A00();
            }
        }
    }

    @Override // p000X.InterfaceC55855Rr7
    public void AEG(String str) {
        BlockingQueue<OGP> blockingQueue = this.A00;
        for (OGP ogp : blockingQueue) {
            if (str.equals(ogp.A02)) {
                blockingQueue.remove(ogp);
                ogp.A00();
            }
        }
    }
}
