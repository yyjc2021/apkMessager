package p000X;

/* loaded from: classes5.dex */
public final class ASE implements Runnable {
    public static final String __redex_internal_original_name = "DisplayManagerEventListener$handleOnDisplayChanged$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C8GU A01;

    public ASE(C8GU c8gu, int i) {
        this.A01 = c8gu;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC21969AdS interfaceC21969AdS = this.A01.A02;
        if (interfaceC21969AdS != null) {
            interfaceC21969AdS.onRotationChanged(this.A00);
        }
    }
}
