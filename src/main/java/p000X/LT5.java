package p000X;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.auth.settings.PaymentPinSettingsActivity;
import com.facebook.payments.auth.settings.PaymentPinSettingsParams;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.resources.p103ui.FbSwitch;
import com.facebook.resources.p103ui.FbTextView;
import com.facebookpay.logging.FBPayLoggerData;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LT5 extends C62082rd {
    public static final String __redex_internal_original_name = "PaymentPinSettingsV3Fragment";
    public Context A00;
    public View A01;
    public View A02;
    public View A03;
    public TextView A04;
    public Group A05;
    public FbUserSession A06;
    public C45043LLl A07;
    public PaymentPinSettingsParams A09;
    public PaymentsLoggingSessionData A0A;
    public FbSwitch A0B;
    public FbSwitch A0C;
    public FbTextView A0D;
    public FbTextView A0E;
    public FbTextView A0F;
    public FbTextView A0G;
    public ListenableFuture A0H;
    public View A0K;
    public ProgressBar A0L;
    public FbTextView A0M;
    public ListenableFuture A0N;
    public static final int[][] A0k = {new int[]{R.attr.state_checked}, StateSet.WILD_CARD};
    public static final String A0j = LT5.class.getName();
    public boolean A0J = false;
    public final C0M4 A0W = ECF.A0V(this, 132012);
    public final C0M4 A0Y = ECF.A0V(this, 131997);
    public final C0M4 A0Z = ECF.A0V(this, 132013);
    public final C0M4 A0b = C271818c.A00(131448);
    public final C0M4 A0X = ECF.A0V(this, 132008);
    public final C0M4 A0f = ECK.A0N();
    public final C0M4 A0h = C271918d.A00(131836);
    public final C0M4 A0T = C271918d.A00(132010);
    public final C0M4 A0c = AbstractC44814L6t.A0I();
    public final C0M4 A0d = C271818c.A00(132002);
    public final C0M4 A0i = AbstractC44814L6t.A0H();
    public final C0M4 A0V = ECF.A0V(this, 132035);
    public final C0M4 A0U = ECF.A0V(this, 115369);
    public final C0M4 A0e = AbstractC44814L6t.A0G();
    public final C0M4 A0a = new C27801Bb(this, 131985);
    public PaymentPin A0O = PaymentPin.A00;
    public FbpayPin A08 = FbpayPin.A01;
    public boolean A0I = false;
    public final CompoundButton.OnCheckedChangeListener A0S = new C48846Nby(this, 0);
    public final CompoundButton.OnCheckedChangeListener A0g = new C48846Nby(this, 1);
    public final View.OnClickListener A0Q = ViewOnClickListenerC48815NbS.A00(this, 23);
    public final View.OnTouchListener A0R = new ViewOnTouchListenerC48824Nbb(this, 0);
    public final Handler A0P = new Handler(Looper.getMainLooper(), new NRQ(this, 1));

    public static C48205Mvu A01(EnumC46577MGe enumC46577MGe, LT5 lt5) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("payment_type", "FBPAY_HUB");
        C48205Mvu c48205Mvu = new C48205Mvu(enumC46577MGe);
        c48205Mvu.A09 = lt5.A0A;
        c48205Mvu.A0A = PaymentItemType.A0W;
        c48205Mvu.A02 = bundleA0G;
        c48205Mvu.A04 = lt5.A08;
        return c48205Mvu;
    }

    private void A02() {
        ProgressBar progressBar = this.A0L;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        this.A03.setEnabled(false);
        this.A04.setEnabled(false);
        FbSwitch fbSwitch = this.A0C;
        View.OnTouchListener onTouchListener = this.A0R;
        fbSwitch.setOnTouchListener(onTouchListener);
        this.A0B.setOnTouchListener(onTouchListener);
    }

    public static void A03(View view, LT5 lt5) {
        view.setOnTouchListener(lt5.A0R);
        Handler handler = lt5.A0P;
        Message messageObtainMessage = handler.obtainMessage(9999);
        messageObtainMessage.obj = view;
        handler.sendMessageDelayed(messageObtainMessage, 300L);
    }

    public static void A04(EnumC46577MGe enumC46577MGe, LT5 lt5, int i) {
        lt5.A0b.get();
        Context context = lt5.A00;
        C48205Mvu c48205MvuA01 = A01(enumC46577MGe, lt5);
        c48205MvuA01.A0B = "LOCKED_PIN_RECOVER_WITH_PASSWORD_HUB";
        AbstractC10200Or.A04(AbstractC44812L6r.A08(context, c48205MvuA01), lt5, i);
    }

    public static void A05(EnumC46577MGe enumC46577MGe, LT5 lt5, String str, int i) {
        C48205Mvu c48205MvuA01 = A01(enumC46577MGe, lt5);
        if (enumC46577MGe == EnumC46577MGe.A09) {
            c48205MvuA01.A0D = AbstractC93744aC.A05(lt5).getString(2132022676);
        }
        lt5.A0b.get();
        Context context = lt5.A00;
        c48205MvuA01.A0B = str;
        AbstractC10200Or.A04(AbstractC44812L6r.A08(context, c48205MvuA01), lt5, i);
    }

    public static void A06(LT5 lt5) {
        N2D n2d = (N2D) lt5.A0Y.get();
        FbUserSession fbUserSession = lt5.A06;
        AnonymousClass066.A00(fbUserSession);
        if (n2d.A01(fbUserSession)) {
            AbstractC44815L6u.A1S(lt5.A0N);
            lt5.A0N = null;
            PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A0d;
            NjG njGA0i = AbstractC44812L6r.A0i();
            FbUserSession fbUserSession2 = lt5.A06;
            AnonymousClass066.A00(fbUserSession2);
            lt5.A0N = NjG.A00(C18N.A0G(), fbUserSession2, njGA0i, "disable_fingerprint_nonce");
            AbstractC44811L6q.A0K(lt5).A05(paymentsFlowStep, lt5.A0A, PaymentItemType.A0W);
            ListenableFuture listenableFuture = lt5.A0N;
            C1E6.A0C(lt5.A0f, new C45219La3(paymentsFlowStep, lt5, 1), listenableFuture);
        }
    }

    public static void A07(LT5 lt5) {
        AbstractC93754aD.A17(lt5.A0L);
        lt5.A03.setEnabled(true);
        lt5.A04.setEnabled(true);
        A03(lt5.A0C, lt5);
        A03(lt5.A0B, lt5);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A08(LT5 lt5) {
        boolean z;
        boolean z2;
        int i;
        A03(lt5.A0B, lt5);
        lt5.A0B.setOnCheckedChangeListener(null);
        if (!lt5.A0J) {
            Group group = lt5.A05;
            if (group != null) {
                group.setVisibility(8);
            }
            lt5.A0B.setVisibility(8);
            return;
        }
        C46974MYt c46974MYt = (C46974MYt) lt5.A0W.get();
        FbUserSession fbUserSession = lt5.A06;
        AnonymousClass066.A00(fbUserSession);
        if (c46974MYt.A02.A00.A04(255) != 12) {
            z = c46974MYt.A00(fbUserSession, c46974MYt.A03) == C0RG.A0N;
        }
        if (z) {
            N2D n2d = (N2D) lt5.A0Y.get();
            FbUserSession fbUserSession2 = lt5.A06;
            AnonymousClass066.A00(fbUserSession2);
            z2 = n2d.A01(fbUserSession2);
        }
        Group group2 = lt5.A05;
        if (group2 != null) {
            group2.setVisibility(0);
        }
        lt5.A0B.setVisibility(0);
        lt5.A0B.setChecked(z2);
        lt5.A0B.setOnCheckedChangeListener(lt5.A0g);
        NDI ndi = (NDI) lt5.A0U.get();
        boolean zA0C = A0C(lt5);
        FbTextView fbTextView = lt5.A0M;
        C0M4 c0m4 = ndi.A01;
        Resources resourcesA0C = ECK.A0C(c0m4);
        boolean zA1X = C18N.A1X(NOo.A00(), 36324728855680851L);
        boolean zA02 = NOo.A02();
        if (zA1X) {
            i = 2132022651;
            if (zA02) {
                i = 2132026870;
            }
        } else {
            i = 2132022650;
            if (zA02) {
                i = 2132026869;
            }
        }
        C0M4 c0m42 = ndi.A00;
        C46966MYl c46966MYl = (C46966MYl) c0m42.get();
        ((C46966MYl) c0m42.get()).A00();
        String strA0l = AbstractC93744aC.A0l(resourcesA0C, c46966MYl.A01(C0RG.A00), i);
        if (zA0C) {
            fbTextView.setText(NDI.A00(strA0l, ECK.A0C(c0m4).getString(2132022637)));
        } else {
            fbTextView.setText(strA0l);
        }
        lt5.A0B.setEnabled(z2 ? true ^ A0C(lt5) : true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(LT5 lt5) {
        boolean z;
        PaymentsDecoratorParams.A01();
        PaymentPinSettingsParams paymentPinSettingsParams = lt5.A09;
        PaymentsDecoratorParams paymentsDecoratorParams = paymentPinSettingsParams.A01;
        FbpayPin fbpayPin = lt5.A08;
        if (fbpayPin != null) {
            z = "ACTIVE".equals(fbpayPin.A00);
        }
        Intent intent = paymentPinSettingsParams.A00;
        PaymentPinSettingsParams paymentPinSettingsParams2 = new PaymentPinSettingsParams();
        Preconditions.checkNotNull(paymentsDecoratorParams);
        paymentPinSettingsParams2.A01 = paymentsDecoratorParams;
        paymentPinSettingsParams2.A00 = intent;
        paymentPinSettingsParams2.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lt5.A09 = paymentPinSettingsParams2;
    }

    public static void A0A(LT5 lt5, int i) {
        FbpayPin fbpayPin = lt5.A08;
        if (fbpayPin != null && fbpayPin.A00 != null) {
            if (A0C(lt5)) {
                A04(EnumC46577MGe.A07, lt5, i);
                return;
            } else {
                A05(EnumC46577MGe.A09, lt5, "VERIFY_PIN_TO_ENABLE_PIN_HUB", i);
                return;
            }
        }
        lt5.A0b.get();
        Context context = lt5.A00;
        C48205Mvu c48205MvuA01 = A01(EnumC46577MGe.A06, lt5);
        c48205MvuA01.A0D = AbstractC93744aC.A05(lt5).getString(2132022608);
        c48205MvuA01.A0B = "CREATE_PIN_FROM_HUB";
        AbstractC10200Or.A04(AbstractC44812L6r.A08(context, c48205MvuA01), lt5, i);
    }

    public static void A0B(LT5 lt5, boolean z) {
        if (lt5.A0I) {
            return;
        }
        lt5.A0I = true;
        lt5.A03.setVisibility(z ? 0 : 4);
        int iA01 = AbstractC165627oS.A01(z ? 1 : 0);
        lt5.A04.setVisibility(iA01);
        View view = lt5.A02;
        if (view != null) {
            view.setVisibility(iA01);
        }
        View view2 = lt5.A01;
        if (view2 != null) {
            view2.setVisibility(iA01);
        }
        lt5.A02();
        AbstractC44811L6q.A0K(lt5).A05(PaymentsFlowStep.A1b, lt5.A0A, PaymentItemType.A0W);
        C5LB c5lbA0b = AbstractC36439HSu.A0b(lt5.A0e);
        Executor executorA14 = C18N.A14(lt5.A0f);
        NM9 nm9 = (NM9) lt5.A0a.get();
        FbUserSession fbUserSession = lt5.A06;
        AnonymousClass066.A00(fbUserSession);
        c5lbA0b.A05(LWn.A00(lt5, 12), nm9.A03(fbUserSession), "FETCH_PIN_API_REQUEST_FOR_SETTINGS_V3", executorA14);
    }

    public static boolean A0C(LT5 lt5) {
        FbpayPin fbpayPin = lt5.A08;
        return fbpayPin != null && "LOCKED".equals(fbpayPin.A00);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FBPayLoggerData fBPayLoggerData;
        this.A06 = ECJ.A09(this);
        this.A00 = AbstractC44815L6u.A09(this);
        this.A09 = (PaymentPinSettingsParams) requireArguments().getParcelable("payment_pin_settings_params");
        C45043LLl c45043LLl = (C45043LLl) N3L.A00(this).get(C45043LLl.class);
        this.A07 = c45043LLl;
        PaymentsLoggingSessionData paymentsLoggingSessionData = this.A0A;
        if (paymentsLoggingSessionData != null) {
            fBPayLoggerData = AbstractC47315Mg3.A00(paymentsLoggingSessionData);
        } else {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            fBPayLoggerData = new FBPayLoggerData(null, PaymentItemType.A0W.mValue, AbstractC104534v3.A01(), null, AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x));
        }
        c45043LLl.A02 = fBPayLoggerData;
        this.A0c.get();
        if (NOr.A02()) {
            C45043LLl c45043LLl2 = this.A07;
            NKp.A03(new M7F(c45043LLl2, c45043LLl2.A03, PaymentItemType.A0W.mValue));
        }
    }

    public void A1X() {
        FragmentActivity activity = getActivity();
        if (activity instanceof PaymentPinSettingsActivity) {
            PaymentPinSettingsActivity paymentPinSettingsActivity = (PaymentPinSettingsActivity) activity;
            PaymentsLoggingSessionData paymentsLoggingSessionData = this.A0A;
            AnonymousClass066.A00(paymentsLoggingSessionData);
            FBPayLoggerData fBPayLoggerDataA00 = AbstractC47315Mg3.A00(paymentsLoggingSessionData);
            AnonymousClass066.A00(paymentPinSettingsActivity.A06);
            if (NOr.A01()) {
                PaymentPinSettingsActivity.A1A(paymentPinSettingsActivity);
                C0A7 c0a7A0F = AbstractC22357AkI.A0F(paymentPinSettingsActivity);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("logger_data", fBPayLoggerDataA00);
                c0a7A0F.A0T(C95914eP.A09().A08.A00(bundleA0G, "PIN_BIO_SETTINGS"), "payment_pin_settings_fragment", com.facebook.orca.R.id._name_removed__res_0x7f0b08f6);
                c0a7A0F.A07();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1Y() {
        boolean z;
        FbpayPin fbpayPin;
        A03(this.A0C, this);
        this.A0C.setOnCheckedChangeListener(null);
        FbSwitch fbSwitch = this.A0C;
        FbpayPin fbpayPin2 = this.A08;
        if (fbpayPin2 != null) {
            z = "ACTIVE".equals(fbpayPin2.A00);
        }
        fbSwitch.setChecked(z);
        this.A0C.setOnCheckedChangeListener(this.A0S);
        NDI ndi = (NDI) this.A0U.get();
        boolean zA0C = A0C(this);
        FbTextView fbTextView = this.A0E;
        C0M4 c0m4 = ndi.A01;
        String string = ECK.A0C(c0m4).getString(2132022654);
        InterfaceC90164Io interfaceC90164IoA00 = NOo.A00();
        C1DO c1do = C1DO.A0A;
        if (C18N.A1V(c1do, interfaceC90164IoA00, 36321572054648525L)) {
            string = AbstractC44814L6t.A0n(c1do, NOo.A00(), 36884522008184339L);
        }
        if (zA0C) {
            fbTextView.setText(NDI.A00(string, ECK.A0C(c0m4).getString(2132022637)));
        } else {
            fbTextView.setText(string);
        }
        A08(this);
        int i = (!NOr.A04(this.A0c) || (((fbpayPin = this.A08) == null || !"DISABLED".equals(fbpayPin.A00)) && !A0C(this) && (fbpayPin == null || !"ACTIVE".equals(fbpayPin.A00)))) ? 8 : 0;
        this.A04.setVisibility(i);
        View view = this.A02;
        if (view != null) {
            view.setVisibility(i);
        }
        View view2 = this.A01;
        if (view2 != null) {
            view2.setVisibility(i);
        }
        this.A04.setText(A0C(this) ? 2132022656 : 2132022653);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x00fc, code lost:
    
        if (r8 == (-1)) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0006  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0008  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x001c  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        String str;
        FbpayPin fbpayPin;
        switch (i) {
            case 1001:
            case 1002:
            case 1004:
                if (i2 == -1) {
                    FbpayPin fbpayPin2 = this.A08;
                    if (fbpayPin2 != null && fbpayPin2.A00 != null) {
                        FbpayPin fbpayPin3 = new FbpayPin();
                        fbpayPin3.A00 = "ACTIVE";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A08 = fbpayPin3;
                        A09(this);
                        A1Y();
                    }
                    if (this.A08 != FbpayPin.A01) {
                    }
                    A0B(this, true);
                    break;
                }
                if (i2 == 0) {
                    if (intent != null && intent.getBooleanExtra("EXTRA_PIN_FLOW_EXIT_PIN_LOCKED", false)) {
                        A09(this);
                        str = "LOCKED";
                        fbpayPin = this.A08;
                        if (fbpayPin != null && fbpayPin.A00 != null) {
                            FbpayPin fbpayPin4 = new FbpayPin();
                            fbpayPin4.A00 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = fbpayPin4;
                            A09(this);
                        }
                    }
                    A1Y();
                    break;
                }
                break;
            case 1003:
                if (i2 == -1) {
                    str = "DISABLED";
                } else if (i2 == 0) {
                }
                fbpayPin = this.A08;
                if (fbpayPin != null) {
                    break;
                }
                break;
            case 1005:
                if (i2 == -1) {
                    if (intent != null && intent.hasExtra("user_entered_pin")) {
                        String stringExtra = intent.getStringExtra("user_entered_pin");
                        AnonymousClass066.A02(stringExtra, "expected extra '%s' to be stored in data. Request Code=%s", AnonymousClass001.A1a("user_entered_pin", i));
                        String stringExtra2 = intent.getStringExtra("EXTRA_AUTH_FLOW_TYPE");
                        ListenableFuture listenableFuture = this.A0H;
                        if (AbstractC85763z2.A02(listenableFuture)) {
                            listenableFuture.cancel(true);
                        }
                        this.A0H = null;
                        PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A0U;
                        NjG njGA0i = AbstractC44812L6r.A0i();
                        FbUserSession fbUserSession = this.A06;
                        AnonymousClass066.A00(fbUserSession);
                        this.A0H = njGA0i.A02(fbUserSession, stringExtra);
                        A02();
                        AbstractC44811L6q.A0K(this).A05(paymentsFlowStep, this.A0A, PaymentItemType.A0W);
                        ListenableFuture listenableFuture2 = this.A0H;
                        C1E6.A0C(this.A0f, new C49924O4j(this, paymentsFlowStep, stringExtra2, 1), listenableFuture2);
                        break;
                    }
                }
                if (i2 == 0) {
                }
                break;
            case 1006:
                if (i2 == -1) {
                    if (intent != null) {
                        if (((NOr) this.A0c.get()).A05()) {
                            intent.getStringExtra("user_entered_pin");
                        }
                        A06(this);
                        N2D n2d = (N2D) this.A0Y.get();
                        FbUserSession fbUserSession2 = this.A06;
                        AnonymousClass066.A00(fbUserSession2);
                        n2d.A00(fbUserSession2, false);
                        A08(this);
                        A0B(this, true);
                        A1X();
                        break;
                    }
                }
                if (i2 == 0) {
                }
                break;
            case 1007:
                if (i2 == -1) {
                    str = "ACTIVE";
                }
                fbpayPin = this.A08;
                if (fbpayPin != null) {
                }
                break;
            case 1008:
                break;
            default:
                super.onActivityResult(i, i2, intent);
                if (i2 == 0) {
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1413320525);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A00), viewGroup, C01932._name_removed__res_0x7f1e0608);
        C0DX.A08(-1170489618, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-767479319);
        super.onDestroy();
        AbstractC36439HSu.A0b(this.A0e).A06("FETCH_PIN_API_REQUEST_FOR_SETTINGS_V3");
        C0DX.A08(2011819878, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1326569730);
        this.A0C.setOnCheckedChangeListener(null);
        this.A0B.setOnCheckedChangeListener(null);
        AbstractC44815L6u.A1S(this.A0H);
        this.A0H = null;
        AbstractC44815L6u.A1S(this.A0N);
        this.A0N = null;
        this.A0P.removeMessages(9999);
        super.onDestroyView();
        C0DX.A08(175547097, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("payments_logging_session_datra", this.A0A);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0219  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        PaymentsLoggingSessionData paymentsLoggingSessionDataA00;
        View view2;
        PaymentsTitleBarViewStub paymentsTitleBarViewStub;
        InterfaceC90164Io interfaceC90164IoA00;
        C1DO c1do;
        super.onViewCreated(view, bundle);
        this.A03 = AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b0586);
        this.A0K = AbstractC07540Bh.A01(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b10e3);
        this.A0L = (ProgressBar) AbstractC07540Bh.A01(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b0857);
        this.A0G = (FbTextView) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b1455);
        this.A0C = (FbSwitch) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b1457);
        this.A0B = (FbSwitch) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b1453);
        this.A0F = (FbTextView) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b1458);
        this.A0D = (FbTextView) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b1454);
        this.A0E = (FbTextView) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b1192);
        this.A05 = (Group) AbstractC07540Bh.A01(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b088a);
        this.A0M = (FbTextView) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b088e);
        this.A04 = AbstractC44812L6r.A0G(this, com.facebook.orca.R.id._name_removed__res_0x7f0b12fe);
        this.A02 = AbstractC07540Bh.A01(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b0432);
        this.A01 = AbstractC07540Bh.A01(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b0431);
        this.A0J = ((C46974MYt) this.A0W.get()).A01();
        if (bundle == null) {
            Bundle bundle2 = this.mArguments;
            if (bundle2 != null) {
                this.A0A = (PaymentsLoggingSessionData) bundle2.getParcelable("payments_logging_session_datra");
            }
            if (this.A0A == null) {
                this.A0h.get();
                paymentsLoggingSessionDataA00 = NDK.A00(PaymentsFlowName.PAYMENT_SETTINGS);
            }
            view2 = this.A0K;
            if (view2 != null) {
                C48719NNc.A01(requireContext(), view2, AbstractC44810L6p.A0H(this.A0i));
            }
            FbTextView fbTextView = this.A0F;
            C0M4 c0m4 = this.A0i;
            C48719NNc.A02(fbTextView, AbstractC44815L6u.A0Q(this, c0m4));
            C48719NNc.A02(this.A0D, AbstractC44815L6u.A0Q(this, c0m4));
            C48719NNc.A02(this.A04, AbstractC44815L6u.A0Q(this, c0m4));
            this.A0E.setTextColor(AbstractC44815L6u.A0Q(this, c0m4).A09());
            this.A0M.setTextColor(AbstractC44815L6u.A0Q(this, c0m4).A09());
            FbSwitch fbSwitch = this.A0C;
            int[][] iArr = A0k;
            C48719NNc c48719NNcA0Q = AbstractC44815L6u.A0Q(this, c0m4);
            int iB7L = !C48719NNc.A03(c48719NNcA0Q) ? C48719NNc.A00(c48719NNcA0Q).B7L() : AbstractC22353AkE.A03(c48719NNcA0Q.A00, EnumC41571rt.A1N);
            C48719NNc c48719NNcA0Q2 = AbstractC44815L6u.A0Q(this, c0m4);
            fbSwitch.setTrackTintList(AbstractC36438HSt.A0O(iArr, iB7L, !C48719NNc.A03(c48719NNcA0Q2) ? C48719NNc.A00(c48719NNcA0Q2).Ak6() : AbstractC22353AkE.A03(c48719NNcA0Q2.A00, EnumC41571rt.A0a)));
            FbSwitch fbSwitch2 = this.A0B;
            C48719NNc c48719NNcA0Q3 = AbstractC44815L6u.A0Q(this, c0m4);
            int iB7L2 = !C48719NNc.A03(c48719NNcA0Q3) ? C48719NNc.A00(c48719NNcA0Q3).B7L() : AbstractC22353AkE.A03(c48719NNcA0Q3.A00, EnumC41571rt.A1N);
            C48719NNc c48719NNcA0Q4 = AbstractC44815L6u.A0Q(this, c0m4);
            fbSwitch2.setTrackTintList(AbstractC36438HSt.A0O(iArr, iB7L2, !C48719NNc.A03(c48719NNcA0Q4) ? C48719NNc.A00(c48719NNcA0Q4).Ak6() : AbstractC22353AkE.A03(c48719NNcA0Q4.A00, EnumC41571rt.A0a)));
            paymentsTitleBarViewStub = (PaymentsTitleBarViewStub) AbstractC07540Bh.A01(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b171f);
            if (paymentsTitleBarViewStub != null) {
                PaymentsDecoratorParams paymentsDecoratorParams = this.A09.A01;
                AnonymousClass066.A00(this.A06);
                AbstractC44814L6t.A18((ViewGroup) this.mView, paymentsDecoratorParams, paymentsTitleBarViewStub, new O11(this, 2));
                paymentsTitleBarViewStub.A06.D5Y(this.A0J ? 2132030229 : 2132030228);
            }
            this.A0G.setVisibility(8);
            this.A0F.setText(getString(2132022655));
            interfaceC90164IoA00 = NOo.A00();
            c1do = C1DO.A0A;
            if (C18N.A1V(c1do, interfaceC90164IoA00, 36321572054648525L)) {
                this.A0F.setText(AbstractC44814L6t.A0n(c1do, NOo.A00(), 36884522008118802L));
            }
            this.A0D.setText(getString(2132022652));
            this.A04.setOnClickListener(this.A0Q);
            this.A04.setText(2132022653);
            A1Y();
            A0B(this, false);
        }
        paymentsLoggingSessionDataA00 = (PaymentsLoggingSessionData) bundle.getParcelable("payments_logging_session_datra");
        this.A0A = paymentsLoggingSessionDataA00;
        view2 = this.A0K;
        if (view2 != null) {
        }
        FbTextView fbTextView2 = this.A0F;
        C0M4 c0m42 = this.A0i;
        C48719NNc.A02(fbTextView2, AbstractC44815L6u.A0Q(this, c0m42));
        C48719NNc.A02(this.A0D, AbstractC44815L6u.A0Q(this, c0m42));
        C48719NNc.A02(this.A04, AbstractC44815L6u.A0Q(this, c0m42));
        this.A0E.setTextColor(AbstractC44815L6u.A0Q(this, c0m42).A09());
        this.A0M.setTextColor(AbstractC44815L6u.A0Q(this, c0m42).A09());
        FbSwitch fbSwitch3 = this.A0C;
        int[][] iArr2 = A0k;
        C48719NNc c48719NNcA0Q5 = AbstractC44815L6u.A0Q(this, c0m42);
        if (!C48719NNc.A03(c48719NNcA0Q5)) {
        }
        C48719NNc c48719NNcA0Q22 = AbstractC44815L6u.A0Q(this, c0m42);
        fbSwitch3.setTrackTintList(AbstractC36438HSt.A0O(iArr2, iB7L, !C48719NNc.A03(c48719NNcA0Q22) ? C48719NNc.A00(c48719NNcA0Q22).Ak6() : AbstractC22353AkE.A03(c48719NNcA0Q22.A00, EnumC41571rt.A0a)));
        FbSwitch fbSwitch22 = this.A0B;
        C48719NNc c48719NNcA0Q32 = AbstractC44815L6u.A0Q(this, c0m42);
        if (!C48719NNc.A03(c48719NNcA0Q32)) {
        }
        C48719NNc c48719NNcA0Q42 = AbstractC44815L6u.A0Q(this, c0m42);
        fbSwitch22.setTrackTintList(AbstractC36438HSt.A0O(iArr2, iB7L2, !C48719NNc.A03(c48719NNcA0Q42) ? C48719NNc.A00(c48719NNcA0Q42).Ak6() : AbstractC22353AkE.A03(c48719NNcA0Q42.A00, EnumC41571rt.A0a)));
        paymentsTitleBarViewStub = (PaymentsTitleBarViewStub) AbstractC07540Bh.A01(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b171f);
        if (paymentsTitleBarViewStub != null) {
        }
        this.A0G.setVisibility(8);
        this.A0F.setText(getString(2132022655));
        interfaceC90164IoA00 = NOo.A00();
        c1do = C1DO.A0A;
        if (C18N.A1V(c1do, interfaceC90164IoA00, 36321572054648525L)) {
        }
        this.A0D.setText(getString(2132022652));
        this.A04.setOnClickListener(this.A0Q);
        this.A04.setText(2132022653);
        A1Y();
        A0B(this, false);
    }
}
