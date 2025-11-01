package p000X;

import android.content.res.Resources;
import android.preference.Preference;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.payments.p2p.model.PartialPaymentCard;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.PaymentMethodWithBalance;

/* renamed from: X.LIe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44993LIe extends Preference {
    public PaymentMethod A00;

    public boolean A00() {
        PaymentMethod paymentMethod = this.A00;
        if (!(paymentMethod instanceof PaymentCard)) {
            if (paymentMethod instanceof PayPalBillingAgreement) {
                return ((PayPalBillingAgreement) paymentMethod).A04;
            }
            return false;
        }
        PaymentCard paymentCard = (PaymentCard) paymentMethod;
        if (paymentCard instanceof PartialPaymentCard) {
            throw new IllegalAccessError("Cannot access IsDefaultReceiving for locally constructed PaymentCard");
        }
        return paymentCard.A0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
    @Override // android.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBindView(View view) {
        int i;
        boolean zBbK;
        int color;
        super.onBindView(view);
        ImageView imageViewA0k = AbstractC36435HSq.A0k(view, R.id._name_removed__res_0x7f0b015c);
        Resources resources = getContext().getResources();
        PaymentMethod paymentMethod = this.A00;
        if (paymentMethod instanceof PaymentMethodWithBalance) {
            i = C01892.cc_placeholder;
        } else if (paymentMethod instanceof PayPalBillingAgreement) {
            i = C01892.rectangular_paypal;
        } else if (paymentMethod instanceof FbPaymentCard) {
            FbPaymentCard fbPaymentCard = (FbPaymentCard) paymentMethod;
            Integer numAo1 = fbPaymentCard.Ao1();
            if (numAo1 == null || numAo1.intValue() != 0) {
                int iOrdinal = fbPaymentCard.Ao2().ordinal();
                if (iOrdinal == 1) {
                    i = C01892.cc_amex;
                } else if (iOrdinal == 2) {
                    i = C01892.cc_discover;
                } else if (iOrdinal != 4) {
                    i = C01892.cc_visa;
                    if (iOrdinal != 6) {
                    }
                } else {
                    i = C01892.cc_mc;
                }
            } else {
                i = C01892.cc_cb;
            }
        }
        imageViewA0k.setImageDrawable(resources.getDrawable(i));
        TextView textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b10c9);
        String strAkG = paymentMethod.AkG(getContext().getResources());
        if (paymentMethod instanceof PaymentCard) {
            PaymentCard paymentCard = (PaymentCard) paymentMethod;
            Resources resources2 = getContext().getResources();
            MHE mhe = paymentCard.A03;
            strAkG = mhe.cardType.isPresent() ? StringFormatUtil.formatStrLocaleSafe("%s %s \u2022%s", FbPaymentCardType.forValue(paymentCard.A05).mPaymentCardType.humanReadableName, resources2.getString(AnonymousClass001.A01(mhe.cardType.get())), paymentCard.A08) : AbstractC47324MgC.A00(paymentCard);
        }
        textViewA0D.setText(strAkG);
        TextView textViewA0B = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b10ca);
        textViewA0B.setVisibility(AbstractC165627oS.A01(A00() ? 1 : 0));
        PaymentMethod paymentMethod2 = this.A00;
        if (!(paymentMethod2 instanceof FbPaymentCard)) {
            if (paymentMethod2 instanceof PayPalBillingAgreement) {
                zBbK = ((PayPalBillingAgreement) paymentMethod2).A05;
            }
            textViewA0B.setVisibility(A00() ? 0 : 8);
            textViewA0B.setText(2132032958);
            color = getContext().getColor(C01872._name_removed__res_0x7f18025b);
            textViewA0B.setTextColor(color);
        }
        zBbK = ((FbPaymentCard) paymentMethod2).BbK();
        if (zBbK) {
            textViewA0B.setVisibility(0);
            textViewA0B.setText(this.A00.BLQ() == ML4.A05 ? 2132022699 : 2132022698);
            color = AbstractC22353AkE.A03(getContext(), EnumC41571rt.A0z);
        } else {
            textViewA0B.setVisibility(A00() ? 0 : 8);
            textViewA0B.setText(2132032958);
            color = getContext().getColor(C01872._name_removed__res_0x7f18025b);
        }
        textViewA0B.setTextColor(color);
    }
}
