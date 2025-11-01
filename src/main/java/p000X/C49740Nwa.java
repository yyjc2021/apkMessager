package p000X;

import com.facebook.payments.paymentmethods.model.NewPaymentOption;
import com.facebook.payments.paymentmethods.model.NewTopLevelNetBankingOption;
import com.facebook.payments.paymentmethods.model.SendPaymentBankDetails;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nwa */
/* loaded from: classes9.dex */
public final class C49740Nwa implements InterfaceC50517OWl {
    public final C47817Mok A00 = (C47817Mok) AbstractC272018e.A05(132275);

    @Override // p000X.InterfaceC50517OWl
    public /* bridge */ /* synthetic */ NewPaymentOption B1n(AbstractC38141kx abstractC38141kx) {
        AbstractC44814L6t.A1N(abstractC38141kx, "type");
        Preconditions.checkArgument(C18O.A1W(ML8.A00(C0FA.A0J(abstractC38141kx.A0G("type"), null)), ML8.NEW_TOP_LEVEL_NET_BANKING));
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "provider", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "title", null);
        SendPaymentBankDetails sendPaymentBankDetails = (SendPaymentBankDetails) this.A00.A00.A0Q(SendPaymentBankDetails.class, AbstractC93734aB.A0u(abstractC38141kx, "bank_info"));
        NewTopLevelNetBankingOption newTopLevelNetBankingOption = new NewTopLevelNetBankingOption();
        newTopLevelNetBankingOption.A02 = strA0q2;
        newTopLevelNetBankingOption.A01 = strA0q;
        newTopLevelNetBankingOption.A00 = sendPaymentBankDetails;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return newTopLevelNetBankingOption;
    }

    @Override // p000X.InterfaceC50517OWl
    public ML8 B1o() {
        return ML8.NEW_TOP_LEVEL_NET_BANKING;
    }
}
