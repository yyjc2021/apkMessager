package p000X;

import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro", m489f = "QuoteControllerCoro.kt", i = {0, 0, 0, 0}, m490l = {189}, m491m = "handlePreQuote", n = {"this", "purchaseParams", "quoteInputCacheHit", "transactionHistoryCacheHit"}, s = {"L$0", "L$1", "I$0", "I$1"})
/* renamed from: X.Dkc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28986Dkc extends C0M7 {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ QuoteControllerCoro this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28986Dkc(QuoteControllerCoro quoteControllerCoro, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = quoteControllerCoro;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return QuoteControllerCoro.A01(this.this$0, null, this);
    }
}
