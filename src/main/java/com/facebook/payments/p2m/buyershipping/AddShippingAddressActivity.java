package com.facebook.payments.p2m.buyershipping;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p2m.buyershipping.p090ui.BuyerShippingEditTextView;
import java.util.TreeMap;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93754aD;
import p000X.C0A7;
import p000X.C18N;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C36453HTn;
import p000X.C37768Hx8;
import p000X.C42147JyS;
import p000X.DialogC37896Hzm;
import p000X.InterfaceC44316Kub;

/* loaded from: classes8.dex */
public final class AddShippingAddressActivity extends FbFragmentActivity implements InterfaceC44316Kub {
    public DialogC37896Hzm A00;
    public MigColorScheme A01;
    public TreeMap A02;
    public final C273418w A03 = C273318u.A01(this, 115384);

    public static final void A1A(AddShippingAddressActivity addShippingAddressActivity) {
        BuyerShippingEditTextView buyerShippingEditTextView = (BuyerShippingEditTextView) addShippingAddressActivity.findViewById(R.id._name_removed__res_0x7f0b18eb);
        View viewFindViewById = addShippingAddressActivity.findViewById(R.id._name_removed__res_0x7f0b18ec);
        if (buyerShippingEditTextView != null) {
            buyerShippingEditTextView.A0o();
            addShippingAddressActivity.A2g();
            buyerShippingEditTextView.A0p();
            buyerShippingEditTextView.A0l("");
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    public static final void A1B(AddShippingAddressActivity addShippingAddressActivity) {
        BuyerShippingEditTextView buyerShippingEditTextView = (BuyerShippingEditTextView) addShippingAddressActivity.findViewById(R.id._name_removed__res_0x7f0b18eb);
        View viewFindViewById = addShippingAddressActivity.findViewById(R.id._name_removed__res_0x7f0b18ec);
        if (buyerShippingEditTextView != null) {
            buyerShippingEditTextView.A0n();
            buyerShippingEditTextView.A0d(false);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        setContentView(C01932._name_removed__res_0x7f1e004e);
        ((C36453HTn) AbstractC29061Hl.A06(fbUserSessionA0B, 115244)).A01(this);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0d2a);
        if (viewFindViewById != null) {
            MigColorScheme migColorSchemeA0Y = this.A01;
            if (migColorSchemeA0Y == null) {
                migColorSchemeA0Y = AbstractC93754aD.A0Y(this);
            }
            this.A01 = migColorSchemeA0Y;
            C18P.A11(viewFindViewById, migColorSchemeA0Y);
        }
        TextView textView = (TextView) findViewById(R.id._name_removed__res_0x7f0b1707);
        if (textView != null) {
            MigColorScheme migColorSchemeA0Y2 = this.A01;
            if (migColorSchemeA0Y2 == null) {
                migColorSchemeA0Y2 = AbstractC93754aD.A0Y(this);
            }
            this.A01 = migColorSchemeA0Y2;
            AbstractC22355AkG.A16(textView, migColorSchemeA0Y2);
        }
        TextView textView2 = (TextView) findViewById(R.id._name_removed__res_0x7f0b06d9);
        if (textView2 != null) {
            MigColorScheme migColorSchemeA0Y3 = this.A01;
            if (migColorSchemeA0Y3 == null) {
                migColorSchemeA0Y3 = AbstractC93754aD.A0Y(this);
            }
            this.A01 = migColorSchemeA0Y3;
            textView2.setTextColor(migColorSchemeA0Y3.B5o());
        }
        PaymentFormEditTextView paymentFormEditTextView = (PaymentFormEditTextView) findViewById(R.id._name_removed__res_0x7f0b18eb);
        if (paymentFormEditTextView != null) {
            paymentFormEditTextView.A02.setInputType(2);
            paymentFormEditTextView.A0k(5);
        }
        PaymentFormEditTextView paymentFormEditTextView2 = (PaymentFormEditTextView) findViewById(R.id._name_removed__res_0x7f0b1124);
        if (paymentFormEditTextView2 != null) {
            paymentFormEditTextView2.A02.setInputType(3);
        }
        BuyerShippingEditTextView buyerShippingEditTextView = (BuyerShippingEditTextView) findViewById(R.id._name_removed__res_0x7f0b18eb);
        if (buyerShippingEditTextView != null) {
            ((PaymentFormEditTextView) buyerShippingEditTextView).A02.addTextChangedListener(new C42147JyS(fbUserSessionA0B, this, buyerShippingEditTextView, ((FbUserSessionImpl) fbUserSessionA0B).A00));
        }
        String stringExtra = getIntent().getStringExtra("invoice_id");
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
            return;
        }
        C37768Hx8 c37768Hx8 = new C37768Hx8();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("invoice_id", stringExtra);
        c37768Hx8.setArguments(bundleA0G);
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0T(c37768Hx8, "buyer_shipping_title_fragment", R.id._name_removed__res_0x7f0b1711);
        c0a7A0F.A06();
    }

    @Override // p000X.InterfaceC44316Kub
    public String AtF(int i) {
        String strA0p;
        PaymentFormEditTextView paymentFormEditTextView = (PaymentFormEditTextView) findViewById(i);
        return (paymentFormEditTextView == null || (strA0p = AbstractC22356AkH.A0p(paymentFormEditTextView.A02)) == null) ? "" : strA0p;
    }
}
