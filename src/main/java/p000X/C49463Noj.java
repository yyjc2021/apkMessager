package p000X;

import android.net.Uri;
import com.facebook.payments.p2p.service.model.cards.EditPaymentCardParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Noj */
/* loaded from: classes9.dex */
public final class C49463Noj implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "EditPaymentCardMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        EditPaymentCardParams editPaymentCardParams = (EditPaymentCardParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("month", String.valueOf(editPaymentCardParams.A00)));
        arrayListA0t.add(new BasicNameValuePair("year", String.valueOf(editPaymentCardParams.A01)));
        arrayListA0t.add(new BasicNameValuePair("csc", editPaymentCardParams.A05));
        arrayListA0t.add(new BasicNameValuePair("platform_trust_token", editPaymentCardParams.A04));
        String str = editPaymentCardParams.A02;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair(ServerW3CShippingAddressConstants.POSTAL_CODE, str));
        }
        arrayListA0t.add(new BasicNameValuePair("mobile_eligibility", ConstantsKt.CAMERA_ID_FRONT));
        Uri.Builder builderA03 = AbstractC44811L6q.A03(AbstractC10760Rg.A0Z("/p2p_", editPaymentCardParams.A03));
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0F = builderA03.toString();
        ECF.A1P(c864640tA0G, "p2p_edit_cards");
        c864640tA0G.A0J = arrayListA0t;
        return AbstractC44811L6q.A0B(c864640tA0G);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC93754aD.A0r(ECG.A0h(c867842a), "credential_id");
    }
}
