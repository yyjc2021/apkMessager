package p000X;

import android.os.Handler;
import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OPA extends C0RQ implements Function1 {
    public final /* synthetic */ String $cvvInputText;
    public final /* synthetic */ C57162hE $cvvTextInputHandle;
    public final /* synthetic */ C57162hE $expiryMonthYearInputHandle;
    public final /* synthetic */ String $expiryMonthYearInputText;
    public final /* synthetic */ boolean $isSelectedCardExpired;
    public final /* synthetic */ CardDetails $selectedCard;
    public final /* synthetic */ Function1 $setHasEnteredValidPan;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C46143Lrx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OPA(C46143Lrx c46143Lrx, C479229a c479229a, C57162hE c57162hE, C57162hE c57162hE2, CardDetails cardDetails, String str, String str2, Function1 function1, boolean z) {
        super(1);
        this.this$0 = c46143Lrx;
        this.$selectedCard = cardDetails;
        this.$setHasEnteredValidPan = function1;
        this.$isSelectedCardExpired = z;
        this.$expiryMonthYearInputText = str;
        this.$cvvInputText = str2;
        this.$this_render = c479229a;
        this.$expiryMonthYearInputHandle = c57162hE;
        this.$cvvTextInputHandle = c57162hE2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Handler handlerA09;
        Runnable oav;
        C27484Cvt c27484Cvt = (C27484Cvt) obj;
        C24750yX.A0G(c27484Cvt, 0);
        this.this$0.A06.setValue(c27484Cvt.A00());
        boolean zA0C = NQ7.A0C(this.$selectedCard, c27484Cvt.A00());
        AbstractC165617oR.A1Z(this.$setHasEnteredValidPan, zA0C);
        if (zA0C) {
            if (this.$isSelectedCardExpired && this.$expiryMonthYearInputText.length() == 0) {
                handlerA09 = AnonymousClass001.A09();
                oav = new OAU(this.$this_render, this.$expiryMonthYearInputHandle);
            } else if (this.$cvvInputText.length() == 0) {
                handlerA09 = AnonymousClass001.A09();
                oav = new OAV(this.$this_render, this.$cvvTextInputHandle);
            }
            handlerA09.post(oav);
        }
        return C0Es.A00;
    }
}
