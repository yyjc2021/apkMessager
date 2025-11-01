package p000X;

import java.util.Iterator;

/* renamed from: X.RRf */
/* loaded from: classes10.dex */
public final class RunnableC54880RRf implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$29";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C50921Oh3 A01;

    public RunnableC54880RRf(C50921Oh3 c50921Oh3, int i) {
        this.A01 = c50921Oh3;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).Bq5(this.A00);
        }
    }
}
