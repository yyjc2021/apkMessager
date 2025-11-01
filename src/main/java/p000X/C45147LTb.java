package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.p2p.paypal.P2pPaypalFundingOptionsParams;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import redex.C$StoreFenceHelper;

/* renamed from: X.LTb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45147LTb extends C4ON {
    public static final String __redex_internal_original_name = "P2pPaypalFundingOptionsFragment";
    public Context A00;
    public FbUserSession A01;
    public LJJ A02;
    public N0W A03;
    public P2pPaypalFundingOptionsParams A05;
    public MZG A06;
    public NOF A07;
    public final C0M4 A08 = AbstractC44814L6t.A0H();
    public OWj A04 = new C49727Nvl(this);

    @Override // p000X.C0XY
    public void A06(View view, int i) {
        LJJ ljj = this.A02;
        ljj.A02.Bug((C58462jc) ljj.getItem(i));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        OWj oWj;
        String stringExtra;
        if (i == 8512 && i2 == -1 && (stringExtra = intent.getStringExtra("success_uri")) != null) {
            N0W n0w = this.A03;
            FbUserSession fbUserSession = this.A01;
            AnonymousClass066.A00(fbUserSession);
            AnonymousClass066.A00(n0w.A00);
            n0w.A00.A00.A06.A00();
            Uri uri = Uri.parse(stringExtra);
            String queryParameter = uri.getQueryParameter("scope");
            String queryParameter2 = uri.getQueryParameter("login_ref_id");
            String queryParameter3 = uri.getQueryParameter("state");
            String queryParameter4 = uri.getQueryParameter("code");
            String queryParameter5 = uri.getQueryParameter("failedBecause");
            if ((queryParameter != null || (queryParameter3 != null && queryParameter4 == null && queryParameter5 == null)) && Objects.equal(queryParameter2, n0w.A02)) {
                n0w.A00(fbUserSession);
                return;
            }
            oWj = n0w.A00.A00.A04;
        } else {
            oWj = this.A04;
        }
        oWj.onCancel();
    }

    @Override // p000X.C4ON, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(150288741);
        super.onCreate(bundle);
        this.A01 = ECJ.A09(this);
        this.A07 = AbstractC44814L6t.A0V();
        this.A02 = (LJJ) AbstractC165617oR.A0l(this, 115394);
        this.A03 = (N0W) AbstractC272018e.A05(132125);
        this.A00 = AbstractC44815L6u.A09(this);
        this.A05 = (P2pPaypalFundingOptionsParams) this.mArguments.getParcelable("extra_paypal_funding_options_param");
        C0DX.A08(-672610533, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1648280581);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A00), viewGroup, C01932._name_removed__res_0x7f1e05e3);
        PaymentsDecoratorParams paymentsDecoratorParamsA00 = this.A05.A00();
        Optional optional = paymentsDecoratorParamsA00.A00;
        if (!paymentsDecoratorParamsA00.isFullScreenModal && optional.isPresent()) {
            viewA0C.setMinimumHeight(AnonymousClass001.A01(optional.get()));
        }
        C0DX.A08(-1594755207, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1164520095);
        super.onDestroy();
        AbstractC44814L6t.A1E(this.A03.A03);
        C0DX.A08(685974161, iA02);
    }

    @Override // p000X.C0XY, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C0XY.A01(this);
        Context contextA00 = AnonymousClass039.A00(getContext(), Activity.class);
        PaymentsTitleBarViewStub paymentsTitleBarViewStubA0R = AbstractC44815L6u.A0R(this);
        PaymentsDecoratorParams paymentsDecoratorParamsA00 = this.A05.A00();
        AnonymousClass066.A00(this.A01);
        AbstractC44814L6t.A18((ViewGroup) this.mView, paymentsDecoratorParamsA00, paymentsTitleBarViewStubA0R, new O12(contextA00, this, 4));
        AnonymousClass066.A00(this.A01);
        paymentsTitleBarViewStubA0R.A03.A00(paymentsDecoratorParamsA00.paymentsTitleBarTitleStyle, "", C01892.paypal_logo);
        AbsListView absListView = (AbsListView) AbstractC22352AkD.A07(this, R.id.list);
        absListView.setAdapter((ListAdapter) this.A02);
        LoadingIndicatorView loadingIndicatorView = (LoadingIndicatorView) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b0cc9);
        MZG mzg = new MZG();
        mzg.A01 = loadingIndicatorView;
        mzg.A00 = absListView;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = mzg;
        this.A02.A02 = new C49725Nvj(this);
        N0W n0w = this.A03;
        P2pPaypalFundingOptionsParams p2pPaypalFundingOptionsParams = this.A05;
        n0w.A00 = new C47812Mof(this);
        n0w.A01 = p2pPaypalFundingOptionsParams;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        n0w.A00(fbUserSession);
        AbstractC165617oR.A11(requireView(), AbstractC44815L6u.A0Q(this, this.A08).A0A());
    }
}
