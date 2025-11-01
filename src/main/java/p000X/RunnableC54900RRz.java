package p000X;

/* renamed from: X.RRz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54900RRz implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaCompositionPlayer$doSendRendererEvent$1";
    public final /* synthetic */ RBW A00;
    public final /* synthetic */ QRI A01;

    public RunnableC54900RRz(RBW rbw, QRI qri) {
        this.A00 = rbw;
        this.A01 = qri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RBW rbw = this.A00;
        QRI qri = this.A01;
        C54094Qom c54094Qom = rbw.A11;
        if (c54094Qom == null) {
            throw AnonymousClass001.A0O();
        }
        qri.A01(c54094Qom.A0K());
    }
}
