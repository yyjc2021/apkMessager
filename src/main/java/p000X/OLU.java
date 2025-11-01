package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl", m489f = "MDCoreAuthoritativeStoreV1Impl.kt", i = {0, 0, 0, 0, 0, 0, 0}, m490l = {629}, m491m = "storeThread", n = {"this", "threadId", "folder", "threadBlob", "sequenceId", QplEventsProvider.TAG_IDENTIFIER, "lastActivityTimestampMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
/* loaded from: classes9.dex */
public final class OLU extends C0M7 {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MDCoreAuthoritativeStoreV1Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLU(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = mDCoreAuthoritativeStoreV1Impl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.DDa(null, null, null, null, this, null, 0L);
    }
}
