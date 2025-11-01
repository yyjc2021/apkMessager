package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutConfiguration;
import com.facebook.payments.checkout.configuration.model.CheckoutContentConfiguration;
import com.facebook.payments.checkout.configuration.model.CheckoutPaymentInfo;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuA implements OZM {
    public MWE A00;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC44814L6t.A1N(abstractC38141kx, "payment_info");
        MWE mwe = this.A00;
        CheckoutPaymentInfo checkoutPaymentInfo = (CheckoutPaymentInfo) OZM.A00(mwe.A0A, abstractC38141kx, "payment_info", str);
        AbstractC44814L6t.A1N(abstractC38141kx, "order_status_model");
        ML5 ml5 = (ML5) OZM.A00(mwe.A0C, abstractC38141kx, "order_status_model", str);
        CheckoutContentConfiguration checkoutContentConfiguration = (CheckoutContentConfiguration) AbstractC44813L6s.A0K((str.equals("1.1") || str.equals("1.1.1")) ? mwe.A02 : mwe.A0K).CgU(abstractC38141kx.A0G("content_configuration"), str);
        CheckoutConfiguration checkoutConfiguration = new CheckoutConfiguration();
        checkoutConfiguration.A03 = str;
        checkoutConfiguration.A01 = checkoutPaymentInfo;
        checkoutConfiguration.A02 = ml5;
        checkoutConfiguration.A00 = checkoutContentConfiguration;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutConfiguration;
    }
}
