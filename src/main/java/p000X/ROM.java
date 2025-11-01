package p000X;

/* loaded from: classes10.dex */
public final class ROM implements Runnable {
    public static final String __redex_internal_original_name = "AsyncMediaCodecDecoderCallback$flush$1$1";
    public final /* synthetic */ C51346OrA A00;

    public ROM(C51346OrA c51346OrA) {
        this.A00 = c51346OrA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51346OrA c51346OrA = this.A00;
        synchronized (c51346OrA.A09) {
            if (!c51346OrA.A06) {
                long j = c51346OrA.A00 - 1;
                c51346OrA.A00 = j;
                if (j <= 0) {
                    if (j < 0) {
                        c51346OrA.A05 = AbstractC50863Ofy.A0g();
                    } else {
                        C51346OrA.A00(c51346OrA);
                    }
                }
            }
        }
    }
}
