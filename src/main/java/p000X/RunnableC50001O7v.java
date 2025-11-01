package p000X;

/* renamed from: X.O7v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50001O7v implements Runnable {
    public static final String __redex_internal_original_name = "FbLocationOperation$1";
    public final /* synthetic */ C45197LWs A00;

    public RunnableC50001O7v(C45197LWs c45197LWs) {
        this.A00 = c45197LWs;
    }

    @Override // java.lang.Runnable
    public void run() {
        C45197LWs c45197LWs = this.A00;
        synchronized (c45197LWs) {
            if (c45197LWs.A09) {
                C48673NGf c48673NGf = c45197LWs.A04;
                if (c48673NGf != null) {
                    NPn.A02(c45197LWs);
                    c45197LWs.A03(c48673NGf);
                } else {
                    MM9 mm9 = new MM9(MGF.TIMEOUT);
                    NPn.A02(c45197LWs);
                    c45197LWs.A04(mm9);
                }
            }
        }
    }
}
