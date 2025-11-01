package p000X;

import com.facebook.cameracore.mediapipeline.services.instruction.InstructionServiceListenerWrapper;

/* loaded from: classes10.dex */
public final class RQG implements Runnable {
    public static final String __redex_internal_original_name = "InstructionServiceListenerWrapper$2";
    public final /* synthetic */ InstructionServiceListenerWrapper A00;
    public final /* synthetic */ String A01;

    public RQG(InstructionServiceListenerWrapper instructionServiceListenerWrapper, String str) {
        this.A00 = instructionServiceListenerWrapper;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC55903Rs5 interfaceC55903Rs5 = this.A00.mListener;
        if (interfaceC55903Rs5 != null) {
            interfaceC55903Rs5.DAF(this.A01);
        }
    }
}
