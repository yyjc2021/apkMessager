package p000X;

import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator", m489f = "MDCoreDeltaHandlingOrchestrator.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, m490l = {290, 294, 304}, m491m = "processApplicatorResultsSerially", n = {"this", "delta", "result", "applicator", "sequenceId", "this", "delta", "applicator", "deltaProcessedResult", "sequenceId", "this", "delta", "sequenceId"}, s = {"L$0", "L$1", "L$3", "L$4", "J$0", "L$0", "L$1", "L$3", "L$4", "J$0", "L$0", "L$1", "J$0"})
/* renamed from: X.Kcf */
/* loaded from: classes8.dex */
public final class C43297Kcf extends C0M7 {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MDCoreDeltaHandlingOrchestrator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43297Kcf(MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = mDCoreDeltaHandlingOrchestrator;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MDCoreDeltaHandlingOrchestrator.A01(this.this$0, null, this, null);
    }
}
