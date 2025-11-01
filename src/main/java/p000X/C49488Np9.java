package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.model.verification.UserInput;
import com.facebook.payments.p2p.service.model.verification.VerifyPaymentParams;
import com.facebook.payments.p2p.service.model.verification.VerifyPaymentResult;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Np9 */
/* loaded from: classes9.dex */
public final class C49488Np9 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "VerifyPaymentMethod";
    public final C37991kY A00 = (C37991kY) AbstractC272018e.A05(98420);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C864640t c864640tA0G;
        VerifyPaymentParams verifyPaymentParams = (VerifyPaymentParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("transfer_id", String.valueOf(verifyPaymentParams.A03)));
        String str = verifyPaymentParams.A02;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("submitted_screen", str));
        }
        UserInput userInput = verifyPaymentParams.A00;
        if (userInput != null) {
            arrayListA0t.add(new BasicNameValuePair("user_input", this.A00.A0T(userInput)));
        }
        String str2 = verifyPaymentParams.A01;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("csc", str2));
        }
        if (str2 != null) {
            Object[] objArr = {C18O.A0c(verifyPaymentParams.A04)};
            c864640tA0G = AbstractC44810L6p.A0G();
            c864640tA0G.A0F = StringFormatUtil.formatStrLocaleSafe(AbstractC10760Rg.A0Z("ajax/payment/token_proxy.php?tpe=", "/%d/p2p_verification_flows"), objArr);
            c864640tA0G.A0P = true;
        } else {
            c864640tA0G = AbstractC44810L6p.A0G();
            c864640tA0G.A0F = StringFormatUtil.formatStrLocaleSafe("/%d/p2p_verification_flows", C18O.A0c(verifyPaymentParams.A04));
        }
        ECF.A1P(c864640tA0G, "p2p_verification");
        c864640tA0G.A0J = arrayListA0t;
        return AbstractC44811L6q.A0B(c864640tA0G);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        C37991kY c37991kY = this.A00;
        return c37991kY.A0L(new C4Qu(null, abstractC38141kxA0h), c37991kY._typeFactory.A0A(VerifyPaymentResult.class));
    }
}
