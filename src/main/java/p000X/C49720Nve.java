package p000X;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.UserMessengerPayHistoryItemView;
import com.facebook.payments.p2p.model.Amount;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.google.common.base.Preconditions;

/* renamed from: X.Nve */
/* loaded from: classes9.dex */
public final class C49720Nve implements OUI {
    public LayoutInflater A00;
    public InterfaceC76673fl A01;
    public C48109Mtt A02;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0006  */
    @Override // p000X.OUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OUH BNu(View view, ViewGroup viewGroup, Object obj) {
        Object objA0C;
        EnumC46560MFn enumC46560MFn;
        C48049Msj c48049MsjA00;
        EnumC46560MFn enumC46560MFn2;
        if (view != null) {
            boolean z = view instanceof UserMessengerPayHistoryItemView;
            objA0C = view;
            if (!z) {
                objA0C = ECF.A0C(this.A00, viewGroup, C01932._name_removed__res_0x7f1e07e3);
            }
        }
        OUH ouh = (OUH) objA0C;
        C48109Mtt c48109Mtt = this.A02;
        Preconditions.checkArgument(obj instanceof PaymentTransaction);
        PaymentTransaction paymentTransaction = (PaymentTransaction) obj;
        boolean z2 = !AbstractC44811L6q.A0k(c48109Mtt.A02.A00).equals(paymentTransaction.A05.mId);
        AbstractC36437HSs.A1Q(c48109Mtt.A01);
        Integer num = C0RG.A00;
        Boolean boolValueOf = Boolean.valueOf(z2);
        String name = (z2 ? paymentTransaction.A05 : paymentTransaction.A06).getName();
        Amount amount = paymentTransaction.A01;
        switch (paymentTransaction.A07.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 14:
            case 15:
            case 16:
            case 17:
                enumC46560MFn2 = EnumC46560MFn.PENDING;
                c48049MsjA00 = C48109Mtt.A00(enumC46560MFn2, c48109Mtt, paymentTransaction, false);
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                enumC46560MFn2 = EnumC46560MFn.CANCELED;
                c48049MsjA00 = C48109Mtt.A00(enumC46560MFn2, c48109Mtt, paymentTransaction, false);
                break;
            case 13:
                enumC46560MFn2 = EnumC46560MFn.COMPLETED;
                c48049MsjA00 = C48109Mtt.A00(enumC46560MFn2, c48109Mtt, paymentTransaction, false);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
                enumC46560MFn = EnumC46560MFn.PENDING;
                c48049MsjA00 = C48109Mtt.A00(enumC46560MFn, c48109Mtt, paymentTransaction, true);
                break;
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
                enumC46560MFn = EnumC46560MFn.CANCELED;
                c48049MsjA00 = C48109Mtt.A00(enumC46560MFn, c48109Mtt, paymentTransaction, true);
                break;
            case 31:
            case 32:
                enumC46560MFn = EnumC46560MFn.COMPLETED;
                c48049MsjA00 = C48109Mtt.A00(enumC46560MFn, c48109Mtt, paymentTransaction, true);
                break;
            default:
                C48050Msk c48050Msk = new C48050Msk();
                c48050Msk.A01 = EnumC46560MFn.PENDING;
                c48050Msk.A00 = Typeface.DEFAULT_BOLD;
                c48050Msk.A02 = "";
                c48049MsjA00 = new C48049Msj(c48050Msk);
                break;
        }
        ouh.D1L(AbstractC44810L6p.A0A(AbstractC272018e.A09(this.A01, 65552)), new KFK(new C40792JSm(c48049MsjA00, amount, boolValueOf, num, name), z2 ? paymentTransaction.A05 : paymentTransaction.A06));
        return ouh;
    }
}
