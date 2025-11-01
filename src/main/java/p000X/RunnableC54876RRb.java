package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.RRb */
/* loaded from: classes10.dex */
public final class RunnableC54876RRb implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$17";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ List A01;

    public RunnableC54876RRb(C50921Oh3 c50921Oh3, List list) {
        this.A00 = c50921Oh3;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).Bz2(this.A01);
        }
    }
}
