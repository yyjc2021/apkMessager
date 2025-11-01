package p000X;

import com.facebook.cameracore.mediapipeline.services.instruction.InstructionServiceListenerWrapper;
import redex.C$StoreFenceHelper;

/* renamed from: X.OyN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51695OyN extends AbstractC53982QkK {
    public static final C48619NCr A01 = new C48619NCr(EnumC52240Phk.A0a);
    public final InstructionServiceListenerWrapper A00;

    public C51695OyN(InterfaceC55903Rs5 interfaceC55903Rs5) {
        InstructionServiceListenerWrapper instructionServiceListenerWrapper = new InstructionServiceListenerWrapper();
        instructionServiceListenerWrapper.mUIHandler = AnonymousClass001.A09();
        instructionServiceListenerWrapper.mListener = interfaceC55903Rs5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = instructionServiceListenerWrapper;
    }
}
