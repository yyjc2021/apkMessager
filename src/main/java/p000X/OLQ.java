package p000X;

import com.instagram.direct.modularsync.orchestrator.MDCoreDataFetcher;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.orchestrator.MDCoreDataFetcher", m489f = "MDCoreDataFetcher.kt", i = {0, 0, 0, 0, 1, 2, 2}, m490l = {76, 82, 87}, m491m = "fetchThreadData", n = {"this", "threadId", "localOnly", "sequenceId", "this", "this", "threadDataFromNetwork"}, s = {"L$0", "L$1", "Z$0", "J$0", "L$0", "L$0", "L$1"})
/* loaded from: classes9.dex */
public final class OLQ extends C0M7 {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MDCoreDataFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLQ(MDCoreDataFetcher mDCoreDataFetcher, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = mDCoreDataFetcher;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MDCoreDataFetcher.A01(this.this$0, null, this, 0L, false);
    }
}
