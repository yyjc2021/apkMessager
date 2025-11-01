package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KSS implements Runnable {
    public static final String __redex_internal_original_name = "NTTypeaheadSource$1";
    public final /* synthetic */ C41965Jsa A00;

    public KSS(C41965Jsa c41965Jsa) {
        this.A00 = c41965Jsa;
    }

    @Override // java.lang.Runnable
    public void run() {
        C41965Jsa c41965Jsa = this.A00;
        Set set = C41965Jsa.A0I;
        String str = c41965Jsa.A08;
        String str2 = c41965Jsa.A0A;
        if (AbstractC29281Ij.A0A(str2)) {
            C18960nH.A0F("NTTypeaheadSource", "Received null or empty normal mQuery");
            return;
        }
        SettableFuture settableFutureA00 = C41965Jsa.A00(AbstractC36939Hfp.A00(c41965Jsa.A05), c41965Jsa, str2, str);
        C1E6.A0C(c41965Jsa.A02, new KJJ(str, c41965Jsa, 0), settableFutureA00);
    }
}
