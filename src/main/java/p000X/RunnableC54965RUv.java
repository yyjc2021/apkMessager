package p000X;

import java.util.Iterator;

/* renamed from: X.RUv */
/* loaded from: classes10.dex */
public final class RunnableC54965RUv implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$34";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ byte[] A03;

    public RunnableC54965RUv(C50921Oh3 c50921Oh3, String str, byte[] bArr, long j) {
        this.A01 = c50921Oh3;
        this.A03 = bArr;
        this.A02 = str;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).C93(this.A02, this.A03, this.A00);
        }
    }
}
