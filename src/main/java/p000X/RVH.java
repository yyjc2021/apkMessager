package p000X;

import com.facebook.cameracore.mediapipeline.services.instruction.InstructionServiceListenerWrapper;
import java.util.List;

/* loaded from: classes10.dex */
public final class RVH implements Runnable {
    public static final String __redex_internal_original_name = "InstructionServiceListenerWrapper$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ InstructionServiceListenerWrapper A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ List A04;

    public RVH(InstructionServiceListenerWrapper instructionServiceListenerWrapper, List list, List list2, List list3, int i) {
        this.A01 = instructionServiceListenerWrapper;
        this.A00 = i;
        this.A03 = list;
        this.A04 = list2;
        this.A02 = list3;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC55903Rs5 interfaceC55903Rs5 = this.A01.mListener;
        if (interfaceC55903Rs5 != null) {
            int i = this.A00;
            interfaceC55903Rs5.D6j((i < 0 || i >= PfZ.values().length) ? PfZ.None : PfZ.values()[i], this.A03);
        }
    }
}
