package p000X;

import com.instagram.direct.modularsync.orchestrator.MDCoreCommandHandler;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.orchestrator.MDCoreCommandHandler", m489f = "MDCoreCommandHandler.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5}, m490l = {61, 82, 97, 121, 126, 139}, m491m = "handleCommands", n = {"this", "sequenceId", "isSuccessful", "this", "sequenceId", "isSuccessful", "this", "sequenceId", "isSuccessful", "this", "sequenceId", "isSuccessful", "this", "sequenceId", "isSuccessful", "this", "isSuccessful"}, s = {"L$0", "J$0", "I$0", "L$0", "J$0", "I$0", "L$0", "J$0", "I$0", "L$0", "J$0", "I$0", "L$0", "J$0", "I$0", "L$0", "I$0"})
/* loaded from: classes9.dex */
public final class OLP extends C0M7 {
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MDCoreCommandHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLP(MDCoreCommandHandler mDCoreCommandHandler, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = mDCoreCommandHandler;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00(null, this, 0L);
    }
}
