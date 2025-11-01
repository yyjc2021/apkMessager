package p000X;

/* loaded from: classes5.dex */
public final class AU6 implements Runnable {
    public static final String __redex_internal_original_name = "RecordingThreadController$18";
    public final /* synthetic */ AbstractC52316PkX A00;
    public final /* synthetic */ InterfaceC22228Ai6 A01;
    public final /* synthetic */ C8E4 A02;

    public AU6(AbstractC52316PkX abstractC52316PkX, InterfaceC22228Ai6 interfaceC22228Ai6, C8E4 c8e4) {
        this.A02 = c8e4;
        this.A00 = abstractC52316PkX;
        this.A01 = interfaceC22228Ai6;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC52316PkX abstractC52316PkX = this.A00;
        this.A01.BtX(abstractC52316PkX instanceof C9TU ? (C9TU) abstractC52316PkX : new C9TU(abstractC52316PkX));
    }
}
