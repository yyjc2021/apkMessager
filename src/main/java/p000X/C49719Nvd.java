package p000X;

import android.graphics.Typeface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.ProductMessengerPayHistoryItemView;
import com.facebook.payments.p2p.model.Amount;
import com.facebook.payments.p2p.model.CommerceOrder;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nvd */
/* loaded from: classes9.dex */
public final class C49719Nvd implements OUI {
    public LayoutInflater A00;
    public InterfaceC76673fl A01;
    public C46868MTs A02;

    @Override // p000X.OUI
    public OUH BNu(View view, ViewGroup viewGroup, Object obj) {
        KeyEvent.Callback callbackA0C = view;
        if (view == null || !(callbackA0C instanceof ProductMessengerPayHistoryItemView)) {
            callbackA0C = ECF.A0C(this.A00, viewGroup, C01932._name_removed__res_0x7f1e0678);
        }
        OUH ouh = (OUH) callbackA0C;
        C46868MTs c46868MTs = this.A02;
        Preconditions.checkArgument(obj instanceof PaymentTransaction);
        PaymentTransaction paymentTransaction = (PaymentTransaction) obj;
        CommerceOrder commerceOrder = paymentTransaction.A03;
        Preconditions.checkNotNull(commerceOrder);
        AbstractC36437HSs.A1Q(c46868MTs.A01);
        Integer num = C0RG.A01;
        Boolean boolValueOf = Boolean.valueOf(AbstractC44811L6q.A0k(c46868MTs.A02.A00).equals(String.valueOf(paymentTransaction.A06.mId)));
        String str = commerceOrder.mName;
        Amount amount = paymentTransaction.A01;
        C48050Msk c48050Msk = new C48050Msk();
        c48050Msk.A01 = EnumC46560MFn.COMPLETED;
        c48050Msk.A00 = Typeface.DEFAULT;
        long j = Long.parseLong(paymentTransaction.A0A) * 1000;
        c48050Msk.A02 = j > 0 ? AbstractC93744aC.A0l(c46868MTs.A00, c46868MTs.A03.A03(j), 2132034660) : "";
        C48049Msj c48049Msj = new C48049Msj(c48050Msk);
        String str2 = commerceOrder.mImageUrl;
        C40792JSm c40792JSm = new C40792JSm(c48049Msj, amount, boolValueOf, num, str);
        KFJ kfj = new KFJ();
        kfj.A02 = str2;
        kfj.A00 = C01892.shopping_cart_placeholder;
        kfj.A01 = c40792JSm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ouh.D1L(AbstractC44810L6p.A0A(AbstractC272018e.A09(this.A01, 65552)), kfj);
        return ouh;
    }
}
