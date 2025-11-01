package p000X;

import java.util.Iterator;

/* renamed from: X.RTl */
/* loaded from: classes10.dex */
public final class RunnableC54932RTl implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$19";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ String A02;

    public RunnableC54932RTl(C50921Oh3 c50921Oh3, String str, long j) {
        this.A01 = c50921Oh3;
        this.A00 = j;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).CSj(this.A00, this.A02);
        }
    }
}
