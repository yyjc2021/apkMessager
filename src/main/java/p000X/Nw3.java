package p000X;

import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormActivity;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class Nw3 implements OUP {
    public final /* synthetic */ CardFormActivity A00;

    public Nw3(CardFormActivity cardFormActivity) {
        this.A00 = cardFormActivity;
    }

    @Override // p000X.OUP
    public void Cxh(Integer num, String str) {
        TextView textViewA0D;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            CardFormActivity cardFormActivity = this.A00;
            if (cardFormActivity.A03 != null) {
                TextView textView = (TextView) AbstractC44810L6p.A06(cardFormActivity.getLayoutInflater(), C01932._name_removed__res_0x7f1e0293);
                textView.setText(str);
                cardFormActivity.A03.A0I(textView);
                return;
            }
            C46908MVv c46908MVv = cardFormActivity.A01;
            if (c46908MVv != null) {
                PaymentsDecoratorParams paymentsDecoratorParams = c46908MVv.A03;
                if (paymentsDecoratorParams != null) {
                    PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParams.paymentsTitleBarTitleStyle;
                    PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle2 = PaymentsTitleBarTitleStyle.A03;
                    if (paymentsTitleBarTitleStyle == paymentsTitleBarTitleStyle2) {
                        AbstractC36437HSs.A1Q(c46908MVv.A02);
                        c46908MVv.A07.A03.A00(paymentsTitleBarTitleStyle2, str, 0);
                        InterfaceC50571OZg interfaceC50571OZg = c46908MVv.A07.A06;
                        c46908MVv.A08 = interfaceC50571OZg;
                        InterfaceC50571OZg.A02(interfaceC50571OZg, c46908MVv, 4);
                        return;
                    }
                }
                InterfaceC50571OZg interfaceC50571OZg2 = c46908MVv.A08;
                if (interfaceC50571OZg2 != null) {
                    interfaceC50571OZg2.D5Z(str);
                    return;
                }
                return;
            }
            return;
        }
        if (iIntValue == 1) {
            CardFormActivity cardFormActivity2 = this.A00;
            LegacyNavigationBar legacyNavigationBar = cardFormActivity2.A03;
            if (legacyNavigationBar != null) {
                JUQ juq = cardFormActivity2.A07;
                juq.A07 = str;
                legacyNavigationBar.Cwm(ImmutableList.m411of((Object) new TitleBarButtonSpec(juq)));
                LegacyNavigationBar legacyNavigationBar2 = cardFormActivity2.A03;
                O0V o0v = new O0V(this);
                JXM jxm = legacyNavigationBar2.A03;
                if (jxm != null) {
                    jxm.A03 = o0v;
                    return;
                }
                return;
            }
            C46908MVv c46908MVv2 = cardFormActivity2.A01;
            cardFormActivity2.A2g();
            c46908MVv2.A0A = str;
            JUQ juq2 = c46908MVv2.A09;
            juq2.A07 = str;
            InterfaceC50571OZg interfaceC50571OZg3 = c46908MVv2.A08;
            if (interfaceC50571OZg3 != null) {
                InterfaceC50571OZg.A01(interfaceC50571OZg3, juq2);
            }
            Toolbar toolbar = c46908MVv2.A01;
            if (toolbar == null || (textViewA0D = ECF.A0D(toolbar, R.id._name_removed__res_0x7f0b0f50)) == null) {
                return;
            }
            textViewA0D.setText(c46908MVv2.A0A);
        }
    }
}
