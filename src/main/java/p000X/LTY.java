package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentPinV2Activity;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.widget.CustomViewPager;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class LTY extends C62082rd implements InterfaceC50567OZc, InterfaceC876245z, OVB {
    public static final String __redex_internal_original_name = "PaymentPinV2Fragment";
    public int A00;
    public Context A01;
    public ProgressBar A02;
    public FbUserSession A03;
    public InterfaceC50579Oau A04;
    public FbpayPin A05;
    public PaymentPinParams A06;
    public AbstractC46990MZl A07;
    public C48272MyP A08;
    public LTB A09;
    public LSy A0A;
    public CustomViewPager A0B;
    public Bundle A0C;
    public LTU A0D;
    public N2J A0E;
    public final N17 A0I = (N17) C272118f.A01(132017);
    public final C0M4 A0H = AbstractC93744aC.A0G();
    public final NMB A0G = AbstractC44814L6t.A0X();
    public final C0M4 A0F = ECF.A0V(this, 132016);

    private PaymentPinParams A01(EnumC46577MGe enumC46577MGe) {
        C48205Mvu c48205Mvu = new C48205Mvu(enumC46577MGe);
        PaymentPinParams paymentPinParams = this.A06;
        c48205Mvu.A05 = paymentPinParams.A05;
        c48205Mvu.A04 = paymentPinParams.A04;
        c48205Mvu.A07 = paymentPinParams.A07;
        c48205Mvu.A01 = paymentPinParams.A01;
        c48205Mvu.A08 = paymentPinParams.A08;
        c48205Mvu.A09 = paymentPinParams.A09;
        c48205Mvu.A0A = paymentPinParams.A0A;
        c48205Mvu.A02 = paymentPinParams.A02;
        c48205Mvu.A0B = paymentPinParams.A0B;
        return new PaymentPinParams(c48205Mvu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A02() {
        LTU ltu = this.A0D;
        if (ltu == null || this.A07 == null) {
            return;
        }
        MIE mie = (MIE) this.A07.A04().get(ltu.requireArguments().getInt("savedTag"));
        AbstractC46990MZl abstractC46990MZl = this.A07;
        FbUserSession fbUserSession = this.A03;
        Preconditions.checkNotNull(fbUserSession);
        MWY mwyA03 = abstractC46990MZl.A03(fbUserSession, this.A0D, this, mie);
        Preconditions.checkNotNull(mwyA03);
        this.A0D.A0F = mwyA03;
    }

    private void A03(InterfaceC50423ORz interfaceC50423ORz) {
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

    public static void A04(LTY lty) {
        Intent intent = lty.A06.A01;
        if (intent != null) {
            intent.setFlags(67108864);
            AbstractC44810L6p.A15(intent, lty);
            return;
        }
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("user_back_press", true);
        C48272MyP c48272MyP = lty.A08;
        if (c48272MyP != null) {
            c48272MyP.A00(0, intentA03);
        }
    }

    public static void A05(LTY lty) {
        AbstractC46990MZl abstractC46990MZl;
        EnumC46577MGe enumC46577MGe = lty.A06.A06;
        N17 n17 = lty.A0I;
        Preconditions.checkNotNull(lty.A03);
        AbstractC46990MZl abstractC46990MZlA00 = n17.A00(enumC46577MGe);
        lty.A07 = abstractC46990MZlA00;
        PaymentPinParams paymentPinParams = lty.A06;
        abstractC46990MZlA00.A06(paymentPinParams.A09, paymentPinParams.A0A);
        if (lty.A0C == null) {
            lty.A0C = C18N.A0G();
        }
        lty.A02();
        InterfaceC50579Oau interfaceC50579Oau = lty.A04;
        if (interfaceC50579Oau != null && (abstractC46990MZl = lty.A07) != null) {
            OU8 ou8A01 = abstractC46990MZl.A01(interfaceC50579Oau, lty);
            Preconditions.checkNotNull(ou8A01);
            lty.A04.D2b(ou8A01);
        }
        lty.A0B.A0T(new LLY(lty.getChildFragmentManager(), lty));
        lty.A03(lty.A07.A02(lty));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(LTY lty) {
        boolean z;
        FbpayPin fbpayPin = lty.A05;
        if (fbpayPin != null) {
            z = "ACTIVE".equals(fbpayPin.A00);
        }
        PaymentPinParams paymentPinParams = lty.A06;
        EnumC46577MGe enumC46577MGe = paymentPinParams.A06;
        if (enumC46577MGe instanceof C46323Lwj) {
            enumC46577MGe = z ? EnumC46577MGe.A08 : EnumC46577MGe.A02;
        }
        C48205Mvu c48205MvuA00 = paymentPinParams.A00();
        c48205MvuA00.A06 = enumC46577MGe;
        PaymentPinParams paymentPinParams2 = lty.A06;
        c48205MvuA00.A09 = paymentPinParams2.A09;
        c48205MvuA00.A0A = paymentPinParams2.A0A;
        c48205MvuA00.A04 = lty.A05;
        lty.A06 = new PaymentPinParams(c48205MvuA00);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A03 = ECJ.A09(this);
        this.A01 = C0DE.A06(requireContext(), R.attr._name_removed__res_0x7f040a90, C01942._name_removed__res_0x7f1f036f);
        this.A0E = (N2J) AbstractC165617oR.A0l(this, 132299);
    }

    @Override // p000X.InterfaceC50567OZc
    public void AGE(int i, String str) {
        Intent intentA03;
        Intent intent = this.A06.A01;
        if (intent != null) {
            intent.setFlags(67108864);
            AbstractC44810L6p.A15(intent, this);
            return;
        }
        if (str != null) {
            intentA03 = AbstractC76803hP.A03();
            EnumC46577MGe enumC46577MGe = this.A06.A06;
            intentA03.putExtra("user_exit_flow_pin_action", enumC46577MGe != null ? enumC46577MGe.name() : null);
            intentA03.putExtra("user_entered_pin", str);
            intentA03.putExtra("EXTRA_AUTH_FLOW_TYPE", this.A06.A0B);
        } else {
            intentA03 = null;
        }
        C48272MyP c48272MyP = this.A08;
        if (c48272MyP != null) {
            c48272MyP.A00(i, intentA03);
        }
    }

    @Override // p000X.InterfaceC50567OZc
    public void AGi(String str) {
        Intent intentA03;
        Intent intent = this.A06.A01;
        if (intent != null) {
            intent.setFlags(67108864);
            AbstractC44810L6p.A15(intent, this);
            return;
        }
        if (str != null) {
            intentA03 = AbstractC76803hP.A03();
            EnumC46577MGe enumC46577MGe = this.A06.A06;
            intentA03.putExtra("user_exit_flow_pin_action", enumC46577MGe != null ? enumC46577MGe.name() : null);
            intentA03.putExtra("user_fingerprint_nonce", str);
        } else {
            intentA03 = null;
        }
        C48272MyP c48272MyP = this.A08;
        if (c48272MyP != null) {
            c48272MyP.A00(-1, intentA03);
        }
    }

    @Override // p000X.InterfaceC50567OZc
    public Bundle AZG() {
        PaymentPinParams paymentPinParams = this.A06;
        if (paymentPinParams != null) {
            return paymentPinParams.A02;
        }
        return null;
    }

    @Override // p000X.InterfaceC50567OZc
    public String B4w() {
        PaymentPin paymentPin;
        PaymentPinParams paymentPinParams = this.A06;
        if (paymentPinParams == null || (paymentPin = paymentPinParams.A05) == null) {
            return null;
        }
        return paymentPin.mFBPayPinStatus;
    }

    @Override // p000X.InterfaceC50567OZc
    public long B5f() {
        Preconditions.checkNotNull(this.A06.A05);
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
        return this.A0C.getString(str);
    }

    @Override // p000X.InterfaceC50567OZc
    public EnumC46577MGe BMT() {
        PaymentPinParams paymentPinParams = this.A06;
        if (paymentPinParams != null) {
            return paymentPinParams.A07;
        }
        return null;
    }

    @Override // p000X.InterfaceC50567OZc
    public void BQv(ServiceException serviceException, OYj oYj, boolean z) {
        PaymentsLoggingSessionData paymentsLoggingSessionData = this.A06.A09;
        if (paymentsLoggingSessionData != null) {
            NMB nmb = this.A0G;
            nmb.A07(paymentsLoggingSessionData, serviceException.toString(), TraceFieldType.ErrorCode);
            nmb.A04(PaymentsFlowStep.A0s, this.A06.A09, "payflows_fail");
        }
        oYj.BSY();
        oYj.D7C();
        if (z) {
            oYj.BjL(serviceException);
            return;
        }
        if (serviceException.errorCode == EnumC37701k2.CONNECTION_FAILURE) {
            FbUserSession fbUserSession = this.A03;
            Preconditions.checkNotNull(fbUserSession);
            AbstractC48732NOf.A04(fbUserSession, serviceException, this.A01);
            return;
        }
        OperationResult operationResult = serviceException.result;
        boolean zA1S = AnonymousClass001.A1S(operationResult);
        Throwable th = operationResult.errorThrowable;
        if (th == null || (!zA1S || !true)) {
            return;
        }
        N2J n2j = this.A0E;
        PaymentPinParams paymentPinParams = this.A06;
        n2j.A02(paymentPinParams.A09, paymentPinParams.A0A, th).A1G(AbstractC22358AkJ.A0L(this), "payment_pin_v2_fragment_error_dialog", true);
    }

    @Override // p000X.InterfaceC50567OZc
    public void BhT() {
    }

    @Override // p000X.InterfaceC50567OZc
    public void BlT() {
        CustomViewPager customViewPager = this.A0B;
        customViewPager.A0S(customViewPager.A0I() + 1, true);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        if (this.A09 != null && this.A0B.A0I() == this.A0B.A0J().A0D() - 1) {
            this.A09.Bqr();
            return true;
        }
        InterfaceC50579Oau interfaceC50579Oau = this.A04;
        if (interfaceC50579Oau != null && interfaceC50579Oau.Bqr()) {
            return true;
        }
        A04(this);
        return true;
    }

    @Override // p000X.InterfaceC50567OZc
    public void C6h() {
        this.A0G.A04(PaymentsFlowStep.A0v, this.A06.A09, "payflows_click");
        PaymentPinV2Activity.A1B(A01(EnumC46577MGe.A05), this.A08.A00, "payment_reset_pin_fragment");
    }

    @Override // p000X.OVB
    public boolean C6o(Bundle bundle, int i, boolean z) {
        if (i != 100001) {
            return false;
        }
        if (!z) {
            this.A08.A00(0, null);
            return true;
        }
        this.A06.A02.putAll(bundle);
        BlT();
        return true;
    }

    @Override // p000X.InterfaceC50567OZc
    public void CK9() {
        this.A0G.A04(PaymentsFlowStep.A1f, this.A06.A09, "payflows_redirect");
        PaymentPinV2Activity.A1B(A01(EnumC46577MGe.A07), this.A08.A00, "delete_with_password_fragment");
        FragmentActivity activity = getActivity();
        if (activity instanceof PaymentPinV2Activity) {
            ((PaymentPinV2Activity) activity).A02 = true;
        }
    }

    @Override // p000X.InterfaceC50567OZc
    public void CUm() {
        C48272MyP c48272MyP = this.A08;
        if (c48272MyP != null) {
            PaymentPinV2Activity paymentPinV2Activity = c48272MyP.A00;
            paymentPinV2Activity.setResult(0);
            paymentPinV2Activity.finish();
        }
    }

    @Override // p000X.InterfaceC50567OZc
    public void D2V(int i) {
        this.A0B.A0S(i, false);
    }

    @Override // p000X.InterfaceC50567OZc
    public void DDe(String str, String str2) {
        this.A0C.putString(str, str2);
    }

    @Override // p000X.InterfaceC50567OZc
    public void DFH(int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        Object obj;
        int i;
        InterfaceC50512OWe c49686Ntv;
        int i2;
        Object obj2;
        int i3;
        OU7 c49682Ntr;
        int i4;
        AbstractC46990MZl abstractC46990MZl;
        super.onAttachFragment(fragment);
        if (fragment instanceof LTU) {
            this.A0D = (LTU) fragment;
            A02();
            return;
        }
        if (fragment instanceof InterfaceC50579Oau) {
            InterfaceC50579Oau interfaceC50579Oau = (InterfaceC50579Oau) fragment;
            this.A04 = interfaceC50579Oau;
            if (interfaceC50579Oau == null || (abstractC46990MZl = this.A07) == null) {
                return;
            }
            OU8 ou8A01 = abstractC46990MZl.A01(interfaceC50579Oau, this);
            Preconditions.checkNotNull(ou8A01);
            this.A04.D2b(ou8A01);
            return;
        }
        if (fragment instanceof LTB) {
            LTB ltb = (LTB) fragment;
            this.A09 = ltb;
            if (ltb == null || (obj2 = this.A07) == null) {
                return;
            }
            if (obj2 instanceof C46333Lwt) {
                i4 = 1;
            } else {
                if (!(obj2 instanceof C46331Lwr)) {
                    if (obj2 instanceof C46337Lwx) {
                        i3 = 7;
                        c49682Ntr = new C49682Ntr(this, obj2, i3);
                    } else {
                        if (obj2 instanceof C46330Lwq) {
                            obj2 = ((C46330Lwq) obj2).A04;
                        } else if (obj2 instanceof C46327Lwn) {
                            obj2 = ((C46327Lwn) obj2).A02.get();
                            i3 = 7;
                            c49682Ntr = new C49682Ntr(this, obj2, i3);
                        } else {
                            if (obj2 instanceof C46335Lwv) {
                                i3 = 6;
                            } else if (obj2 instanceof C46336Lww) {
                                i3 = 5;
                            } else if (obj2 instanceof C46329Lwp) {
                                i3 = 4;
                            } else if (obj2 instanceof C46328Lwo) {
                                i3 = 3;
                            } else if (obj2 instanceof C46332Lws) {
                                i3 = 2;
                            } else if (!(obj2 instanceof C46338Lwy)) {
                                i3 = 0;
                            }
                            c49682Ntr = new C49682Ntr(this, obj2, i3);
                        }
                        i3 = 1;
                        c49682Ntr = new C49682Ntr(this, obj2, i3);
                    }
                    this.A09.A00 = c49682Ntr;
                    return;
                }
                i4 = 0;
            }
            c49682Ntr = new C49681Ntq(obj2, i4);
            this.A09.A00 = c49682Ntr;
            return;
        }
        if (fragment instanceof LSy) {
            LSy lSy = (LSy) fragment;
            this.A0A = lSy;
            if (lSy == null || (obj = this.A07) == null) {
                return;
            }
            if (obj instanceof C46333Lwt) {
                i2 = 3;
            } else {
                if (!(obj instanceof C46331Lwr)) {
                    if (obj instanceof C46337Lwx) {
                        i = 6;
                        c49686Ntv = new C49686Ntv(obj, i);
                    } else {
                        if (obj instanceof C46330Lwq) {
                            i = 5;
                        } else if (obj instanceof C46327Lwn) {
                            obj = ((C46327Lwn) obj).A02.get();
                            i = 6;
                        } else if (obj instanceof C46335Lwv) {
                            i = 4;
                        } else if (obj instanceof C46336Lww) {
                            i = 3;
                        } else if (obj instanceof C46329Lwp) {
                            i2 = 1;
                        } else if (obj instanceof C46328Lwo) {
                            i = 2;
                        } else if (obj instanceof C46332Lws) {
                            i2 = 0;
                        } else {
                            i = obj instanceof C46338Lwy ? 1 : 0;
                        }
                        c49686Ntv = new C49686Ntv(obj, i);
                    }
                    LSy lSy2 = this.A0A;
                    lSy2.A01 = c49686Ntv;
                    LSy.A02(lSy2);
                }
                i2 = 2;
            }
            c49686Ntv = new C49687Ntw(this, obj, i2);
            LSy lSy22 = this.A0A;
            lSy22.A01 = c49686Ntv;
            LSy.A02(lSy22);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1739012416);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A01), viewGroup, C01932._name_removed__res_0x7f1e0607);
        C0DX.A08(-790654787, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1072396782);
        AbstractC46990MZl abstractC46990MZl = this.A07;
        if (abstractC46990MZl != null) {
            abstractC46990MZl.A05();
        }
        super.onDestroy();
        C0DX.A08(-97306596, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-526816354);
        C46899MVk c46899MVk = (C46899MVk) this.A0F.get();
        c46899MVk.A06 = null;
        ListenableFuture listenableFuture = c46899MVk.A07;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
        }
        super.onDestroyView();
        C0DX.A08(-1162495900, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1151836515);
        super.onPause();
        A03(null);
        C0DX.A08(1383383934, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(995740973);
        super.onResume();
        AbstractC46990MZl abstractC46990MZl = this.A07;
        if (abstractC46990MZl != null) {
            A03(abstractC46990MZl.A02(this));
        }
        C0DX.A08(1914837699, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("payment_pin_params", this.A06);
        bundle.putInt("page_index", this.A00);
        bundle.putBundle("values_storage", this.A0C);
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundleA0G;
        ListenableFuture listenableFutureA03;
        FbpayPin fbpayPin;
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            this.A06 = (PaymentPinParams) bundle.getParcelable("payment_pin_params");
            this.A00 = bundle.getInt("page_index");
            bundleA0G = bundle.getBundle("values_storage");
        } else {
            this.A06 = (PaymentPinParams) requireArguments().getParcelable("payment_pin_params");
            bundleA0G = C18N.A0G();
        }
        this.A0C = bundleA0G;
        this.A02 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
        CustomViewPager customViewPager = (CustomViewPager) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b10e4);
        this.A0B = customViewPager;
        customViewPager.A02 = false;
        customViewPager.A0U(new LMO(this, 2));
        PaymentPinParams paymentPinParams = this.A06;
        if (paymentPinParams != null && (fbpayPin = paymentPinParams.A04) != null) {
            this.A05 = fbpayPin;
            A06(this);
            A05(this);
            return;
        }
        C0M4 c0m4 = this.A0F;
        C46899MVk c46899MVk = (C46899MVk) c0m4.get();
        c46899MVk.A06 = new C47792MoL(this);
        c46899MVk.A00 = this;
        C46899MVk c46899MVk2 = (C46899MVk) c0m4.get();
        FbUserSession fbUserSession = this.A03;
        Preconditions.checkNotNull(fbUserSession);
        PaymentPinParams paymentPinParams2 = this.A06;
        c46899MVk2.A03.get();
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36310512526950801L)) {
            listenableFutureA03 = C18N.A0f();
            N2K n2k = C95914eP.A09().A07;
            M7G m7g = n2k.A02.A01.A02;
            NKp.A02(m7g.A03.A00, m7g);
            LiveData liveDataA01 = n2k.A01();
            liveDataA01.observe(c46899MVk2.A00, new C48884Ncg(0, listenableFutureA03, liveDataA01, c46899MVk2));
        } else {
            listenableFutureA03 = ((NM9) c46899MVk2.A02.get()).A03(fbUserSession);
        }
        ((NNb) c46899MVk2.A01.get()).A05(PaymentsFlowStep.A1K, paymentPinParams2.A09, paymentPinParams2.A0A);
        C47792MoL c47792MoL = c46899MVk2.A06;
        if (c47792MoL != null) {
            c47792MoL.A00.A02.setVisibility(0);
        }
        C1E6.A0C(c46899MVk2.A04, new C45184LWe(paymentPinParams2, c46899MVk2, 10), listenableFutureA03);
        c46899MVk2.A07 = listenableFutureA03;
        C1E6.A03(listenableFutureA03).addListener(new O8Y(c46899MVk2), C18N.A14(c46899MVk2.A04));
    }
}
