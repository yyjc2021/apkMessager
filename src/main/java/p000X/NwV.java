package p000X;

import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.NewPaymentOption;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class NwV implements InterfaceC50516OWk {
    @Override // p000X.InterfaceC50516OWk
    public /* bridge */ /* synthetic */ NewPaymentOption B1n(AbstractC38141kx abstractC38141kx) {
        AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u(abstractC38141kx, "available_card_types");
        Preconditions.checkArgument(abstractC38141kxA0u.A0U());
        Preconditions.checkArgument(AnonymousClass001.A1N(abstractC38141kxA0u.A08()));
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = abstractC38141kxA0u.iterator();
        while (it.hasNext()) {
            builderA0x.add((Object) FbPaymentCardType.forValue(C0FA.A0J(AbstractC44810L6p.A0V(it), null)));
        }
        return new NewCreditCardOption(null, null, builderA0x.build(), null, null, null);
    }

    @Override // p000X.InterfaceC50516OWk
    public ML8 B1o() {
        return ML8.NEW_CREDIT_CARD;
    }
}
