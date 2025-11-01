package p000X;

import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl", m489f = "MDCoreAuthoritativeStoreV1Impl.kt", i = {0, 0, 0, 0, 0, 0}, m490l = {408}, m491m = "updateMessageCache", n = {"this", "threadId", "messageId", "messageModel", "notifyListeners", "insertIfMissing"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1"})
/* loaded from: classes9.dex */
public final class OLR extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MDCoreAuthoritativeStoreV1Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLR(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = mDCoreAuthoritativeStoreV1Impl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MDCoreAuthoritativeStoreV1Impl.A04(this.this$0, null, null, null, this, false, false);
    }
}
