package p000X;

import java.util.Iterator;

/* renamed from: X.Ojv */
/* loaded from: classes10.dex */
public final class RunnableC51094Ojv implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$1";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ C6JP A01;

    public RunnableC51094Ojv(C50921Oh3 c50921Oh3, C6JP c6jp) {
        this.A00 = c50921Oh3;
        this.A01 = c6jp;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).Cdm(this.A01);
        }
    }
}
