package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.simplescreen.model.EditPayPalScreenExtraData;
import com.facebook.payments.simplescreen.model.PayPalConsentScreenExtraData;
import com.facebook.payments.simplescreen.model.PaymentsSimpleScreenParams;
import com.facebook.payments.simplescreen.model.SimpleScreenExtraData;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class LT9 extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "PaymentsSimpleScreenFragment";
    public FbUserSession A00;
    public InterfaceC50556OYi A01;
    public PaymentsSimpleScreenParams A02;
    public Context A03;
    public C46872MTw A04;
    public final AbstractC48678NGv A06 = new Lz9(this, 8);
    public final NMB A05 = AbstractC44814L6t.A0X();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C0M4 c0m4;
        this.A00 = ECJ.A09(this);
        ContextThemeWrapper contextThemeWrapperA09 = AbstractC44815L6u.A09(this);
        this.A03 = contextThemeWrapperA09;
        this.A04 = (C46872MTw) C28231Dh.A01(contextThemeWrapperA09, 132127);
        PaymentsSimpleScreenParams paymentsSimpleScreenParams = (PaymentsSimpleScreenParams) requireArguments().getParcelable("extra_screen_params");
        this.A02 = paymentsSimpleScreenParams;
        C46872MTw c46872MTw = this.A04;
        SimpleScreenExtraData simpleScreenExtraDataA04 = paymentsSimpleScreenParams.A04();
        if (simpleScreenExtraDataA04 instanceof PayPalConsentScreenExtraData) {
            c0m4 = c46872MTw.A01;
        } else {
            if (!(simpleScreenExtraDataA04 instanceof EditPayPalScreenExtraData)) {
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(simpleScreenExtraDataA04, "No manager found for ", AnonymousClass001.A0k()));
            }
            c0m4 = NOr.A04(c46872MTw.A02) ? c46872MTw.A03 : c46872MTw.A00;
        }
        this.A01 = (InterfaceC50556OYi) c0m4.get();
        NMB nmb = this.A05;
        PaymentsSimpleScreenParams paymentsSimpleScreenParams2 = this.A02;
        nmb.A02(null, paymentsSimpleScreenParams2.A01(), paymentsSimpleScreenParams2.A02(), paymentsSimpleScreenParams2.A03());
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        NMB nmb = this.A05;
        PaymentsSimpleScreenParams paymentsSimpleScreenParams = this.A02;
        nmb.A04(paymentsSimpleScreenParams.A01(), paymentsSimpleScreenParams.A02(), "payflows_cancel");
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.A01.Bo6(i, i2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1765513845);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A03), viewGroup, C01932._name_removed__res_0x7f1e0240);
        C0DX.A08(-2020676952, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1809393603);
        super.onDestroy();
        this.A01.ADz();
        C0DX.A08(-924578102, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        InterfaceC50556OYi interfaceC50556OYi = this.A01;
        interfaceC50556OYi.D2e(this.A06);
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        ViewStub viewStub = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0583);
        PaymentsSimpleScreenParams paymentsSimpleScreenParams = this.A02;
        interfaceC50556OYi.BTB(viewStub, fbUserSession, paymentsSimpleScreenParams.A02(), paymentsSimpleScreenParams.A03(), paymentsSimpleScreenParams.A04());
        if (this.A02.A07) {
            LegacyNavigationBar legacyNavigationBar = (LegacyNavigationBar) AbstractC07540Bh.A01(this.mView, R.id._name_removed__res_0x7f0b171c);
            if (legacyNavigationBar != null) {
                legacyNavigationBar.setVisibility(0);
                legacyNavigationBar.D5Z(this.A01.BJz());
                legacyNavigationBar.A0G();
                Typeface typeface = Typeface.DEFAULT_BOLD;
                TextView textView = legacyNavigationBar.A0G;
                textView.setTypeface(typeface);
                legacyNavigationBar.A0H();
                AbstractC44814L6t.A0z(getContext(), textView);
                legacyNavigationBar.CwY(new ViewOnClickListenerC48816NbT(this, this, 36));
                return;
            }
            return;
        }
        PaymentsTitleBarViewStub paymentsTitleBarViewStubA0R = AbstractC44815L6u.A0R(this);
        paymentsTitleBarViewStubA0R.setVisibility(0);
        AnonymousClass066.A00(this.A00);
        AbstractC44814L6t.A18((ViewGroup) this.mView, this.A02.A00(), paymentsTitleBarViewStubA0R, new O11(this, 7));
        AnonymousClass066.A00(this.A00);
        paymentsTitleBarViewStubA0R.A02(this.A02.A00().paymentsTitleBarStyle, this.A01.BJz());
        TitleBarButtonSpec titleBarButtonSpecBK3 = this.A01.BK3();
        if (titleBarButtonSpecBK3 != null) {
            InterfaceC50571OZg interfaceC50571OZg = paymentsTitleBarViewStubA0R.A06;
            interfaceC50571OZg.Cwm(Arrays.asList(titleBarButtonSpecBK3));
            InterfaceC50571OZg.A02(interfaceC50571OZg, this, 6);
        }
    }
}
