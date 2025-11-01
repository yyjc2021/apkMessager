package p000X;

import java.util.concurrent.TimeoutException;

/* loaded from: classes10.dex */
public final class ROJ implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaCompositionPlayer$release$1";
    public final /* synthetic */ RBW A00;

    public ROJ(RBW rbw) {
        this.A00 = rbw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RBW rbw = this.A00;
        if (!rbw.A0v || rbw.A0S) {
            return;
        }
        RBW.A0I(rbw, new TimeoutException("release timed out: check after 5 secs"), true);
    }
}
