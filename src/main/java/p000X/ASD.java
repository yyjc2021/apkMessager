package p000X;

/* loaded from: classes5.dex */
public final class ASD implements Runnable {
    public static final String __redex_internal_original_name = "DedupedOrientationEventListener$triggerListener$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C8J4 A01;

    public ASD(C8J4 c8j4, int i) {
        this.A01 = c8j4;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC21969AdS interfaceC21969AdS = this.A01.A01;
        if (interfaceC21969AdS != null) {
            interfaceC21969AdS.onRotationChanged(this.A00);
        }
    }
}
