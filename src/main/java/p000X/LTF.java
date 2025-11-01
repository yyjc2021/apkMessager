package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.cart.model.PaymentsCartParams;
import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import com.facebook.payments.cart.p086ui.PaymentsCartFooterView;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTF extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "PaymentsShowCartItemsFragment";
    public ListView A00;
    public FbUserSession A01;
    public OYQ A02;
    public ND0 A03;
    public C47793MoM A04;
    public LJG A05;
    public C48349Mzm A06;
    public PaymentsCartParams A07;
    public SimpleCartScreenConfig A08;
    public PaymentsCartFooterView A09;
    public PaymentsTitleBarViewStub A0A;
    public LoadingIndicatorView A0B;
    public Context A0C;
    public final OYP A0D = new C49689Nty(this);
    public final AbstractC48678NGv A0F = new Lz9(this, 1);
    public final C183928l4 A0G = (C183928l4) C272118f.A01(66545);
    public final NMB A0H = AbstractC44814L6t.A0X();
    public final C48273MyQ A0E = (C48273MyQ) C272118f.A01(132150);

    public static void A01(LTF ltf) {
        if (ltf.A08 != null) {
            PaymentsTitleBarViewStub paymentsTitleBarViewStub = ltf.A0A;
            Preconditions.checkNotNull(paymentsTitleBarViewStub.A00);
            paymentsTitleBarViewStub.A01.requireViewById(R.id._name_removed__res_0x7f0b173c).setVisibility(0);
            paymentsTitleBarViewStub.A00.setVisibility(8);
            PaymentsTitleBarViewStub paymentsTitleBarViewStub2 = ltf.A0A;
            AnonymousClass066.A00(ltf.A01);
            paymentsTitleBarViewStub2.A02(ltf.A07.A00.paymentsTitleBarStyle, ltf.A08.A06);
        }
    }

    public static void A02(LTF ltf) {
        SimpleCartScreenConfig simpleCartScreenConfig = ltf.A08;
        if (simpleCartScreenConfig != null) {
            CurrencyAmount currencyAmount = new CurrencyAmount(simpleCartScreenConfig.A05, BigDecimal.ZERO);
            C4GG it = ImmutableList.copyOf((Collection) ltf.A0E.A00).iterator();
            while (it.hasNext()) {
                CurrencyAmount currencyAmountA00 = ((SimpleCartItem) it.next()).A00();
                Preconditions.checkNotNull(currencyAmountA00);
                String str = currencyAmount.A00;
                String str2 = currencyAmountA00.A00;
                Preconditions.checkArgument(str.equals(str2), "%s != $s", str, str2);
                currencyAmount = new CurrencyAmount(str, currencyAmount.A01.add(currencyAmountA00.A01));
            }
            PaymentsCartFooterView paymentsCartFooterView = ltf.A09;
            AnonymousClass066.A00(ltf.A01);
            String string = ltf.getString(2132020050);
            String strA00 = ltf.A0G.A00(currencyAmount);
            C46873MTx c46873MTx = new C46873MTx();
            c46873MTx.A01 = string;
            c46873MTx.A00 = null;
            c46873MTx.A02 = strA00;
            c46873MTx.A03 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            paymentsCartFooterView.A00.A0F(null, c46873MTx);
        }
    }

    public static void A03(LTF ltf) {
        A01(ltf);
        ltf.A05.setNotifyOnChange(false);
        ltf.A05.clear();
        LJG ljg = ltf.A05;
        ArrayList arrayList = ltf.A0E.A00;
        ljg.addAll(ImmutableList.copyOf((Collection) arrayList));
        AbstractC17590kg.A00(ltf.A05, -172662246);
        A02(ltf);
        boolean zIsEmpty = ImmutableList.copyOf((Collection) arrayList).isEmpty();
        PaymentsCartFooterView paymentsCartFooterView = ltf.A09;
        PaymentsCartParams paymentsCartParams = ltf.A07;
        if (zIsEmpty) {
            String string = paymentsCartParams.A04;
            if (string == null) {
                string = ltf.getString(2132030268);
            }
            paymentsCartFooterView.A01.setEnabled(false);
            paymentsCartFooterView.A01.A0V(string);
            paymentsCartFooterView.A01.setOnClickListener(null);
            return;
        }
        String string2 = paymentsCartParams.A05;
        if (string2 == null) {
            string2 = ltf.getString(2132030269);
        }
        ViewOnClickListenerC48815NbS viewOnClickListenerC48815NbSA00 = ViewOnClickListenerC48815NbS.A00(ltf, 24);
        paymentsCartFooterView.A01.setEnabled(true);
        paymentsCartFooterView.A01.A0V(string2);
        paymentsCartFooterView.A01.setOnClickListener(viewOnClickListenerC48815NbSA00);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = AbstractC44815L6u.A0B(this);
        ContextThemeWrapper contextThemeWrapperA09 = AbstractC44815L6u.A09(this);
        this.A0C = contextThemeWrapperA09;
        this.A02 = (OYQ) C28231Dh.A01(contextThemeWrapperA09, 132330);
        this.A03 = (ND0) AbstractC272018e.A07(this.A0C, 132146);
        this.A06 = (C48349Mzm) AbstractC272018e.A07(this.A0C, 132147);
        this.A05 = (LJG) AbstractC272018e.A07(this.A0C, 132148);
        this.A07 = (PaymentsCartParams) requireArguments().getParcelable("payments_cart_params");
        if (bundle != null) {
            this.A08 = (SimpleCartScreenConfig) bundle.getParcelable("cart_screen_config");
        }
        NMB nmb = this.A0H;
        PaymentsCartParams paymentsCartParams = this.A07;
        nmb.A03(bundle, PaymentsFlowStep.A2d, paymentsCartParams.A02, paymentsCartParams.A03);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        this.A0H.A04(PaymentsFlowStep.A2d, this.A07.A02, "payflows_back_click");
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Activity activityA07;
        SimpleCartItem simpleCartItemA01;
        if (i == 1) {
            if (i2 != -1 || (activityA07 = AbstractC44812L6r.A07(getContext())) == null) {
                return;
            }
            activityA07.setResult(-1);
            activityA07.finish();
            return;
        }
        if (i == 2 || i == 3) {
            throw AnonymousClass001.A0q(AbstractC10760Rg.A0V("Not supported RC ", i));
        }
        if (i != 4) {
            if (i != 5) {
                super.onActivityResult(i, i2, intent);
                return;
            } else if (i2 != -1) {
                return;
            } else {
                simpleCartItemA01 = ND0.A00(intent);
            }
        } else if (i2 != -1) {
            return;
        } else {
            simpleCartItemA01 = ND0.A01(intent, this.A08.A05);
        }
        C48273MyQ c48273MyQ = this.A0E;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = c48273MyQ.A00;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (((SimpleCartItem) arrayList.get(i3)).A04.equals(simpleCartItemA01.A04)) {
                arrayList.set(i3, simpleCartItemA01);
                break;
            }
            i3++;
        }
        A03(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1454079854);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A0C), viewGroup, C01932._name_removed__res_0x7f1e023f);
        C0DX.A08(-260498956, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-965177802);
        super.onDestroy();
        this.A02.CoS(this.A0D);
        C0DX.A08(1073648442, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("cart_screen_config", this.A08);
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A0B = new LoadingIndicatorView(getContext(), null);
        this.A00 = (ListView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0412);
        this.A09 = (PaymentsCartFooterView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b08e1);
        Context contextA00 = AnonymousClass039.A00(getContext(), Activity.class);
        PaymentsTitleBarViewStub paymentsTitleBarViewStubA0R = AbstractC44815L6u.A0R(this);
        this.A0A = paymentsTitleBarViewStubA0R;
        AnonymousClass066.A00(this.A01);
        ViewGroup viewGroup = (ViewGroup) this.mView;
        O12 o12 = new O12(contextA00, this, 1);
        paymentsTitleBarViewStubA0R.A01(viewGroup, MG6.A02, this.A07.A00.paymentsTitleBarStyle, o12);
        A01(this);
        C48349Mzm c48349Mzm = this.A06;
        AbstractC48678NGv abstractC48678NGv = this.A0F;
        PaymentsCartParams paymentsCartParams = this.A07;
        c48349Mzm.A02 = abstractC48678NGv;
        c48349Mzm.A01 = paymentsCartParams;
        LJG ljg = this.A05;
        C48043Msd c48043Msd = ljg.A01;
        C48349Mzm c48349Mzm2 = c48043Msd.A00;
        c48349Mzm2.A02 = abstractC48678NGv;
        c48349Mzm2.A01 = paymentsCartParams;
        c48043Msd.A02 = abstractC48678NGv;
        this.A00.setAdapter((ListAdapter) ljg);
        this.A02.A5d(this.A0D);
        A03(this);
        if (this.A08 == null) {
            OYQ oyq = this.A02;
            AnonymousClass066.A00(this.A01);
            oyq.DBw(this.A07);
        }
    }
}
