package p000X;

import com.facebook.payments.paymentmethods.model.AdditionalFields;
import com.facebook.payments.paymentmethods.model.CardFormHeaderParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.NewPaymentOption;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NwX implements InterfaceC50517OWl {
    @Override // p000X.InterfaceC50517OWl
    public /* bridge */ /* synthetic */ NewPaymentOption B1n(AbstractC38141kx abstractC38141kx) {
        CardFormHeaderParams cardFormHeaderParams;
        int i;
        MHR mhr;
        AbstractC44814L6t.A1N(abstractC38141kx, "type");
        Preconditions.checkArgument(C18O.A1W(ML8.A00(C0FA.A0J(abstractC38141kx.A0G("type"), null)), ML8.NEW_CREDIT_CARD));
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "provider", null);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = C0FA.A0G(abstractC38141kx, "available_card_types").iterator();
        while (it.hasNext()) {
            builderA0x.add((Object) FbPaymentCardType.forValue(C0FA.A0J(AbstractC44810L6p.A0V(it), null)));
        }
        ImmutableList immutableListBuild = builderA0x.build();
        Preconditions.checkArgument(!immutableListBuild.isEmpty());
        Iterable iterableA0G = C0FA.A0G(abstractC38141kx, "available_card_categories");
        C1F6 c1f6 = new C1F6();
        Iterator it2 = iterableA0G.iterator();
        while (it2.hasNext()) {
            String strA0J = C0FA.A0J(AbstractC44810L6p.A0V(it2), null);
            MHR[] mhrArrValues = MHR.values();
            int length = mhrArrValues.length;
            while (true) {
                if (i >= length) {
                    mhr = MHR.A04;
                    break;
                }
                mhr = mhrArrValues[i];
                i = mhr.values.contains(strA0J.toUpperCase(Locale.US)) ? 0 : i + 1;
            }
            c1f6.A08(mhr);
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        Preconditions.checkArgument(!immutableSetBuild.isEmpty());
        AdditionalFields additionalFieldsA00 = NewCreditCardOption.A00(C0FA.A09(abstractC38141kx, "additional_fields"));
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "title", null);
        AbstractC88674Bj abstractC88674BjA0B = C0FA.A0B(abstractC38141kx, C2L6.class, "header");
        if (abstractC88674BjA0B.A0a() || !(abstractC88674BjA0B.A0e("title") || abstractC88674BjA0B.A0e("subtitle"))) {
            cardFormHeaderParams = null;
        } else {
            AbstractC88674Bj abstractC88674BjA0B2 = C0FA.A0B(abstractC88674BjA0B, C2L6.class, "title");
            AbstractC88674Bj abstractC88674BjA0B3 = C0FA.A0B(abstractC88674BjA0B, C2L6.class, "subtitle");
            String strA0q3 = AbstractC93744aC.A0q(abstractC88674BjA0B2, "text", null);
            String strA0q4 = AbstractC93744aC.A0q(abstractC88674BjA0B3, "text", null);
            cardFormHeaderParams = new CardFormHeaderParams();
            cardFormHeaderParams.A00 = strA0q4;
            cardFormHeaderParams.A01 = strA0q3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return new NewCreditCardOption(additionalFieldsA00, cardFormHeaderParams, immutableListBuild, immutableSetBuild, strA0q, strA0q2);
    }

    @Override // p000X.InterfaceC50517OWl
    public ML8 B1o() {
        return ML8.NEW_CREDIT_CARD;
    }
}
