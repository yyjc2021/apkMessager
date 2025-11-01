package p000X;

import java.util.Iterator;

/* renamed from: X.Ojz */
/* loaded from: classes10.dex */
public final class RunnableC51097Ojz implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$4";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ String A02;

    public RunnableC51097Ojz(C50921Oh3 c50921Oh3, String str, long j) {
        this.A01 = c50921Oh3;
        this.A00 = j;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).CLy(this.A00, this.A02);
        }
    }
}
