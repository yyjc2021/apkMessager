package p000X;

import java.util.Iterator;

/* renamed from: X.RRi */
/* loaded from: classes10.dex */
public final class RunnableC54883RRi implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$35";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ Object A01;

    public RunnableC54883RRi(C50921Oh3 c50921Oh3, Object obj) {
        this.A00 = c50921Oh3;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).CFU(this.A01);
        }
    }
}
