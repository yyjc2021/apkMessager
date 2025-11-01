package p000X;

/* loaded from: classes10.dex */
public final class RQE implements Runnable {
    public static final String __redex_internal_original_name = "BoomerangOutputFrameHandler$3$1";
    public final /* synthetic */ RunnableC54749RLt A00;
    public final /* synthetic */ C55182Rc2 A01;

    public RQE(RunnableC54749RLt runnableC54749RLt, C55182Rc2 c55182Rc2) {
        this.A00 = runnableC54749RLt;
        this.A01 = c55182Rc2;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        QEO qeo = this.A00.A00.A09;
        C55182Rc2 c55182Rc2 = this.A01;
        R72 r72 = qeo.A00;
        C9TU c9tu = new C9TU("Failed to capture frames", c55182Rc2);
        InterfaceC22228Ai6 interfaceC22228Ai6 = r72.A06;
        if (interfaceC22228Ai6 != null) {
            interfaceC22228Ai6.BtX(c9tu);
            r72.A06 = null;
        }
        R72.A01(r72);
        R72.A03(r72);
    }
}
