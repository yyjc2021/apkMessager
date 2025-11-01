package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.service.model.cards.DeletePaymentCardParams;
import java.util.ArrayList;

/* renamed from: X.Noi */
/* loaded from: classes9.dex */
public final class C49462Noi implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "DeletePaymentCardMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0D = "delete_payment_cards";
        c864640tA0G.A0E = "DELETE";
        ECH.A1H(c864640tA0G, StringFormatUtil.formatStrLocaleSafe("p2p_%d", C18O.A0c(((DeletePaymentCardParams) obj).A00)), arrayListA0t);
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44815L6u.A0b(c867842a);
    }
}
