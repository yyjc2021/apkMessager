package p000X;

import java.util.Iterator;

/* renamed from: X.RRc */
/* loaded from: classes10.dex */
public final class RunnableC54877RRc implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$20";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ C53407QFy A01;

    public RunnableC54877RRc(C50921Oh3 c50921Oh3, C53407QFy c53407QFy) {
        this.A00 = c50921Oh3;
        this.A01 = c53407QFy;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).C99(this.A01);
        }
    }
}
