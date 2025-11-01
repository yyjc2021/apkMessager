package p000X;

import com.facebook.payments.paymentmethods.model.NewPayPalOption;
import com.facebook.payments.paymentmethods.model.NewPaymentOption;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NwY implements InterfaceC50517OWl {
    @Override // p000X.InterfaceC50517OWl
    public /* bridge */ /* synthetic */ NewPaymentOption B1n(AbstractC38141kx abstractC38141kx) {
        Preconditions.checkArgument(C18O.A1W(ML8.A00(C0FA.A0J(abstractC38141kx.A0G("type"), null)), ML8.NEW_PAYPAL));
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "url", null);
        Preconditions.checkArgument(C53A.A01(C0C4.A04(strA0q)));
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "title", null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "login_ref_id", null);
        NewPayPalOption newPayPalOption = new NewPayPalOption();
        newPayPalOption.A02 = strA0q2;
        newPayPalOption.A01 = strA0q;
        newPayPalOption.A00 = strA0q3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return newPayPalOption;
    }

    @Override // p000X.InterfaceC50517OWl
    public ML8 B1o() {
        return ML8.NEW_PAYPAL;
    }
}
