package p000X;

import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl", m489f = "MDCoreAuthoritativeStoreV1Impl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, m490l = {520, 547, 602, 615}, m491m = "storeInboxForSnapshotWithCallback", n = {"this", "inbox", "handleCallback", "threadEntities", "messageEntities", "messagePaginationCursorEntities", "lastThreadTimeActivityMs", "thread", "this", "inbox", "handleCallback", "threadEntities", "messageEntities", "messagePaginationCursorEntities", "lastThreadTimeActivityMs", "thread", "message", "e"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$10", "L$0"})
/* loaded from: classes9.dex */
public final class OLY extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MDCoreAuthoritativeStoreV1Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLY(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = mDCoreAuthoritativeStoreV1Impl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.DDX(null, this, null);
    }
}
