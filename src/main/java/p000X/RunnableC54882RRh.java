package p000X;

import java.util.Iterator;

/* renamed from: X.RRh */
/* loaded from: classes10.dex */
public final class RunnableC54882RRh implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$32";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ boolean A01;

    public RunnableC54882RRh(C50921Oh3 c50921Oh3, boolean z) {
        this.A00 = c50921Oh3;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).CBn(this.A01);
        }
    }
}
