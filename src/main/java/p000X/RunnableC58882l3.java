package p000X;

/* renamed from: X.2l3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC58882l3 implements Runnable {
    public static final String __redex_internal_original_name = "ClientSubscriptionManager$4";
    public final /* synthetic */ C27P A00;
    public final /* synthetic */ InterfaceC75913e9 A01;

    public RunnableC58882l3(C27P c27p, InterfaceC75913e9 interfaceC75913e9) {
        this.A00 = c27p;
        this.A01 = interfaceC75913e9;
    }

    @Override // java.lang.Runnable
    public void run() {
        C27P c27p = this.A00;
        InterfaceC75913e9 interfaceC75913e9 = this.A01;
        c27p.A00 = interfaceC75913e9;
        AbstractC58892l4.A02();
        interfaceC75913e9.DHZ(c27p.A03, null, c27p.A01);
    }
}
