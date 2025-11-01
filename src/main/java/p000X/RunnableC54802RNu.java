package p000X;

import java.util.Iterator;

/* renamed from: X.RNu */
/* loaded from: classes10.dex */
public final class RunnableC54802RNu implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$2";
    public final /* synthetic */ C50921Oh3 A00;

    public RunnableC54802RNu(C50921Oh3 c50921Oh3) {
        this.A00 = c50921Oh3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).C6f();
        }
    }
}
