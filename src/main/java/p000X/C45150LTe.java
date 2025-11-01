package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.widget.SearchView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.cart.model.PaymentsCartParams;
import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p093ui.ctabutton.PrimaryCtaButtonView;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.widget.loadingindicator.LoadingIndicatorState;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;

/* renamed from: X.LTe */
/* loaded from: classes9.dex */
public final class C45150LTe extends C4ON implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "PaymentsSearchCartItemFragment";
    public ViewGroup A00;
    public ListView A01;
    public FbUserSession A02;
    public OYQ A03;
    public ND0 A04;
    public C47793MoM A05;
    public LJG A06;
    public C48349Mzm A07;
    public PaymentsCartParams A08;
    public SimpleCartScreenConfig A09;
    public C47960MrB A0A;
    public PrimaryCtaButtonView A0B;
    public LoadingIndicatorView A0C;
    public ImmutableList A0D;
    public ListenableFuture A0E;
    public String A0F;
    public Executor A0G;
    public Context A0H;
    public final OYP A0I = new C49688Ntx(this);
    public final AbstractC48678NGv A0L = new Lz9(this, 0);
    public final JOC A0K = new JOC(this);
    public final C4LW A0M = new C37819Hy1(this, 12);
    public final NMB A0N = AbstractC44814L6t.A0X();
    public final C48273MyQ A0J = (C48273MyQ) C272118f.A01(132150);

    public static void A02(C45150LTe c45150LTe) {
        OYQ oyq = c45150LTe.A03;
        AnonymousClass066.A00(c45150LTe.A02);
        oyq.ATp(c45150LTe.A08, c45150LTe.A0F);
        c45150LTe.A0C.A0U();
    }

    public static void A03(C45150LTe c45150LTe) {
        ArrayList arrayList;
        C48273MyQ c48273MyQ = c45150LTe.A0J;
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayList = c48273MyQ.A00;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += ((SimpleCartItem) arrayList.get(i)).A00;
            i++;
        }
        PrimaryCtaButtonView primaryCtaButtonView = c45150LTe.A0B;
        if (i2 <= 0) {
            primaryCtaButtonView.setVisibility(8);
            return;
        }
        primaryCtaButtonView.setVisibility(0);
        int i3 = 0;
        ((AbstractC46369Lyd) c45150LTe.A0B).A03.setVisibility(0);
        PrimaryCtaButtonView primaryCtaButtonView2 = c45150LTe.A0B;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            i3 += ((SimpleCartItem) arrayList.get(i4)).A00;
        }
        ((AbstractC46369Lyd) primaryCtaButtonView2).A03.setText(String.valueOf(i3));
        if (((AbstractC46369Lyd) primaryCtaButtonView2).A04) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.5f, 1.0f, 1.5f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setDuration(200L);
            ((AbstractC46369Lyd) primaryCtaButtonView2).A03.startAnimation(scaleAnimation);
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.5f, 1.0f, 1.5f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation2.setFillAfter(true);
            scaleAnimation2.setDuration(200L);
            ((AbstractC46369Lyd) primaryCtaButtonView2).A03.startAnimation(scaleAnimation2);
        }
    }

    public static void A04(C45150LTe c45150LTe) throws Resources.NotFoundException {
        Integer num = C0RG.A01;
        String string = c45150LTe.getString(2132023194);
        Preconditions.checkNotNull(string, "Error message cannot be null.");
        LoadingIndicatorState loadingIndicatorState = new LoadingIndicatorState();
        loadingIndicatorState.A01 = num;
        loadingIndicatorState.A02 = string;
        loadingIndicatorState.A03 = null;
        loadingIndicatorState.A00 = 0;
        c45150LTe.A0C.A0V(new C49842O0u(c45150LTe, 1), loadingIndicatorState);
    }

    public static void A05(C45150LTe c45150LTe) {
        c45150LTe.A06.setNotifyOnChange(false);
        c45150LTe.A06.clear();
        LJG ljg = c45150LTe.A06;
        ImmutableList.Builder builder = ImmutableList.builder();
        SimpleCartScreenConfig simpleCartScreenConfig = c45150LTe.A09;
        if (simpleCartScreenConfig != null) {
            if (simpleCartScreenConfig.A03 != null) {
                String strA0e = C18O.A0e();
                builder.add((Object) new SimpleCartItem(MHQ.SEARCH_ADD_ITEM, new CurrencyAmount(c45150LTe.A09.A05, BigDecimal.ZERO), strA0e, null, null, null, c45150LTe.A0F, 1, Integer.MAX_VALUE));
            }
            builder.addAll(c45150LTe.A0D);
        }
        ljg.addAll(builder.build());
        AbstractC17590kg.A00(c45150LTe.A06, 1622245338);
    }

    @Override // p000X.C0XY
    public void A06(View view, int i) {
        this.A07.A01((SimpleCartItem) this.A06.getItem(i), this.A09);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        this.A0N.A04(PaymentsFlowStep.A0F, this.A08.A02, "payflows_back_click");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        C48273MyQ c48273MyQ;
        SimpleCartItem simpleCartItemA01;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        return;
                    }
                } else {
                    if (i2 != -1) {
                        return;
                    }
                    c48273MyQ = this.A0J;
                    simpleCartItemA01 = ND0.A00(intent);
                }
            } else {
                if (i2 != -1) {
                    return;
                }
                c48273MyQ = this.A0J;
                simpleCartItemA01 = ND0.A01(intent, this.A09.A05);
            }
            c48273MyQ.A00(simpleCartItemA01);
            A03(this);
            return;
        }
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0V("Not supported RC ", i));
    }

    @Override // p000X.C4ON, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        int iA02 = C0DX.A02(-1043445297);
        super.onCreate(bundle);
        this.A02 = ECJ.A09(this);
        ContextThemeWrapper contextThemeWrapperA09 = AbstractC44815L6u.A09(this);
        this.A0H = contextThemeWrapperA09;
        this.A03 = (OYQ) C28231Dh.A01(contextThemeWrapperA09, 132330);
        this.A04 = (ND0) AbstractC272018e.A07(this.A0H, 132146);
        this.A07 = (C48349Mzm) AbstractC272018e.A07(this.A0H, 132147);
        this.A06 = (LJG) AbstractC272018e.A07(this.A0H, 132148);
        this.A0A = (C47960MrB) AbstractC272018e.A07(this.A0H, 99065);
        this.A0G = ECH.A17();
        this.A08 = (PaymentsCartParams) requireArguments().getParcelable("payments_cart_params");
        if (bundle != null) {
            this.A09 = (SimpleCartScreenConfig) bundle.getParcelable("cart_screen_config");
            this.A0D = ImmutableList.copyOf((Collection) bundle.getParcelableArrayList("extra_cart_items"));
            string = bundle.getString("extra_search_query");
        } else {
            this.A0D = ImmutableList.m410of();
            string = "";
        }
        this.A0F = string;
        NMB nmb = this.A0N;
        PaymentsCartParams paymentsCartParams = this.A08;
        nmb.A03(bundle, PaymentsFlowStep.A0F, paymentsCartParams.A02, paymentsCartParams.A03);
        C0DX.A08(2112867720, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1091926339);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A0H), viewGroup, C01932._name_removed__res_0x7f1e023e);
        C0DX.A08(1136549873, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-397801870);
        super.onDestroy();
        this.A03.CoS(this.A0I);
        if (AbstractC85763z2.A02(this.A0E)) {
            this.A0E.cancel(true);
        }
        C0DX.A08(1657190162, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("cart_screen_config", this.A09);
        bundle.putParcelableArrayList("extra_cart_items", AnonymousClass001.A0v(this.A0D));
        bundle.putString("extra_search_query", this.A0F);
    }

    @Override // p000X.C0XY, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C0XY.A01(this);
        this.A0C = new LoadingIndicatorView(getContext(), null);
        this.A01 = (ListView) AbstractC22352AkD.A07(this, R.id.list);
        this.A00 = (ViewGroup) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b0201);
        Context contextA00 = AnonymousClass039.A00(getContext(), Activity.class);
        PaymentsTitleBarViewStub paymentsTitleBarViewStubA0R = AbstractC44815L6u.A0R(this);
        AnonymousClass066.A00(this.A02);
        AbstractC44814L6t.A18((ViewGroup) this.mView, this.A08.A00, paymentsTitleBarViewStubA0R, new O12(contextA00, this, 0));
        Preconditions.checkNotNull(paymentsTitleBarViewStubA0R.A00);
        paymentsTitleBarViewStubA0R.A01.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b173c).setVisibility(8);
        paymentsTitleBarViewStubA0R.A00.setVisibility(0);
        paymentsTitleBarViewStubA0R.A00.clearFocus();
        SearchView searchView = paymentsTitleBarViewStubA0R.A00;
        ND0 nd0 = this.A04;
        String string = this.A08.A06;
        if (string == null) {
            string = nd0.A00.getString(2132030265);
        }
        searchView.setQueryHint(string);
        searchView.mOnQueryChangeListener = new C34539GbC(this, 2);
        Context contextA002 = AnonymousClass039.A00(getContext(), Activity.class);
        PrimaryCtaButtonView primaryCtaButtonView = (PrimaryCtaButtonView) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b0057);
        this.A0B = primaryCtaButtonView;
        primaryCtaButtonView.A0V(getString(2132030264));
        PrimaryCtaButtonView primaryCtaButtonView2 = this.A0B;
        ((AbstractC46369Lyd) primaryCtaButtonView2).A02.setAlpha(1.0f);
        ((AbstractC46369Lyd) primaryCtaButtonView2).A00.setVisibility(8);
        this.A0B.A0U();
        PrimaryCtaButtonView primaryCtaButtonView3 = this.A0B;
        ((AbstractC46369Lyd) primaryCtaButtonView3).A04 = true;
        ViewOnClickListenerC48816NbT.A00(primaryCtaButtonView3, this, contextA002, 28);
        A03(this);
        C48349Mzm c48349Mzm = this.A07;
        AbstractC48678NGv abstractC48678NGv = this.A0L;
        PaymentsCartParams paymentsCartParams = this.A08;
        c48349Mzm.A02 = abstractC48678NGv;
        c48349Mzm.A01 = paymentsCartParams;
        LJG ljg = this.A06;
        C48043Msd c48043Msd = ljg.A01;
        C48349Mzm c48349Mzm2 = c48043Msd.A00;
        c48349Mzm2.A02 = abstractC48678NGv;
        c48349Mzm2.A01 = paymentsCartParams;
        c48043Msd.A02 = abstractC48678NGv;
        this.A01.setAdapter((ListAdapter) ljg);
        this.A01.addFooterView(this.A0C, null, false);
        this.A03.A5d(this.A0I);
        C47960MrB c47960MrB = this.A0A;
        FbUserSession fbUserSession = this.A02;
        AnonymousClass066.A00(fbUserSession);
        String string2 = Long.toString(this.A08.A01.A00);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "NMOR_PAGES_COMMERCE", "product_type");
        C06T.A00(c06tA0Q, "INVOICING", "origin");
        if (string2 != null) {
            C06T.A00(c06tA0Q, string2, "thread_id");
        }
        C64352vo c64352voA00 = C64352vo.A00(112);
        GraphQlQueryParamSet.A00(c06tA0Q, c64352voA00.A00, "params");
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        AbstractC93754aD.A1B(c84793wtA00, false);
        c47960MrB.A00.get();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA00, 515262072463507L);
        C2AH c2ahA00 = L7T.A00(c1obA02.A06(c84793wtA00), c47960MrB, 56);
        this.A0E = c2ahA00;
        C1E6.A0E(this.A0M, c2ahA00, this.A0G);
        A02(this);
        A05(this);
        if (this.A09 == null) {
            OYQ oyq = this.A03;
            AnonymousClass066.A00(this.A02);
            oyq.DBw(this.A08);
            this.A0C.A0U();
        }
    }
}
