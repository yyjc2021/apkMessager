package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.RPm */
/* loaded from: classes10.dex */
public final class RunnableC54835RPm implements Runnable {
    public static final String __redex_internal_original_name = "GlobalGestureListener$GestureHandler$2";
    public final /* synthetic */ C53757QaQ A00;
    public final /* synthetic */ InterfaceC55812eU A01;

    public RunnableC54835RPm(C53757QaQ c53757QaQ, InterfaceC55812eU interfaceC55812eU) {
        this.A00 = c53757QaQ;
        this.A01 = interfaceC55812eU;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC55812eU interfaceC55812eU = this.A01;
        C24750yX.A0G(interfaceC55812eU, 0);
        if (AbstractC12100Xa.A15(AbstractC16250gj.A1H("navigation", "navigation_v2"), interfaceC55812eU.Amv())) {
            Iterator itA0u = C18O.A0u(this.A00.A0B);
            while (itA0u.hasNext()) {
                ((List) itA0u.next()).add(interfaceC55812eU);
            }
        }
    }
}
