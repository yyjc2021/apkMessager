package p000X;

import java.util.Iterator;

/* renamed from: X.RTn */
/* loaded from: classes10.dex */
public final class RunnableC54934RTn implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$28";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ byte[] A02;

    public RunnableC54934RTn(C50921Oh3 c50921Oh3, byte[] bArr, long j) {
        this.A01 = c50921Oh3;
        this.A02 = bArr;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).CHB(this.A02, this.A00);
        }
    }
}
