package p000X;

import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* renamed from: X.O6b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC49964O6b implements Runnable {
    public static final String __redex_internal_original_name = "DnsPrefetchRunnable";
    public String A00;
    public WeakReference A01;

    @Override // java.lang.Runnable
    public void run() throws UnknownHostException {
        C48710NLy c48710NLy = NBY.A01;
        String str = this.A00;
        c48710NLy.A03(LLK.__redex_internal_original_name, "Async resolving %s", str);
        try {
            InetAddress.getByName(str);
            OY0 oy0 = (OY0) this.A01.get();
            if (oy0 != null) {
                AbstractC48721NNh.A00(oy0, "runnable_dns_prefetch_success");
            }
        } catch (Exception e) {
            c48710NLy.A03(LLK.__redex_internal_original_name, "Exception during async DNS: %s", e.getMessage());
        }
        c48710NLy.A03(LLK.__redex_internal_original_name, "Done resolving %s", str);
    }
}
