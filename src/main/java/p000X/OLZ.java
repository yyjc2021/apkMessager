package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl", m489f = "MDCoreAuthoritativeStoreV1Impl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m490l = {765, 769}, m491m = "storeThreadMessage", n = {"this", "threadId", "messageId", "folder", "threadBlob", "messageBlob", "sequenceId", QplEventsProvider.TAG_IDENTIFIER, "lastActivityTimestampMs", "messageTimestampMs", "insertIfMissing", "this", "threadId", "messageId", "folder", "threadBlob", "messageBlob", "sequenceId", QplEventsProvider.TAG_IDENTIFIER, "lastActivityTimestampMs", "messageTimestampMs", "insertIfMissing"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1", "Z$0"})
/* loaded from: classes9.dex */
public final class OLZ extends C0M7 {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MDCoreAuthoritativeStoreV1Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLZ(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = mDCoreAuthoritativeStoreV1Impl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.DDb(null, null, null, null, null, this, null, null, 0L, 0L, false);
    }
}
