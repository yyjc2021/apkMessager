package p000X;

import java.util.Iterator;

/* renamed from: X.Ojs */
/* loaded from: classes10.dex */
public final class RunnableC51091Ojs implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$23";
    public final /* synthetic */ C50921Oh3 A00;

    public RunnableC51091Ojs(C50921Oh3 c50921Oh3) {
        this.A00 = c50921Oh3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).C29();
        }
    }
}
