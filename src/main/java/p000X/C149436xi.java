package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C149436xi extends C0L1 implements Function1 {
    public C149436xi(Object obj) {
        super(1, obj, AbstractC22421AlL.class, "getMessageSender", "getMessageSender(Lcom/facebook/messaging/model/threadkey/ThreadKey;)Lcom/facebook/xapp/messaging/composer/broadcast/threadview/MessageSender;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadKey threadKey = (ThreadKey) obj;
        C24750yX.A0G(threadKey, 0);
        return ((AbstractC22421AlL) this.receiver).A0S(threadKey);
    }
}
