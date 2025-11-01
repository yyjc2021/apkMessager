package p000X;

import com.facebook.payments.checkout.configuration.model.PaymentParticipant;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuX implements OZM {
    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("title"), null);
        Preconditions.checkNotNull(strA0J);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "subtitle", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "image_url", null);
        PaymentParticipant paymentParticipant = new PaymentParticipant();
        paymentParticipant.A02 = strA0J;
        paymentParticipant.A01 = strA0q;
        paymentParticipant.A00 = strA0q2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paymentParticipant;
    }
}
