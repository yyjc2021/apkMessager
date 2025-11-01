package p000X;

import com.facebook.messaging.aibot.psi.util.PsiUtil;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.psi.util.PsiUtil", m489f = "PsiUtil.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, m490l = {186, 187, 188, 189}, m491m = "processQueryMessagesResults", n = {"mailbox", "resultDictionaryWithNames", "threadIdString", "threadId", "destination$iv$iv", "messageInfo", "senderId", "currentUserId", "mailbox", "resultDictionaryWithNames", "threadIdString", "threadId", "destination$iv$iv", "messageInfo", "senderName", "senderId", "currentUserId", "mailbox", "resultDictionaryWithNames", "threadIdString", "threadId", "destination$iv$iv", "messageInfo", "threadName", "senderName", "currentUserId", "mailbox", "resultDictionaryWithNames", "threadIdString", "threadId", "destination$iv$iv", "messageInfo", "threadName", "senderName", "profilePicUrl", "currentUserId"}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$7", "L$8", "J$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "J$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "J$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "L$10", "J$0"})
/* renamed from: X.OLa */
/* loaded from: classes9.dex */
public final class C50305OLa extends C0M7 {
    public long J$0;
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
    public final /* synthetic */ PsiUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50305OLa(PsiUtil psiUtil, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = psiUtil;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return PsiUtil.A02(this.this$0, null, null, this, 0L);
    }
}
