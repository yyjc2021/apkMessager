package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.paymentmethods.cardform.protocol.model.ValidatePaymentCardBinParams;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class LxA extends LxC {
    public static final String __redex_internal_original_name = "ValidatePaymentCardBinMethod";

    @Override // p000X.AbstractC864840v
    public String A01() {
        return C18M.A00(2219);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        AbstractC44810L6p.A1F(c864640tA0G, "validate_payment_card_bin");
        c864640tA0G.A0F = StringFormatUtil.formatStrLocaleSafe("P2P_BIN_%s", ((ValidatePaymentCardBinParams) obj).A00);
        return AbstractC44812L6r.A0V(c864640tA0G, arrayListA0t);
    }
}
