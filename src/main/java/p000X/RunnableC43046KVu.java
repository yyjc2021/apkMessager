package p000X;

/* renamed from: X.KVu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43046KVu implements Runnable {
    public static final String __redex_internal_original_name = "BKBloksActionFrxExecuteMessengerBlockActorActionWithCallbackImpl$executeCallback$1";
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ boolean A02;

    public RunnableC43046KVu(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, boolean z) {
        this.A02 = z;
        this.A01 = interfaceC44543KyP;
        this.A00 = c36624HaZ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(Boolean.valueOf(this.A02));
        AbstractC36680HbT.A00(this.A00, C36443HSz.A00(c36443HSz), this.A01);
    }
}
