package p000X;

import java.lang.ref.ReferenceQueue;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tng, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59399Tng implements InterfaceC89484Fk {
    public static final /* synthetic */ C59399Tng A00 = new C59399Tng();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        TCG tcg = new TCG();
        RunnableC59740Twb runnableC59740Twb = RunnableC59740Twb.A00;
        ReferenceQueue referenceQueue = tcg.A00;
        Set set = tcg.A01;
        C59891TzP c59891TzP = new C59891TzP(tcg, referenceQueue);
        c59891TzP.A01 = set;
        c59891TzP.A00 = runnableC59740Twb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        set.add(c59891TzP);
        RunnableC59574Tsh runnableC59574Tsh = new RunnableC59574Tsh();
        runnableC59574Tsh.A00 = referenceQueue;
        runnableC59574Tsh.A01 = set;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Thread thread = new Thread(runnableC59574Tsh, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return tcg;
    }
}
