package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsFormHeaderView;
import com.facebook.payments.p2p.general.input.SimplePaymentMethodSecurityInfo;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.widget.text.BetterTextView;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NwH implements InterfaceC50843OfD {
    public Context A00;
    public C0NH A01;
    public AbstractC48678NGv A02;

    public static final NwH A00() {
        NwH nwH = new NwH();
        nwH.A00 = ECH.A03();
        nwH.A01 = C18O.A0D();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nwH;
    }

    @Override // p000X.InterfaceC50843OfD
    public OS4 ApK(ViewGroup viewGroup, CardFormParams cardFormParams) throws Resources.NotFoundException {
        P2pCardFormParams p2pCardFormParams = (P2pCardFormParams) cardFormParams;
        String str = p2pCardFormParams.A02;
        String str2 = p2pCardFormParams.A04;
        boolean zA0D = AbstractC29281Ij.A0D(str, str2);
        Context context = this.A00;
        if (zA0D) {
            SimplePaymentMethodSecurityInfo simplePaymentMethodSecurityInfo = new SimplePaymentMethodSecurityInfo(context);
            simplePaymentMethodSecurityInfo.A0F(this.A02);
            return simplePaymentMethodSecurityInfo;
        }
        M2K m2k = new M2K(context);
        m2k.A0D(C01932._name_removed__res_0x7f1e07cc);
        View viewA02 = AbstractC07540Bh.A02(m2k, R.id._name_removed__res_0x7f0b0c69);
        TextView textViewA08 = ECG.A08(m2k, R.id._name_removed__res_0x7f0b0e60);
        m2k.A01 = AbstractC36436HSr.A0j(m2k, R.id._name_removed__res_0x7f0b0679);
        viewA02.setOnClickListener(new K07(m2k, 31));
        textViewA08.setText("\u00b7");
        m2k.A01.setOnClickListener(new ViewOnClickListenerC42239Jzw(m2k, str, str2, 0));
        m2k.A00 = this.A02;
        C41962JsX.A01(m2k);
        return m2k;
    }

    @Override // p000X.InterfaceC50843OfD
    public OS4 ArL(ViewGroup viewGroup, CardFormParams cardFormParams) throws Resources.NotFoundException {
        int i;
        BetterTextView betterTextView;
        Context context = this.A00;
        PaymentsFormHeaderView paymentsFormHeaderView = new PaymentsFormHeaderView(context);
        C41962JsX.A01(paymentsFormHeaderView);
        if (((P2pCardFormParams) cardFormParams).A05) {
            paymentsFormHeaderView.A01.setText(2132030150);
            paymentsFormHeaderView.A01.setVisibility(0);
            i = 8;
            betterTextView = paymentsFormHeaderView.A00;
        } else {
            String string = context.getString(2132030145);
            String string2 = context.getString(2132030146);
            paymentsFormHeaderView.A00.setText(string);
            paymentsFormHeaderView.A01.setText(string2);
            i = 0;
            paymentsFormHeaderView.A00.setVisibility(0);
            betterTextView = paymentsFormHeaderView.A01;
        }
        betterTextView.setVisibility(i);
        paymentsFormHeaderView.A0F(this.A02);
        C41962JsX.A02(paymentsFormHeaderView);
        return paymentsFormHeaderView;
    }

    @Override // p000X.OUO
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A02 = abstractC48678NGv;
    }
}
