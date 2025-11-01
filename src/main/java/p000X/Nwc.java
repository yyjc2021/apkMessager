package p000X;

import com.facebook.payments.paymentmethods.model.BankAccount;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nwc implements InterfaceC50518OWm {
    @Override // p000X.InterfaceC50518OWm
    public /* bridge */ /* synthetic */ PaymentMethod B4u(AbstractC38141kx abstractC38141kx) {
        AbstractC44814L6t.A1N(abstractC38141kx, "bank_account");
        AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u(abstractC38141kx, "bank_account");
        String strA0J = C0FA.A0J(AbstractC93734aB.A0u(abstractC38141kxA0u, "id"), null);
        String strA0i = AbstractC44815L6u.A0i(abstractC38141kxA0u, "bank_name");
        String strA0i2 = AbstractC44815L6u.A0i(abstractC38141kxA0u, "bank_account_last_4");
        String strA0i3 = AbstractC44815L6u.A0i(abstractC38141kxA0u, "bank_code_last_4");
        BankAccount bankAccount = new BankAccount();
        bankAccount.mId = strA0J;
        bankAccount.bankName = strA0i;
        bankAccount.lastFourAccountNumber = strA0i2;
        bankAccount.lastFourRoutingNumber = strA0i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bankAccount;
    }

    @Override // p000X.InterfaceC50518OWm
    public ML4 B4v() {
        return ML4.A02;
    }
}
