package p000X;

/* loaded from: classes5.dex */
public final class AP8 implements Runnable {
    public static final String __redex_internal_original_name = "MediaPipelineController$RenderManagerDelegateImpl$2";
    public final /* synthetic */ C8D6 A00;

    public AP8(C8D6 c8d6) {
        this.A00 = c8d6;
    }

    @Override // java.lang.Runnable
    public void run() {
        C8D2 c8d2;
        A6J a6j;
        C8E2 c8e2 = this.A00.A00.A03;
        if (c8e2 == null || (a6j = (c8d2 = c8e2.A00).A06) == null) {
            return;
        }
        InterfaceC22263Aij interfaceC22263Aij = a6j.A07;
        if (interfaceC22263Aij == null || !interfaceC22263Aij.Bab()) {
            c8d2.A0e.BfJ("camera_first_frame_rendered", "CaptureCoordinator", null, AbstractC165607oQ.A06(c8d2));
        }
    }
}
