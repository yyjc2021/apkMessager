package p000X;

import com.facebook.payments.paymentmethods.model.NewNetBankingOption;
import com.facebook.payments.paymentmethods.model.NewPaymentOption;
import com.facebook.payments.paymentmethods.model.SendPaymentBankDetails;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NwZ implements InterfaceC50517OWl {
    public final C47817Mok A00 = (C47817Mok) AbstractC272018e.A05(132275);

    @Override // p000X.InterfaceC50517OWl
    public /* bridge */ /* synthetic */ NewPaymentOption B1n(AbstractC38141kx abstractC38141kx) {
        AbstractC44814L6t.A1N(abstractC38141kx, "type");
        Preconditions.checkArgument(C18O.A1W(ML8.A00(C0FA.A0J(abstractC38141kx.A0G("type"), null)), ML8.NEW_NET_BANKING));
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "provider", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "title", null);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (abstractC38141kx.A0d("bank_info")) {
            AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u(abstractC38141kx, "bank_info");
            Preconditions.checkArgument(abstractC38141kxA0u.A0U());
            Preconditions.checkArgument(abstractC38141kxA0u.A08() != 0);
            Iterator it = abstractC38141kxA0u.iterator();
            while (it.hasNext()) {
                builderA0x.add(this.A00.A00.A0Q(SendPaymentBankDetails.class, it.next()));
            }
        }
        ImmutableList immutableListBuild = builderA0x.build();
        NewNetBankingOption newNetBankingOption = new NewNetBankingOption();
        newNetBankingOption.A02 = strA0q2;
        newNetBankingOption.A01 = strA0q;
        newNetBankingOption.A00 = immutableListBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return newNetBankingOption;
    }

    @Override // p000X.InterfaceC50517OWl
    public ML8 B1o() {
        return ML8.NEW_NET_BANKING;
    }
}
