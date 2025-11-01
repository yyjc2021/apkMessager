package p000X;

import java.util.Iterator;

/* renamed from: X.RRd */
/* loaded from: classes10.dex */
public final class RunnableC54878RRd implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$21";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ C53860QhX A01;

    public RunnableC54878RRd(C50921Oh3 c50921Oh3, C53860QhX c53860QhX) {
        this.A00 = c50921Oh3;
        this.A01 = c53860QhX;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).Cei(this.A01);
        }
    }
}
