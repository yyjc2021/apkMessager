package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.wellbeing.harmfulcontent.forward.ratelimit.common.ForwardRateLimitListener$listenForwardRateLimitChanges$1$2", m489f = "ForwardRateLimitListener.kt", i = {0, 0, 0}, m490l = {105}, m491m = "emit", n = {"dialogDescription", "dialogLearnMoreURL", "forwardLimit"}, s = {"L$5", "L$6", "I$0"})
/* loaded from: classes9.dex */
public final class OLV extends C0M7 {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ OIB this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLV(OIB oib, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = oib;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00(null, this);
    }
}
