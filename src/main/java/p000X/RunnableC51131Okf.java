package p000X;

import java.util.Iterator;

/* renamed from: X.Okf */
/* loaded from: classes10.dex */
public final class RunnableC51131Okf implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$42";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ C52648Pqw A01;

    public RunnableC51131Okf(C50921Oh3 c50921Oh3, C52648Pqw c52648Pqw) {
        this.A00 = c50921Oh3;
        this.A01 = c52648Pqw;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.A00.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC56032Rue) it.next()).CBt(this.A01);
        }
    }
}
