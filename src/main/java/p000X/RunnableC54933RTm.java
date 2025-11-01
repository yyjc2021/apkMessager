package p000X;

import java.util.Iterator;

/* renamed from: X.RTm */
/* loaded from: classes10.dex */
public final class RunnableC54933RTm implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$25";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;

    public RunnableC54933RTm(C50921Oh3 c50921Oh3, String str, boolean z) {
        this.A00 = c50921Oh3;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).Bw5(this.A01, this.A02);
        }
    }
}
