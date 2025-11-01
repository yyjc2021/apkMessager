package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p2m.buyershipping.AddShippingAddressActivity;
import com.facebook.payments.p2m.buyershipping.p090ui.BuyerShippingEditTextView;
import com.facebook.payments.p2m.buyershipping.p090ui.BuyerShippingSelectorView;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.JyS */
/* loaded from: classes8.dex */
public final class C42147JyS implements TextWatcher {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ AddShippingAddressActivity A01;
    public final /* synthetic */ BuyerShippingEditTextView A02;
    public final /* synthetic */ String A03;

    public C42147JyS(FbUserSession fbUserSession, AddShippingAddressActivity addShippingAddressActivity, BuyerShippingEditTextView buyerShippingEditTextView, String str) {
        this.A02 = buyerShippingEditTextView;
        this.A01 = addShippingAddressActivity;
        this.A00 = fbUserSession;
        this.A03 = str;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        BuyerShippingEditTextView buyerShippingEditTextView = this.A02;
        String strA0p = AbstractC22356AkH.A0p(((PaymentFormEditTextView) buyerShippingEditTextView).A02);
        C24750yX.A0C(strA0p);
        AddShippingAddressActivity addShippingAddressActivity = this.A01;
        int i = 0;
        int[] iArr = {R.id._name_removed__res_0x7f0b124a, R.id._name_removed__res_0x7f0b06e3, R.id._name_removed__res_0x7f0b15b5};
        do {
            BuyerShippingSelectorView buyerShippingSelectorView = (BuyerShippingSelectorView) addShippingAddressActivity.findViewById(iArr[i]);
            if (buyerShippingSelectorView != null) {
                buyerShippingSelectorView.A0n();
            }
            i++;
        } while (i < 3);
        if (strA0p.length() == 5) {
            if (!AbstractC22352AkD.A0y("[0-9]+").A08(strA0p)) {
                AddShippingAddressActivity.A1A(addShippingAddressActivity);
                return;
            }
            AddShippingAddressActivity.A1B(addShippingAddressActivity);
            J4W j4w = (J4W) C273418w.A0D(addShippingAddressActivity.A03);
            FbUserSession fbUserSession = this.A00;
            String str = this.A03;
            JQP jqp = new JQP(addShippingAddressActivity, buyerShippingEditTextView);
            C24750yX.A0G(fbUserSession, 0);
            jqp.A01.setEnabled(false);
            AddShippingAddressActivity addShippingAddressActivity2 = jqp.A00;
            MigColorScheme migColorSchemeA0Y = addShippingAddressActivity2.A01;
            if (migColorSchemeA0Y == null) {
                migColorSchemeA0Y = AbstractC93754aD.A0Y(addShippingAddressActivity2);
            }
            addShippingAddressActivity2.A01 = migColorSchemeA0Y;
            DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(addShippingAddressActivity2, migColorSchemeA0Y.Ajy());
            addShippingAddressActivity2.A00 = dialogC37896Hzm;
            dialogC37896Hzm.A04(addShippingAddressActivity2.getString(2132031093));
            DialogC37896Hzm dialogC37896Hzm2 = addShippingAddressActivity2.A00;
            if (dialogC37896Hzm2 != null) {
                dialogC37896Hzm2.A05(true);
            }
            DialogC37896Hzm dialogC37896Hzm3 = addShippingAddressActivity2.A00;
            if (dialogC37896Hzm3 != null) {
                dialogC37896Hzm3.A03 = 0;
                dialogC37896Hzm3.setCancelable(false);
            }
            DialogC37896Hzm dialogC37896Hzm4 = addShippingAddressActivity2.A00;
            if (dialogC37896Hzm4 != null) {
                dialogC37896Hzm4.show();
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("id", str);
            graphQlQueryParamSetA0U.A06("zipcode", strA0p);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I63.class, null, "MCOMFetchBuyerAddressDetailsQuery", null, "fbandroid", null, -1131195998, 0, 503872684L, 503872684L, false, true));
            C273418w.A0G(j4w.A01);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
            C273418w.A0J(j4w.A02, KJX.A01(jqp, 18), settableFutureA0T);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
