package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.p2p.phases.PaymentPhaseActivity;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.widget.CustomViewPager;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTX extends C62082rd implements InterfaceC50567OZc, InterfaceC876245z {
    public static final String __redex_internal_original_name = "PaymentPinFragment";
    public int A00;
    public Context A01;
    public Bundle A02;
    public ProgressBar A03;
    public FbUserSession A04;
    public NG5 A05;
    public PaymentPinParams A06;
    public AbstractC46990MZl A07;
    public C48110Mtu A08;
    public CustomViewPager A09;
    public InterfaceC50571OZg A0A;
    public TitleBarButtonSpec A0B;
    public C133746Pz A0C;
    public final N17 A0E = (N17) C272118f.A01(132017);
    public final C0M4 A0I = AbstractC36439HSu.A0Q();
    public final C0M4 A0H = AbstractC93744aC.A0G();
    public final C0M4 A0D = AbstractC44811L6q.A0E();
    public final NMB A0F = AbstractC44814L6t.A0X();
    public final AbstractC40249J6m A0G = new C46463M2v(this, 0);

    private void A01(InterfaceC50423ORz interfaceC50423ORz) {
        LSp lSp = (LSp) this.mFragmentManager.A0a("payment_pin_sync_controller_fragment_tag");
        if (lSp == null) {
            if (interfaceC50423ORz == null) {
                return;
            }
            lSp = new LSp();
            AbstractC44812L6r.A1N(lSp, this.mFragmentManager, "payment_pin_sync_controller_fragment_tag");
        }
        lSp.A03 = interfaceC50423ORz;
    }

    public static void A02(PaymentPin paymentPin, LTX ltx) {
        boolean zEquals = "ACTIVE".equals(paymentPin.mFBPayPinStatus);
        PaymentPinParams paymentPinParams = ltx.A06;
        EnumC46577MGe enumC46577MGe = paymentPinParams.A06;
        if (enumC46577MGe instanceof C46323Lwj) {
            enumC46577MGe = zEquals ? EnumC46577MGe.A08 : EnumC46577MGe.A02;
        }
        C48205Mvu c48205MvuA00 = paymentPinParams.A00();
        c48205MvuA00.A05 = paymentPin;
        c48205MvuA00.A06 = enumC46577MGe;
        PaymentPinParams paymentPinParams2 = ltx.A06;
        c48205MvuA00.A09 = paymentPinParams2.A09;
        c48205MvuA00.A0A = paymentPinParams2.A0A;
        PaymentPinParams paymentPinParams3 = new PaymentPinParams(c48205MvuA00);
        ltx.A06 = paymentPinParams3;
        EnumC46577MGe enumC46577MGe2 = paymentPinParams3.A06;
        N17 n17 = ltx.A0E;
        AnonymousClass066.A00(ltx.A04);
        AbstractC46990MZl abstractC46990MZlA00 = n17.A00(enumC46577MGe2);
        ltx.A07 = abstractC46990MZlA00;
        PaymentPinParams paymentPinParams4 = ltx.A06;
        abstractC46990MZlA00.A06(paymentPinParams4.A09, paymentPinParams4.A0A);
        if (ltx.A02 == null) {
            ltx.A02 = C18N.A0G();
        }
        ltx.A09.A0T(new LLX(ltx.getChildFragmentManager(), ltx));
        A03(ltx);
        ltx.A01(ltx.A07.A02(ltx));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A03(LTX ltx) {
        InterfaceC50571OZg interfaceC50571OZg;
        AbstractC40249J6m abstractC40249J6m;
        if (ltx.A0A != null) {
            MIE mie = (MIE) ltx.A07.A04().get(ltx.A00);
            ltx.A0A.D5Y(mie.mActionBarTitleResId);
            boolean z = mie.mShowActionButton;
            InterfaceC50571OZg interfaceC50571OZg2 = ltx.A0A;
            if (z) {
                if (interfaceC50571OZg2 == null) {
                    return;
                }
                interfaceC50571OZg2.Cwm(ImmutableList.m411of((Object) ltx.A0B));
                interfaceC50571OZg = ltx.A0A;
                abstractC40249J6m = ltx.A0G;
            } else {
                if (interfaceC50571OZg2 == null) {
                    return;
                }
                interfaceC50571OZg2.Cwm(ImmutableList.m411of((Object) TitleBarButtonSpec.A0Q));
                interfaceC50571OZg = ltx.A0A;
                abstractC40249J6m = null;
            }
            interfaceC50571OZg.D2D(abstractC40249J6m);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = ECJ.A09(this);
        ContextThemeWrapper contextThemeWrapperA09 = AbstractC44815L6u.A09(this);
        this.A01 = contextThemeWrapperA09;
        this.A05 = (NG5) C28231Dh.A01(contextThemeWrapperA09, 132032);
        this.A0C = (C133746Pz) C28231Dh.A01(this.A01, 49494);
        TitleBarButtonSpec titleBarButtonSpec = TitleBarButtonSpec.A0Q;
        JUQ juq = new JUQ();
        juq.A07 = getString(2132030213);
        this.A0B = new TitleBarButtonSpec(juq);
    }

    @Override // p000X.InterfaceC50567OZc
    public void AGE(int i, String str) {
        Intent intent = this.A06.A01;
        if (intent != null) {
            intent.setFlags(67108864);
            AbstractC44811L6q.A0t(intent, this, AbstractC44812L6r.A0o(this.A0I));
            return;
        }
        if (str != null) {
            AbstractC76803hP.A03().putExtra("user_entered_pin", str);
        }
        C48110Mtu c48110Mtu = this.A08;
        if (c48110Mtu != null) {
            if (i == -1) {
                c48110Mtu.A02.A02.A02(c48110Mtu.A01);
                c48110Mtu.A03.A03();
                return;
            }
            C48698NLi c48698NLi = c48110Mtu.A03;
            int i2 = c48698NLi.A00;
            if (i2 != 0) {
                C48698NLi.A01(c48698NLi, i2 - 1, false);
                return;
            }
            PaymentPhaseActivity paymentPhaseActivity = (PaymentPhaseActivity) c48698NLi.A01;
            AnonymousClass066.A04(paymentPhaseActivity.BH4().A0T() <= 1);
            paymentPhaseActivity.finish();
        }
    }

    @Override // p000X.InterfaceC50567OZc
    public void AGi(String str) {
    }

    @Override // p000X.InterfaceC50567OZc
    public Bundle AZG() {
        return null;
    }

    @Override // p000X.InterfaceC50567OZc
    public String B4w() {
        return null;
    }

    @Override // p000X.InterfaceC50567OZc
    public long B5f() {
        AnonymousClass066.A00(this.A06.A05);
        Long l = this.A06.A05.mPinId;
        Optional present = l != null ? new Present(l) : Absent.INSTANCE;
        if (present.isPresent()) {
            return AnonymousClass001.A07(present.get());
        }
        C18N.A0I(this.A0H).DBR(__redex_internal_original_name, "Illegal state where the PIN is expected to be present but is found to be missing");
        AGE(0, null);
        return 0L;
    }

    @Override // p000X.InterfaceC50567OZc
    public String BFy(String str) {
        return this.A02.getString(str);
    }

    @Override // p000X.InterfaceC50567OZc
    public EnumC46577MGe BMT() {
        return null;
    }

    @Override // p000X.InterfaceC50567OZc
    public void BQv(ServiceException serviceException, OYj oYj, boolean z) {
        PaymentsLoggingSessionData paymentsLoggingSessionData = this.A06.A09;
        if (paymentsLoggingSessionData != null) {
            NMB nmb = this.A0F;
            nmb.A07(paymentsLoggingSessionData, serviceException.toString(), TraceFieldType.ErrorCode);
            nmb.A04(PaymentsFlowStep.A0s, this.A06.A09, "payflows_fail");
        }
        oYj.BSY();
        oYj.D7C();
        if (z) {
            oYj.BjL(serviceException);
            return;
        }
        FbUserSession fbUserSession = this.A04;
        AnonymousClass066.A00(fbUserSession);
        AbstractC48732NOf.A04(fbUserSession, serviceException, this.A01);
    }

    @Override // p000X.InterfaceC50567OZc
    public void BhT() {
        PaymentsLoggingSessionData paymentsLoggingSessionData = this.A06.A09;
        if (paymentsLoggingSessionData != null) {
            NMB nmb = this.A0F;
            nmb.A07(paymentsLoggingSessionData, "success", "exit");
            nmb.A04(PaymentsFlowStep.A0s, this.A06.A09, "payflows_success");
        }
    }

    @Override // p000X.InterfaceC50567OZc
    public void BlT() {
        CustomViewPager customViewPager = this.A09;
        customViewPager.A0S(customViewPager.A0I() + 1, true);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        int iA0I = this.A09.A0I();
        if (iA0I > 0) {
            this.A09.A0M(iA0I - 1);
            return true;
        }
        AGE(0, null);
        return true;
    }

    @Override // p000X.InterfaceC50567OZc
    public void C6h() {
        PaymentsLoggingSessionData paymentsLoggingSessionData = this.A06.A09;
        if (paymentsLoggingSessionData != null) {
            NMB nmb = this.A0F;
            nmb.A07(paymentsLoggingSessionData, "forget", "button_name");
            nmb.A04(PaymentsFlowStep.A0s, this.A06.A09, "payflows_click");
        }
    }

    @Override // p000X.InterfaceC50567OZc
    public void CK9() {
    }

    @Override // p000X.InterfaceC50567OZc
    public void CUm() {
        C48110Mtu c48110Mtu = this.A08;
        if (c48110Mtu != null) {
            c48110Mtu.A03.A03();
        }
    }

    @Override // p000X.InterfaceC50567OZc
    public void D2V(int i) {
        this.A09.A0S(i, false);
    }

    @Override // p000X.InterfaceC50567OZc
    public void DDe(String str, String str2) {
        this.A02.putString(str, str2);
    }

    @Override // p000X.InterfaceC50567OZc
    public void DFH(int i) {
        ECH.A1T(this.A0C, i);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra = null;
        if (i != 0) {
            if (i != 1) {
                super.onActivityResult(i, i2, intent);
                return;
            } else if (i2 != -1) {
                return;
            }
        } else {
            if (i2 != -1 || intent == null) {
                AGE(i2, null);
                return;
            }
            stringExtra = intent.getStringExtra("user_entered_pin");
        }
        AGE(-1, stringExtra);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1513509516);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A01), viewGroup, C01932._name_removed__res_0x7f1e0604);
        C0DX.A08(-1655580650, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1941895541);
        AbstractC46990MZl abstractC46990MZl = this.A07;
        if (abstractC46990MZl != null) {
            abstractC46990MZl.A05();
        }
        super.onDestroy();
        C0DX.A08(-754842633, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-128676378);
        super.onPause();
        A01(null);
        C0DX.A08(-1960406795, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-592541810);
        super.onResume();
        AbstractC46990MZl abstractC46990MZl = this.A07;
        if (abstractC46990MZl != null) {
            A01(abstractC46990MZl.A02(this));
        }
        C0DX.A08(-377462353, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("payment_pin_params", this.A06);
        bundle.putInt("page_index", this.A00);
        bundle.putBundle("values_storage", this.A02);
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundleA0G;
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            this.A06 = (PaymentPinParams) bundle.getParcelable("payment_pin_params");
            this.A00 = bundle.getInt("page_index");
            bundleA0G = bundle.getBundle("values_storage");
        } else {
            this.A06 = (PaymentPinParams) requireArguments().getParcelable("payment_pin_params");
            bundleA0G = C18N.A0G();
        }
        this.A02 = bundleA0G;
        this.A03 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
        boolean z = this.A06.A0G;
        View view2 = this.mView;
        if (z) {
            PaymentsTitleBarViewStub paymentsTitleBarViewStub = (PaymentsTitleBarViewStub) AbstractC07540Bh.A02(view2, R.id._name_removed__res_0x7f0b171f);
            PaymentsDecoratorParams paymentsDecoratorParams = this.A06.A08;
            AnonymousClass066.A00(this.A04);
            AbstractC44814L6t.A18((ViewGroup) this.mView, paymentsDecoratorParams, paymentsTitleBarViewStub, new O11(this, 0));
            this.A0A = paymentsTitleBarViewStub.A06;
        } else {
            AbstractC07540Bh.A02(view2, R.id._name_removed__res_0x7f0b171f).setVisibility(8);
        }
        CustomViewPager customViewPager = (CustomViewPager) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b10e2);
        this.A09 = customViewPager;
        customViewPager.A02 = false;
        customViewPager.A0U(new LMO(this, 1));
        PaymentPin paymentPin = this.A06.A05;
        if (paymentPin != null) {
            A02(paymentPin, this);
            return;
        }
        NG5 ng5 = this.A05;
        FbUserSession fbUserSession = this.A04;
        AnonymousClass066.A00(fbUserSession);
        C46319Lwf c46319Lwf = new C46319Lwf(this);
        O4M o4m = new O4M(fbUserSession, ng5, 0);
        C09D c09dA00 = C09D.A00("P2P_PAYMENT_PIN_FETCH_FAILED", "Payment PIN failed to fetch");
        C48074MtB c48074MtB = new C48074MtB();
        c48074MtB.A02 = null;
        c48074MtB.A01 = null;
        c48074MtB.A00 = c09dA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ng5.A03 = NG5.A00(c48074MtB, c46319Lwf, ng5, o4m, ng5.A03);
    }
}
