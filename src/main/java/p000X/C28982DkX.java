package p000X;

import com.facebook.messaging.msys.thread.writewithai.controller.helper.ThreadSentMessagesFetcherHelper;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.msys.thread.writewithai.controller.helper.ThreadSentMessagesFetcherHelper", m489f = "ThreadSentMessagesFetcherHelper.kt", i = {0}, m490l = {27}, m491m = "maybeGetThreadSentMessagesForWWAIGraphQL", n = {"minMessages"}, s = {"I$0"})
/* renamed from: X.DkX */
/* loaded from: classes6.dex */
public final class C28982DkX extends C0M7 {
    public int I$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ThreadSentMessagesFetcherHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28982DkX(ThreadSentMessagesFetcherHelper threadSentMessagesFetcherHelper, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = threadSentMessagesFetcherHelper;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A01(null, null, this, 0, 0, false, false);
    }
}
