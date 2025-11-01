package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutPaymentInfo;
import com.facebook.payments.model.PaymentItemType;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuR implements OZM {
    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC44814L6t.A1N(abstractC38141kx, "payment_item_type");
        AbstractC44814L6t.A1N(abstractC38141kx, "receiver_id");
        PaymentItemType paymentItemTypeForValue = PaymentItemType.forValue(C0FA.A0J(abstractC38141kx.A0G("payment_item_type"), null));
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "receiver_id", null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "order_id");
        C2L6 c2l6 = (C2L6) C0FA.A0B(abstractC38141kx, C2L6.class, "extra_data");
        CheckoutPaymentInfo checkoutPaymentInfo = new CheckoutPaymentInfo();
        checkoutPaymentInfo.A00 = paymentItemTypeForValue;
        checkoutPaymentInfo.A03 = strA0q;
        checkoutPaymentInfo.A02 = strA0r;
        checkoutPaymentInfo.A01 = c2l6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutPaymentInfo;
    }
}
