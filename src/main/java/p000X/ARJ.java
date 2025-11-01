package p000X;

/* loaded from: classes5.dex */
public final class ARJ implements Runnable {
    public static final String __redex_internal_original_name = "CameraCaptureCoordinator$6";
    public final /* synthetic */ A6J A00;
    public final /* synthetic */ Exception A01;

    public ARJ(A6J a6j, Exception exc) {
        this.A00 = a6j;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC22158Agm interfaceC22158Agm = this.A00.A0A;
        if (interfaceC22158Agm != null) {
            interfaceC22158Agm.onError(this.A01);
        }
    }
}
