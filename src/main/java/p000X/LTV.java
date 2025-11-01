package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentsPinHeaderView;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbEditText;

/* loaded from: classes9.dex */
public final class LTV extends C62082rd implements InterfaceC50579Oau {
    public static final String __redex_internal_original_name = "ResetPinV2Fragment";
    public ProgressBar A00;
    public OU8 A01;
    public PaymentsPinHeaderView A02;
    public FbButton A03;
    public FbEditText A04;
    public Context A05;
    public FbUserSession A06;
    public NNb A07;
    public PaymentPinParams A08;

    private void A01() {
        if (this.A08 != null) {
            NNb nNb = this.A07;
            AnonymousClass066.A00(this.A06);
            PaymentPinParams paymentPinParams = this.A08;
            PaymentsLoggingSessionData paymentsLoggingSessionData = paymentPinParams.A09;
            PaymentItemType paymentItemType = paymentPinParams.A0A;
            EnumC46577MGe enumC46577MGe = paymentPinParams.A06;
            nNb.A07(NNb.A00(enumC46577MGe), paymentsLoggingSessionData, paymentItemType, NNb.A01(enumC46577MGe));
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        if (z) {
            A01();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A06 = AbstractC44815L6u.A0B(this);
        this.A05 = AbstractC44815L6u.A09(this);
        this.A07 = AbstractC44814L6t.A0T();
    }

    @Override // p000X.InterfaceC50579Oau
    public void AFo() {
        this.A04.setText("");
    }

    @Override // p000X.InterfaceC50579Oau
    public void AS1(String str) {
        if (getContext() == null || TextUtils.isEmpty(str)) {
            return;
        }
        C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(getContext());
        c37893HzjA0T.A0A(str);
        c37893HzjA0T.A0D(new NQW(1), 2132021612);
        DialogC37024HhJ dialogC37024HhJA00 = c37893HzjA0T.A00();
        dialogC37024HhJA00.requestWindowFeature(1);
        dialogC37024HhJA00.show();
    }

    @Override // p000X.InterfaceC50579Oau
    public void BSY() {
        this.A00.setVisibility(8);
    }

    @Override // p000X.InterfaceC50579Oau
    public boolean BjM(ServiceException serviceException) {
        if (serviceException.errorCode != EnumC37701k2.API_ERROR) {
            FbUserSession fbUserSession = this.A06;
            AbstractC48732NOf.A04(fbUserSession, serviceException, AbstractC44810L6p.A04(this, fbUserSession));
            return true;
        }
        ApiErrorResult apiErrorResult = (ApiErrorResult) serviceException.result.A09();
        if (apiErrorResult.A00() == 100) {
            return false;
        }
        AS1(apiErrorResult.A03().replaceFirst("^\\(\\#\\d+\\)\\s", ""));
        return true;
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.InterfaceC50579Oau
    public void D2b(OU8 ou8) {
        this.A01 = ou8;
    }

    @Override // p000X.InterfaceC50579Oau
    public void DAR() {
        this.A00.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(334560363);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A05), viewGroup, C01932._name_removed__res_0x7f1e0623);
        C0DX.A08(-1778486255, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            view.setId(bundle2.getInt("page_id", 0));
            this.A02 = (PaymentsPinHeaderView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b09bc);
            this.A00 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
            PaymentsPinHeaderView paymentsPinHeaderView = this.A02;
            paymentsPinHeaderView.A02.setText(bundle2.getString("savedTitleText", ""));
            PaymentsPinHeaderView paymentsPinHeaderView2 = this.A02;
            paymentsPinHeaderView2.A01.setText(bundle2.getString("savedSubtitleText", ""));
            this.A04 = (FbEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0802);
            FbButton fbButton = (FbButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05ea);
            this.A03 = fbButton;
            fbButton.setText(bundle2.getString("savedActionButtonText", getString(2132030219)));
            this.A04.setOnEditorActionListener(new C48849Nc3(this, 4));
            ViewOnClickListenerC48815NbS.A01(this.A03, this, 18);
            this.A04.requestFocus();
            AbstractC1072652a.A02(this.A04);
            this.A08 = (PaymentPinParams) bundle2.getParcelable("savedPaymentParams");
        }
        if (this.mUserVisibleHint) {
            A01();
        }
    }
}
