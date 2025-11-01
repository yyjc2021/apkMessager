package p000X;

/* renamed from: X.RPn */
/* loaded from: classes10.dex */
public final class RunnableC54836RPn implements Runnable {
    public static final String __redex_internal_original_name = "GlobalGestureListener$GestureHandler$3";
    public final /* synthetic */ C53757QaQ A00;
    public final /* synthetic */ InterfaceC55812eU A01;

    public RunnableC54836RPn(C53757QaQ c53757QaQ, InterfaceC55812eU interfaceC55812eU) {
        this.A00 = c53757QaQ;
        this.A01 = interfaceC55812eU;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC55812eU interfaceC55812eU = this.A01;
        if (interfaceC55812eU.An0() != null) {
            this.A00.A04 = interfaceC55812eU;
        }
        C53757QaQ.A00(this.A00);
    }
}
