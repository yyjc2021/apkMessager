package p000X;

import java.util.Iterator;

/* renamed from: X.Ok3 */
/* loaded from: classes10.dex */
public final class RunnableC51098Ok3 implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$6";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public RunnableC51098Ok3(C50921Oh3 c50921Oh3, boolean z, boolean z2) {
        this.A00 = c50921Oh3;
        this.A02 = z;
        this.A01 = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).CeX(this.A02, this.A01);
        }
    }
}
