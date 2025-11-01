package p000X;

import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.OFp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50181OFp implements Runnable {
    public static final String __redex_internal_original_name = "PttRequestImpl$1";
    public final /* synthetic */ C82663sU A00;
    public final /* synthetic */ OVC A01;
    public final /* synthetic */ NLX A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Set A04;
    public final /* synthetic */ Executor A05;

    public RunnableC50181OFp(C82663sU c82663sU, OVC ovc, NLX nlx, String str, Set set, Executor executor) {
        this.A02 = nlx;
        this.A00 = c82663sU;
        this.A03 = str;
        this.A04 = set;
        this.A01 = ovc;
        this.A05 = executor;
    }

    @Override // java.lang.Runnable
    public void run() {
        NLX nlx = this.A02;
        NLX.A00(this.A00, this.A01, nlx, null, this.A03, this.A04, this.A05);
    }
}
