package p000X;

import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.StoredValueAccountPaymentMethod;
import com.facebook.payments.paymentmethods.model.WalletPaymentMethod;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nwf */
/* loaded from: classes9.dex */
public final class C49743Nwf implements InterfaceC50518OWm {
    public final C1D3 A00 = AbstractC36440HSv.A0J();

    @Override // p000X.InterfaceC50518OWm
    public /* bridge */ /* synthetic */ PaymentMethod B4u(AbstractC38141kx abstractC38141kx) {
        AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u(abstractC38141kx, "wallet");
        AbstractC38141kx abstractC38141kxA0u2 = AbstractC93734aB.A0u(abstractC38141kxA0u, "balance");
        Parcelable.Creator creator = CurrencyAmount.CREATOR;
        String strA0J = C0FA.A0J(AbstractC93734aB.A0u(abstractC38141kxA0u2, "currency"), null);
        long jA0A = abstractC38141kxA0u2.A0G("amount_in_hundredths").A0A();
        Preconditions.checkNotNull(Long.valueOf(jA0A));
        CurrencyAmount currencyAmount = new CurrencyAmount(strA0J, jA0A);
        String strA0i = AbstractC44815L6u.A0i(abstractC38141kx, "title");
        String strA0i2 = AbstractC44815L6u.A0i(abstractC38141kxA0u, "id");
        String strA03 = currencyAmount.A03(C0RG.A00, this.A00.A04());
        StoredValueAccountPaymentMethod storedValueAccountPaymentMethod = new StoredValueAccountPaymentMethod();
        storedValueAccountPaymentMethod.A02 = strA0i2;
        storedValueAccountPaymentMethod.A03 = strA0i;
        storedValueAccountPaymentMethod.A01 = strA03;
        storedValueAccountPaymentMethod.A00 = currencyAmount;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        WalletPaymentMethod walletPaymentMethod = new WalletPaymentMethod();
        walletPaymentMethod.A00 = storedValueAccountPaymentMethod;
        walletPaymentMethod.A01 = strA0i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return walletPaymentMethod;
    }

    @Override // p000X.InterfaceC50518OWm
    public ML4 B4v() {
        return ML4.A0B;
    }
}
