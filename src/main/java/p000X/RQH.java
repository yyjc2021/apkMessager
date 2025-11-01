package p000X;

import com.facebook.cameracore.mediapipeline.services.instruction.InstructionServiceListenerWrapper;

/* loaded from: classes10.dex */
public final class RQH implements Runnable {
    public static final String __redex_internal_original_name = "InstructionServiceListenerWrapper$3";
    public final /* synthetic */ InstructionServiceListenerWrapper A00;
    public final /* synthetic */ String A01;

    public RQH(InstructionServiceListenerWrapper instructionServiceListenerWrapper, String str) {
        this.A00 = instructionServiceListenerWrapper;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC55903Rs5 interfaceC55903Rs5 = this.A00.mListener;
        if (interfaceC55903Rs5 != null) {
            interfaceC55903Rs5.DAG(this.A01);
        }
    }
}
