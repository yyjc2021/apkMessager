package p000X;

import com.facebook.cameracore.mediapipeline.services.instruction.InstructionServiceListenerWrapper;

/* renamed from: X.RLw */
/* loaded from: classes10.dex */
public final class RunnableC54752RLw implements Runnable {
    public static final String __redex_internal_original_name = "InstructionServiceListenerWrapper$4";
    public final /* synthetic */ InstructionServiceListenerWrapper A00;

    public RunnableC54752RLw(InstructionServiceListenerWrapper instructionServiceListenerWrapper) {
        this.A00 = instructionServiceListenerWrapper;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC55903Rs5 interfaceC55903Rs5 = this.A00.mListener;
        if (interfaceC55903Rs5 != null) {
            interfaceC55903Rs5.BSS();
        }
    }
}
