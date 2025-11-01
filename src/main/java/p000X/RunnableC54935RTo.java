package p000X;

import java.util.Iterator;

/* renamed from: X.RTo */
/* loaded from: classes10.dex */
public final class RunnableC54935RTo implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$39";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public RunnableC54935RTo(C50921Oh3 c50921Oh3, String str, String str2) {
        this.A00 = c50921Oh3;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).CJb(this.A02, this.A01);
        }
    }
}
