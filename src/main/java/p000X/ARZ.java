package p000X;

/* loaded from: classes5.dex */
public final class ARZ implements Runnable {
    public static final String __redex_internal_original_name = "ThreadUtil$2";
    public final /* synthetic */ InterfaceC22097Aff A00;
    public final /* synthetic */ Exception A01;

    public ARZ(InterfaceC22097Aff interfaceC22097Aff, Exception exc) {
        this.A00 = interfaceC22097Aff;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.ASQ(this.A01);
    }
}
