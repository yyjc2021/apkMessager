package p000X;

/* renamed from: X.8F0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8F0 {
    public int A00;
    public boolean A01;
    public final C174938Ep A02;

    public C8F0(C174938Ep c174938Ep) {
        this.A02 = c174938Ep;
    }

    public void A00(C21139A9v c21139A9v) {
        int i;
        if (c21139A9v != null) {
            C174938Ep c174938Ep = this.A02;
            if (c174938Ep.A02().mEffectManifest.frameDataNeeded) {
                QXQ qxq = (QXQ) c21139A9v.get();
                int i2 = this.A00;
                if (qxq != null && (i = qxq.A01) != -1) {
                    i2 = i;
                }
                c174938Ep.A02().updateFrame(c21139A9v, i2, this.A01);
            }
        }
    }
}
