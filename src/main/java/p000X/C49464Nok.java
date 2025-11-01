package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.service.model.cards.SetPrimaryCardParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Nok */
/* loaded from: classes9.dex */
public final class C49464Nok implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetPrimaryCardMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        SetPrimaryCardParams setPrimaryCardParams = (SetPrimaryCardParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("preset_credential_id", String.valueOf(setPrimaryCardParams.A00)), arrayListA0t);
        ECF.A1P(c864640tA0M, "p2p_credit_cards");
        ECH.A1H(c864640tA0M, StringFormatUtil.formatStrLocaleSafe("%d/p2p_settings", C18O.A0c(setPrimaryCardParams.A01)), arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44815L6u.A0b(c867842a);
    }
}
