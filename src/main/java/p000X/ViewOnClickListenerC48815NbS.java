package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.preference.EditTextPreference;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.zombification.PhoneReconfirmationRequestCodeFragment;
import com.facebook.messenger.bugreporter.bottomsheet.MessengerBugReporterConsentFlowBottomSheetDialogFragment;
import com.facebook.nativetemplates.p080fb.action.zeroopenzeroratedcheckoutv2.OpenZeroRatedCheckoutActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.oxygen.preloads.integration.appupdates.orca.AppUpdatePreferenceFragment;
import com.facebook.payments.auth.dynamicdescriptor.DynamicDescriptorMainActivity;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentPinV2Activity;
import com.facebook.payments.common.country.PaymentsCountrySelectorView;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.payments.paymentmethods.cardform.CardFormActivity;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.cardform.DeleteFbPaymentCardDialogFragment;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.shipping.form.ShippingAddressActivity;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.facebook.quicksilver.webviewservice.QuicksilverSandboxConsentBottomSheetActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.facebook.secure.securewebview.SecureWebView;
import com.facebook.securedaction.challenges.fido.FIDOPreferenceActivity;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.store.StickerStoreFragment;
import com.facebook.zero.internal.ZeroUrlDebugActivity;
import com.facebookpay.logging.LoggingContext;
import com.facebookpay.paypal.model.PaypalConsentLaunchParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.NbS */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48815NbS implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2834$t;
    public final Object A00;

    public ViewOnClickListenerC48815NbS(Object obj, int i) {
        this.f2834$t = i;
        this.A00 = obj;
    }

    public static ViewOnClickListenerC48815NbS A00(Object obj, int i) {
        return new ViewOnClickListenerC48815NbS(obj, i);
    }

    public static void A01(View view, Object obj, int i) {
        view.setOnClickListener(new ViewOnClickListenerC48815NbS(obj, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:813:0x111c, code lost:
    
        if (r2.equals(r0) == false) goto L808;
     */
    /* JADX WARN: Code restructure failed: missing block: B:816:0x1125, code lost:
    
        if (r2.equals("boost_screen_load") != false) goto L817;
     */
    /* JADX WARN: Code restructure failed: missing block: B:817:0x1127, code lost:
    
        r3 = (p000X.HTL) p000X.C273418w.A0D(r8.A02);
        r2 = r23.getContext();
        r15 = r3.A0A(r2, r2.getString(2132031095));
        r15.ABM();
        r0 = (p000X.C48145Mue) p000X.C28231Dh.A01(r2, 132305);
        r2 = ((p000X.NFz) r8).A00;
        r12 = r2.A01;
        r11 = r2.A08;
        r9 = ((p000X.NFz) r8).A02;
        r2 = new p000X.C49677Ntm(r23, r15, r8, r6, r10);
        r7 = new p000X.C45414LdX();
        p000X.C24750yX.A0G(r12, 0);
        r7.A08("legacy_account_id", r12);
        r7.A08("verification_code", r10);
        p000X.C24750yX.A0G(r11, 0);
        r7.A08("credential_id", r11);
        r7.A08("entrypoint", p000X.AbstractC47302Mfp.A00(r9));
        r6 = new p000X.C99824lL(r7);
        r5 = p000X.C1O9.A02(r4);
        p000X.AbstractC93734aB.A1N(r6, 412873616736935L);
        r4 = r5.A04(r6);
        r3 = 27;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:708:0x0d0d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:767:0x0fef  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x0ff9  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        int iA05;
        int i;
        String str;
        EditText editText;
        String strA0p;
        String str2;
        String str3;
        C5LB c5lb;
        ListenableFuture listenableFutureA00;
        C4AW c45194LWp;
        C5LB c5lbA0b;
        Executor executorA14;
        ListenableFuture listenableFutureA04;
        C4AW c45193LWo;
        String str4;
        String str5;
        Object obj;
        LTU ltu;
        NNb nNb;
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        PaymentsFlowStep paymentsFlowStep;
        Object obj2;
        NNb nNb2;
        PaymentsLoggingSessionData paymentsLoggingSessionData2;
        PaymentsFlowStep paymentsFlowStep2;
        String str6;
        switch (this.f2834$t) {
            case 0:
                iA05 = C0DX.A05(1174899382);
                PhoneReconfirmationRequestCodeFragment phoneReconfirmationRequestCodeFragment = (PhoneReconfirmationRequestCodeFragment) this.A00;
                if (phoneReconfirmationRequestCodeFragment.getContext() != null) {
                    if (phoneReconfirmationRequestCodeFragment.A09 == null) {
                        phoneReconfirmationRequestCodeFragment.A09 = phoneReconfirmationRequestCodeFragment.A04.A1W(phoneReconfirmationRequestCodeFragment.getContext(), null, true);
                    }
                    if (phoneReconfirmationRequestCodeFragment.A0E && !phoneReconfirmationRequestCodeFragment.A0D) {
                        phoneReconfirmationRequestCodeFragment.A0D = true;
                        NGg.A00(AbstractC44815L6u.A0A("phone_reconfirmation_number_modified_event"), phoneReconfirmationRequestCodeFragment.A07, "phone_reconfirmation_request_code_screen", ImmutableMap.m424of((Object) "modified_field", (Object) "country_code"));
                    }
                    I00 i00 = phoneReconfirmationRequestCodeFragment.A09;
                    i00.A06 = new C49840O0s(phoneReconfirmationRequestCodeFragment, 0);
                    i00.A0C(view);
                }
                i = 2132316028;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(1984011532);
                MessengerBugReporterConsentFlowBottomSheetDialogFragment messengerBugReporterConsentFlowBottomSheetDialogFragment = (MessengerBugReporterConsentFlowBottomSheetDialogFragment) this.A00;
                Activity activityA1J = messengerBugReporterConsentFlowBottomSheetDialogFragment.A1J();
                if (activityA1J == null) {
                    i = 700722078;
                } else {
                    Preconditions.checkNotNull(messengerBugReporterConsentFlowBottomSheetDialogFragment.A02, "mSource null. OnCreate() should guarantee not null.");
                    N3P n3p = new N3P();
                    n3p.A00(activityA1J);
                    n3p.A01(messengerBugReporterConsentFlowBottomSheetDialogFragment.A02);
                    n3p.A00 = messengerBugReporterConsentFlowBottomSheetDialogFragment.A00;
                    n3p.A0C = false;
                    n3p.A02(false);
                    n3p.A0U = ((FbUserSessionImpl) ((C19p) messengerBugReporterConsentFlowBottomSheetDialogFragment.A08.get()).A02()).A04;
                    List list = messengerBugReporterConsentFlowBottomSheetDialogFragment.A04;
                    if (list != null) {
                        n3p.A0R = list;
                        n3p.A0W = true;
                    }
                    NE8 ne8 = new NE8(n3p);
                    messengerBugReporterConsentFlowBottomSheetDialogFragment.A05 = false;
                    ((C52W) messengerBugReporterConsentFlowBottomSheetDialogFragment.A07.get()).A0C(ne8);
                    messengerBugReporterConsentFlowBottomSheetDialogFragment.A0z();
                    C48703NLp c48703NLpA0L = AbstractC44810L6p.A0L(messengerBugReporterConsentFlowBottomSheetDialogFragment.A03);
                    AnonymousClass066.A00(messengerBugReporterConsentFlowBottomSheetDialogFragment.A01);
                    C48703NLp.A01(c48703NLpA0L, "do_not_include_logs", "button_tapped");
                    i = -1520587431;
                }
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(-852838758);
                OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity = (OpenZeroRatedCheckoutActivity) this.A00;
                EnumC46667MKt enumC46667MKt = EnumC46667MKt.A06;
                SecureWebView secureWebView = openZeroRatedCheckoutActivity.A0A;
                if (secureWebView == null) {
                    str = "webView";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                OpenZeroRatedCheckoutActivity.A1A(enumC46667MKt, openZeroRatedCheckoutActivity, secureWebView.getUrl(), null);
                openZeroRatedCheckoutActivity.finish();
                i = -1261667827;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(1238500635);
                ((C135316Wb) ((C135206Vq) this.A00).A0B.get()).A00();
                i = -138096588;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(368332235);
                AppUpdatePreferenceFragment appUpdatePreferenceFragment = (AppUpdatePreferenceFragment) this.A00;
                C28051Cd c28051Cd = AppUpdatePreferenceFragment.A08;
                C47787MoF c47787MoF = appUpdatePreferenceFragment.A03;
                if (c47787MoF != null) {
                    c47787MoF.A00.finish();
                }
                i = -1626687576;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(285577211);
                DynamicDescriptorMainActivity dynamicDescriptorMainActivity = (DynamicDescriptorMainActivity) this.A00;
                CallerContext callerContext = DynamicDescriptorMainActivity.A0N;
                C49808Nzl c49808Nzl = (C49808Nzl) dynamicDescriptorMainActivity.A05.get();
                dynamicDescriptorMainActivity.A2g();
                c49808Nzl.A00(dynamicDescriptorMainActivity, dynamicDescriptorMainActivity.A0B.A0B);
                i = 395476686;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(1255700235);
                ((FbFragmentActivity) this.A00).finish();
                i = -18813896;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(-1098820766);
                C46318Lwe.A00((C46318Lwe) this.A00);
                i = 1973043440;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(1840912546);
                C46317Lwd c46317Lwd = (C46317Lwd) this.A00;
                LSh lSh = ((NFz) c46317Lwd).A01;
                if (lSh == null) {
                    i = -77550143;
                } else {
                    FragmentActivity activity = lSh.getActivity();
                    if (activity != null && activity.getCurrentFocus() != null) {
                        InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(NFz.A01(c46317Lwd));
                        View currentFocus = NFz.A01(c46317Lwd).getCurrentFocus();
                        C24750yX.A0F(currentFocus);
                        inputMethodManagerA07.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
                    }
                    LSh lSh2 = ((NFz) c46317Lwd).A01;
                    C24750yX.A0K(lSh2, "null cannot be cast to non-null type com.facebook.payments.auth.dynamicdescriptor.fragments.DDInputCodeFragment");
                    C46314Lwa c46314Lwa = (C46314Lwa) lSh2;
                    LSh lSh3 = ((NFz) c46317Lwd).A01;
                    C24750yX.A0K(lSh3, "null cannot be cast to non-null type com.facebook.payments.auth.dynamicdescriptor.fragments.DDInputCodeFragment");
                    View view2 = lSh3.mView;
                    if (view2 != null && (editText = (EditText) view2.findViewById(R.id._name_removed__res_0x7f0b0655)) != null && editText.getText() != null && (strA0p = AbstractC22356AkH.A0p(editText)) != null && strA0p.length() != 0) {
                        FbUserSession fbUserSession = c46317Lwd.A01;
                        C24750yX.A0F(view);
                        String str7 = ((NFz) c46317Lwd).A02;
                        if (str7.length() != 0) {
                            switch (str7.hashCode()) {
                                case -1945468359:
                                    if (str7.equals("p2p_send")) {
                                        HTL htl = (HTL) C273418w.A0D(c46317Lwd.A02);
                                        Context context = view.getContext();
                                        C34820Gfu c34820GfuA0A = htl.A0A(context, context.getString(2132031095));
                                        c34820GfuA0A.ABM();
                                        C48145Mue c48145Mue = (C48145Mue) C28231Dh.A01(context, 132305);
                                        DynamicDescriptorParams dynamicDescriptorParams = ((NFz) c46317Lwd).A00;
                                        Object n0v = new N0V(view, c34820GfuA0A, c46317Lwd, c46314Lwa, strA0p);
                                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                                        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, dynamicDescriptorParams.A02, "app_id");
                                        C06T.A00(c06tA0Q, dynamicDescriptorParams.A0A, "device_id");
                                        C06T.A00(c06tA0Q, dynamicDescriptorParams.A0E, "restricted_entity_id");
                                        C06T.A00(c06tA0Q, "DYNAMIC_DESCRYPTOR", "auth_method");
                                        C06T.A00(c06tA0Q, "ALL", "auth_purpose");
                                        C06T.A00(c06tA0Q, dynamicDescriptorParams.A08, "cred_id");
                                        c06tA0Q.A0I(AbstractC93734aB.A0Q(anonymousClass067, "1234", "sensitive_string_value"), "csc");
                                        c06tA0Q.A0I(AbstractC93734aB.A0Q(anonymousClass067, strA0p, "sensitive_string_value"), "dd_code");
                                        C06T.A00(c06tA0Q, dynamicDescriptorParams.A00, "actor_id");
                                        c06tA0Q.A0I(AbstractC93734aB.A0Q(anonymousClass067, "token", "sensitive_string_value"), "token");
                                        C06T.A00(c06tA0Q, dynamicDescriptorParams.A0D, "payment_type");
                                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, false, "is_pay_nonce_needed");
                                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45876Llg.class, "FBPConsumerValidateMutation", null, "input", "fbandroid", -1209927749, 96, 995435913L, 995435913L, false, true));
                                        C1OB c1obA02 = C1O9.A02(fbUserSession);
                                        AbstractC93734aB.A1N(c99824lLA02, 412873616736935L);
                                        ListenableFuture listenableFutureA042 = c1obA02.A04(c99824lLA02);
                                        int i2 = 28;
                                        C1E6.A0C(c48145Mue.A01, L9u.A00(n0v, c48145Mue, i2), listenableFutureA042);
                                        break;
                                    }
                                    break;
                                case 3009503:
                                    str2 = "aymt";
                                    break;
                                case 130106941:
                                    break;
                                case 1731733506:
                                    str2 = "boost_load";
                                    break;
                                case 1788783896:
                                    str2 = "boost_create";
                                    break;
                            }
                        }
                    }
                    i = 647939937;
                }
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-489052660);
                FragmentActivity activity2 = ((Fragment) this.A00).getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                }
                i = 1133708992;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(-1262248731);
                LTU ltu2 = (LTU) this.A00;
                String str8 = (String) view.getTag();
                int i3 = ltu2.A00;
                if (i3 < 4) {
                    char[] cArr = ltu2.A0Z;
                    ltu2.A00 = i3 + 1;
                    cArr[i3] = str8.charAt(0);
                    ltu2.A0a[Math.max(ltu2.A00 - 1, 0)].setActivated(true);
                    if (ltu2.A00 == 1) {
                        ltu2.A0I.setText(ltu2.A0K);
                        AbstractC36439HSu.A0z(ltu2.getContext(), ltu2.A0I, C01872._name_removed__res_0x7f180228);
                    }
                }
                if (ltu2.A00 == 4) {
                    ltu2.A00 = 5;
                    MWY mwy = ltu2.A0F;
                    if (mwy != null) {
                        String strCopyValueOf = String.copyValueOf(ltu2.A0Z);
                        if (mwy instanceof C46326Lwm) {
                            C46326Lwm c46326Lwm = (C46326Lwm) mwy;
                            switch (c46326Lwm.f2775$t) {
                                case 0:
                                    C46334Lwu c46334Lwu = (C46334Lwu) c46326Lwm.A00;
                                    InterfaceC50567OZc interfaceC50567OZc = (InterfaceC50567OZc) c46326Lwm.A03;
                                    OYj oYj = (OYj) c46326Lwm.A01;
                                    c46334Lwu.A02.A05(PaymentsFlowStep.A2Y, c46334Lwu.A00, c46334Lwu.A01);
                                    oYj.DAR();
                                    c5lbA0b = c46334Lwu.A08;
                                    executorA14 = c46334Lwu.A09;
                                    NM9 nm9 = c46334Lwu.A06;
                                    String strA00 = InterfaceC50567OZc.A00(interfaceC50567OZc);
                                    PaymentsLoggingSessionData paymentsLoggingSessionData3 = c46334Lwu.A00;
                                    listenableFutureA04 = nm9.A07(strCopyValueOf, strA00, paymentsLoggingSessionData3 != null ? paymentsLoggingSessionData3.sessionId : null);
                                    c45193LWo = new C45194LWp(oYj, interfaceC50567OZc, c46334Lwu, strCopyValueOf, 0);
                                    str4 = "VERIFY_PIN_API_REQUEST_BEFORE_CHANGE_PIN";
                                    c5lbA0b.A05(c45193LWo, listenableFutureA04, str4, executorA14);
                                    break;
                                case 1:
                                    InterfaceC50567OZc interfaceC50567OZc2 = (InterfaceC50567OZc) c46326Lwm.A03;
                                    if (!strCopyValueOf.equals(interfaceC50567OZc2.BFy("STORE_NEW_PIN"))) {
                                        obj = c46326Lwm.A01;
                                        OYj oYj2 = (OYj) obj;
                                        oYj2.D7C();
                                        ltu = (LTU) oYj2;
                                        if (NOr.A02() && ltu.A0B != null) {
                                            LTU.A05(ltu, 0);
                                            break;
                                        } else {
                                            String string = AbstractC93744aC.A05(ltu).getString(2132022597);
                                            ltu.A0I.setVisibility(0);
                                            AbstractC36439HSu.A0z(ltu.getContext(), ltu.A0I, C01872._name_removed__res_0x7f18020b);
                                            ltu.A0I.setText(string);
                                            break;
                                        }
                                    } else {
                                        C46334Lwu c46334Lwu2 = (C46334Lwu) c46326Lwm.A00;
                                        Object obj3 = c46326Lwm.A02;
                                        OYj oYj3 = (OYj) c46326Lwm.A01;
                                        String strBFy = interfaceC50567OZc2.BFy("STORE_OLD_PIN");
                                        Preconditions.checkNotNull(strBFy);
                                        c46334Lwu2.A02.A05(PaymentsFlowStep.A0H, c46334Lwu2.A00, c46334Lwu2.A01);
                                        oYj3.DAR();
                                        c5lbA0b = c46334Lwu2.A08;
                                        executorA14 = c46334Lwu2.A09;
                                        NM9 nm92 = c46334Lwu2.A06;
                                        PaymentsLoggingSessionData paymentsLoggingSessionData4 = c46334Lwu2.A00;
                                        listenableFutureA04 = nm92.A04(interfaceC50567OZc2.AZG(), strBFy, strCopyValueOf, null, paymentsLoggingSessionData4 != null ? paymentsLoggingSessionData4.sessionId : null);
                                        c45193LWo = new C45192LWm(interfaceC50567OZc2, oYj3, obj3, c46334Lwu2, strCopyValueOf, 2);
                                        str4 = "UPDATE_PIN_API_REQUEST";
                                        c5lbA0b.A05(c45193LWo, listenableFutureA04, str4, executorA14);
                                        break;
                                    }
                                case 2:
                                    InterfaceC50567OZc interfaceC50567OZc3 = (InterfaceC50567OZc) c46326Lwm.A02;
                                    if (strCopyValueOf.equals(interfaceC50567OZc3.BFy("STORE_CREATED_PIN"))) {
                                        C46338Lwy c46338Lwy = (C46338Lwy) c46326Lwm.A00;
                                        Object obj4 = c46326Lwm.A01;
                                        OYj oYj4 = (OYj) c46326Lwm.A03;
                                        if (!NOr.A02() || !"DISABLED".equals(interfaceC50567OZc3.B4w())) {
                                            c46338Lwy.A04.A05(PaymentsFlowStep.A0X, c46338Lwy.A01, c46338Lwy.A02);
                                            oYj4.DAR();
                                            c5lbA0b = c46338Lwy.A07;
                                            executorA14 = c46338Lwy.A08;
                                            NM9 nm93 = c46338Lwy.A05;
                                            String strA002 = InterfaceC50567OZc.A00(interfaceC50567OZc3);
                                            PaymentsLoggingSessionData paymentsLoggingSessionData5 = c46338Lwy.A01;
                                            listenableFutureA04 = nm93.A05(strCopyValueOf, strA002, paymentsLoggingSessionData5 != null ? paymentsLoggingSessionData5.sessionId : null);
                                            c45193LWo = new C45192LWm(interfaceC50567OZc3, oYj4, obj4, c46338Lwy, strCopyValueOf, 3);
                                            str4 = "CREATED_PIN_API_REQUEST";
                                            c5lbA0b.A05(c45193LWo, listenableFutureA04, str4, executorA14);
                                            break;
                                        } else {
                                            c46338Lwy.A04.A05(PaymentsFlowStep.A0r, c46338Lwy.A01, c46338Lwy.A02);
                                            oYj4.DAR();
                                            c5lb = c46338Lwy.A07;
                                            listenableFutureA00 = NM9.A00(c46338Lwy.A05, strCopyValueOf, "ACTIVE", InterfaceC50567OZc.A00(interfaceC50567OZc3));
                                            c45194LWp = new C45192LWm(interfaceC50567OZc3, oYj4, obj4, c46338Lwy, strCopyValueOf, 4);
                                            str5 = "ENABLE_PIN_API_REQUEST";
                                            c5lb.A04(c45194LWp, listenableFutureA00, str5);
                                            break;
                                        }
                                    }
                                    obj = c46326Lwm.A03;
                                    OYj oYj22 = (OYj) obj;
                                    oYj22.D7C();
                                    ltu = (LTU) oYj22;
                                    if (NOr.A02()) {
                                        String string2 = AbstractC93744aC.A05(ltu).getString(2132022597);
                                        ltu.A0I.setVisibility(0);
                                        AbstractC36439HSu.A0z(ltu.getContext(), ltu.A0I, C01872._name_removed__res_0x7f18020b);
                                        ltu.A0I.setText(string2);
                                        break;
                                    }
                                    C0DX.A0B(i, iA05);
                                    return;
                                case 3:
                                    C46332Lws c46332Lws = (C46332Lws) c46326Lwm.A00;
                                    InterfaceC50567OZc interfaceC50567OZc4 = (InterfaceC50567OZc) c46326Lwm.A02;
                                    OYj oYj5 = (OYj) c46326Lwm.A03;
                                    c46332Lws.A02.A05(PaymentsFlowStep.A0f, c46332Lws.A00, c46332Lws.A01);
                                    oYj5.DAR();
                                    c5lbA0b = c46332Lws.A05;
                                    executorA14 = c46332Lws.A06;
                                    NM9 nm94 = c46332Lws.A03;
                                    String strA003 = InterfaceC50567OZc.A00(interfaceC50567OZc4);
                                    AbstractC93744aC.A17(nm94.A00);
                                    listenableFutureA04 = NM9.A00(nm94, strCopyValueOf, "DISABLED", strA003);
                                    c45193LWo = new C45194LWp(interfaceC50567OZc4, oYj5, c46332Lws, strCopyValueOf, 1);
                                    str4 = "DISABLE_PIN_API_REQUEST";
                                    c5lbA0b.A05(c45193LWo, listenableFutureA04, str4, executorA14);
                                    break;
                                case 4:
                                    C46329Lwp c46329Lwp = (C46329Lwp) c46326Lwm.A00;
                                    InterfaceC50567OZc interfaceC50567OZc5 = (InterfaceC50567OZc) c46326Lwm.A02;
                                    OYj oYj6 = (OYj) c46326Lwm.A03;
                                    oYj6.DAR();
                                    c46329Lwp.A02.A05(PaymentsFlowStep.A0i, c46329Lwp.A00, c46329Lwp.A01);
                                    c5lb = c46329Lwp.A04;
                                    NM9 nm95 = c46329Lwp.A03;
                                    String strA004 = InterfaceC50567OZc.A00(interfaceC50567OZc5);
                                    AbstractC93744aC.A17(nm95.A00);
                                    listenableFutureA00 = NM9.A00(nm95, strCopyValueOf, "DISABLED", strA004);
                                    c45194LWp = new C45194LWp(interfaceC50567OZc5, oYj6, c46329Lwp, strCopyValueOf, 2);
                                    str5 = "DISABLE_PIN_API_REQUEST";
                                    c5lb.A04(c45194LWp, listenableFutureA00, str5);
                                    break;
                                case 5:
                                    InterfaceC50567OZc interfaceC50567OZc6 = (InterfaceC50567OZc) c46326Lwm.A02;
                                    if (strCopyValueOf.equals(interfaceC50567OZc6.BFy("FORGOT_PIN_STORE"))) {
                                        C46336Lww c46336Lww = (C46336Lww) c46326Lwm.A00;
                                        c46336Lww.A03 = strCopyValueOf;
                                        Object obj5 = c46326Lwm.A01;
                                        OYj oYj7 = (OYj) c46326Lwm.A03;
                                        c46336Lww.A09.A05(PaymentsFlowStep.A2T, c46336Lww.A00, c46336Lww.A01);
                                        oYj7.DAR();
                                        c5lbA0b = AbstractC36439HSu.A0b(c46336Lww.A07);
                                        executorA14 = C18N.A14(c46336Lww.A08);
                                        NM9 nm96 = (NM9) c46336Lww.A06.get();
                                        String str9 = c46336Lww.A03;
                                        String str10 = c46336Lww.A02;
                                        PaymentsLoggingSessionData paymentsLoggingSessionData6 = c46336Lww.A00;
                                        listenableFutureA04 = nm96.A04(interfaceC50567OZc6.AZG(), null, str9, str10, paymentsLoggingSessionData6 != null ? paymentsLoggingSessionData6.sessionId : null);
                                        c45193LWo = new C45193LWo(0, obj5, oYj7, interfaceC50567OZc6, c46336Lww);
                                        str4 = "UPDATE_PIN_WITH_PASSWORD_API_REQUEST";
                                        c5lbA0b.A05(c45193LWo, listenableFutureA04, str4, executorA14);
                                        break;
                                    }
                                    obj = c46326Lwm.A03;
                                    OYj oYj222 = (OYj) obj;
                                    oYj222.D7C();
                                    ltu = (LTU) oYj222;
                                    if (NOr.A02()) {
                                    }
                                    C0DX.A0B(i, iA05);
                                    return;
                                case 6:
                                    InterfaceC50567OZc interfaceC50567OZc7 = (InterfaceC50567OZc) c46326Lwm.A02;
                                    if (strCopyValueOf.equals(interfaceC50567OZc7.BFy("NUX_PIN_STORE"))) {
                                        C46335Lwv c46335Lwv = (C46335Lwv) c46326Lwm.A00;
                                        Object obj6 = c46326Lwm.A01;
                                        OYj oYj8 = (OYj) c46326Lwm.A03;
                                        c46335Lwv.A09.A05(PaymentsFlowStep.A0Y, c46335Lwv.A00, c46335Lwv.A01);
                                        oYj8.DAR();
                                        c5lbA0b = AbstractC36439HSu.A0b(c46335Lwv.A07);
                                        executorA14 = C18N.A14(c46335Lwv.A08);
                                        NM9 nm97 = (NM9) c46335Lwv.A06.get();
                                        String strA005 = InterfaceC50567OZc.A00(interfaceC50567OZc7);
                                        PaymentsLoggingSessionData paymentsLoggingSessionData7 = c46335Lwv.A00;
                                        listenableFutureA04 = nm97.A05(strCopyValueOf, strA005, paymentsLoggingSessionData7 != null ? paymentsLoggingSessionData7.sessionId : null);
                                        c45193LWo = new C45192LWm(interfaceC50567OZc7, oYj8, obj6, c46335Lwv, strCopyValueOf, 5);
                                        str4 = "CREATED_PIN_API_REQUEST";
                                        c5lbA0b.A05(c45193LWo, listenableFutureA04, str4, executorA14);
                                        break;
                                    }
                                    obj = c46326Lwm.A03;
                                    OYj oYj2222 = (OYj) obj;
                                    oYj2222.D7C();
                                    ltu = (LTU) oYj2222;
                                    if (NOr.A02()) {
                                    }
                                    C0DX.A0B(i, iA05);
                                    return;
                                case 7:
                                    InterfaceC50567OZc interfaceC50567OZc8 = (InterfaceC50567OZc) c46326Lwm.A02;
                                    if (strCopyValueOf.equals(interfaceC50567OZc8.BFy("RESET_PIN_STORE"))) {
                                        C46337Lwx c46337Lwx = (C46337Lwx) c46326Lwm.A00;
                                        c46337Lwx.A04 = strCopyValueOf;
                                        Object obj7 = c46326Lwm.A01;
                                        OYj oYj9 = (OYj) c46326Lwm.A03;
                                        c46337Lwx.A09.A05(PaymentsFlowStep.A2T, c46337Lwx.A01, c46337Lwx.A02);
                                        oYj9.DAR();
                                        c5lbA0b = AbstractC36439HSu.A0b(c46337Lwx.A07);
                                        executorA14 = C18N.A14(c46337Lwx.A08);
                                        NM9 nm98 = (NM9) c46337Lwx.A06.get();
                                        String str11 = c46337Lwx.A04;
                                        String str12 = c46337Lwx.A03;
                                        PaymentsLoggingSessionData paymentsLoggingSessionData8 = c46337Lwx.A01;
                                        listenableFutureA04 = nm98.A04(interfaceC50567OZc8.AZG(), null, str11, str12, paymentsLoggingSessionData8 != null ? paymentsLoggingSessionData8.sessionId : null);
                                        c45193LWo = new C45193LWo(2, obj7, oYj9, interfaceC50567OZc8, c46337Lwx);
                                        str4 = "UPDATE_PIN_WITH_PASSWORD_API_REQUEST";
                                        c5lbA0b.A05(c45193LWo, listenableFutureA04, str4, executorA14);
                                        break;
                                    }
                                    obj = c46326Lwm.A03;
                                    OYj oYj22222 = (OYj) obj;
                                    oYj22222.D7C();
                                    ltu = (LTU) oYj22222;
                                    if (NOr.A02()) {
                                    }
                                    C0DX.A0B(i, iA05);
                                    return;
                                case 8:
                                    C46331Lwr c46331Lwr = (C46331Lwr) c46326Lwm.A00;
                                    InterfaceC50567OZc interfaceC50567OZc9 = (InterfaceC50567OZc) c46326Lwm.A02;
                                    OYj oYj10 = (OYj) c46326Lwm.A03;
                                    c46331Lwr.A02.A05(PaymentsFlowStep.A0r, c46331Lwr.A00, c46331Lwr.A01);
                                    oYj10.DAR();
                                    c5lb = c46331Lwr.A04;
                                    listenableFutureA00 = NM9.A00(c46331Lwr.A03, strCopyValueOf, "ACTIVE", InterfaceC50567OZc.A00(interfaceC50567OZc9));
                                    c45194LWp = new C45194LWp(interfaceC50567OZc9, oYj10, c46331Lwr, strCopyValueOf, 5);
                                    str5 = "ENABLE_PIN_API_REQUEST";
                                    c5lb.A04(c45194LWp, listenableFutureA00, str5);
                                    break;
                                default:
                                    C46333Lwt c46333Lwt = (C46333Lwt) c46326Lwm.A00;
                                    InterfaceC50567OZc interfaceC50567OZc10 = (InterfaceC50567OZc) c46326Lwm.A02;
                                    Object obj8 = c46326Lwm.A03;
                                    c5lbA0b = c46333Lwt.A05;
                                    executorA14 = C18N.A14(c46333Lwt.A02);
                                    NM9 nm99 = c46333Lwt.A04;
                                    String strA006 = InterfaceC50567OZc.A00(interfaceC50567OZc10);
                                    PaymentsLoggingSessionData paymentsLoggingSessionData9 = c46333Lwt.A00;
                                    listenableFutureA04 = nm99.A07(strCopyValueOf, strA006, paymentsLoggingSessionData9 != null ? paymentsLoggingSessionData9.sessionId : null);
                                    c45193LWo = new C45194LWp(interfaceC50567OZc10, obj8, c46333Lwt, strCopyValueOf, 6);
                                    str4 = "VERIFY_PIN_API_REQUEST";
                                    c5lbA0b.A05(c45193LWo, listenableFutureA04, str4, executorA14);
                                    break;
                            }
                        } else {
                            C46325Lwl c46325Lwl = (C46325Lwl) mwy;
                            int i4 = c46325Lwl.f2774$t;
                            InterfaceC50567OZc interfaceC50567OZc11 = (InterfaceC50567OZc) c46325Lwl.A01;
                            switch (i4) {
                                case 0:
                                    str3 = "STORE_NEW_PIN";
                                    break;
                                case 1:
                                    str3 = "STORE_CREATED_PIN";
                                    break;
                                case 2:
                                    str3 = "FORGOT_PIN_STORE";
                                    break;
                                case 3:
                                    str3 = "NUX_PIN_STORE";
                                    break;
                                default:
                                    str3 = "RESET_PIN_STORE";
                                    break;
                            }
                            interfaceC50567OZc11.DDe(str3, strCopyValueOf);
                            interfaceC50567OZc11.BlT();
                        }
                    }
                }
                i = -1655743989;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(986146296);
                LTU ltu3 = (LTU) this.A00;
                int i5 = ltu3.A00;
                if (i5 > 0) {
                    i5--;
                    ltu3.A00 = i5;
                }
                ltu3.A0a[Math.min(i5, 3)].setActivated(false);
                i = -7089548;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(-296259141);
                LTU.A04(null, (LTU) this.A00);
                i = 2005363906;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(1105237371);
                LTU ltu4 = (LTU) this.A00;
                NNb nNb3 = ltu4.A0D;
                PaymentPinParams paymentPinParams = ltu4.A0E;
                nNb3.A03(NNb.A00(paymentPinParams.A06), paymentPinParams.A09);
                ltu4.A0F.A00.CUm();
                i = -1817463440;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(2104188933);
                MWY mwy2 = ((LTU) this.A00).A0F;
                if (mwy2 instanceof C46326Lwm) {
                    C46326Lwm c46326Lwm2 = (C46326Lwm) mwy2;
                    switch (c46326Lwm2.f2775$t) {
                        case 0:
                        case 1:
                            C46334Lwu c46334Lwu3 = (C46334Lwu) c46326Lwm2.A00;
                            c46334Lwu3.A02.A04(PaymentsFlowStep.A0H, c46334Lwu3.A00);
                            obj2 = c46326Lwm2.A03;
                            break;
                        case 2:
                            C46338Lwy c46338Lwy2 = (C46338Lwy) c46326Lwm2.A00;
                            nNb2 = c46338Lwy2.A04;
                            paymentsLoggingSessionData2 = c46338Lwy2.A01;
                            paymentsFlowStep2 = PaymentsFlowStep.A0X;
                            nNb2.A04(paymentsFlowStep2, paymentsLoggingSessionData2);
                            obj2 = c46326Lwm2.A02;
                            break;
                        case 3:
                            C46332Lws c46332Lws2 = (C46332Lws) c46326Lwm2.A00;
                            nNb2 = c46332Lws2.A02;
                            paymentsLoggingSessionData2 = c46332Lws2.A00;
                            paymentsFlowStep2 = PaymentsFlowStep.A0f;
                            nNb2.A04(paymentsFlowStep2, paymentsLoggingSessionData2);
                            obj2 = c46326Lwm2.A02;
                            break;
                        case 4:
                            C46329Lwp c46329Lwp2 = (C46329Lwp) c46326Lwm2.A00;
                            nNb2 = c46329Lwp2.A02;
                            paymentsLoggingSessionData2 = c46329Lwp2.A00;
                            paymentsFlowStep2 = PaymentsFlowStep.A0i;
                            nNb2.A04(paymentsFlowStep2, paymentsLoggingSessionData2);
                            obj2 = c46326Lwm2.A02;
                            break;
                        case 6:
                            C46335Lwv c46335Lwv2 = (C46335Lwv) c46326Lwm2.A00;
                            nNb2 = c46335Lwv2.A09;
                            paymentsLoggingSessionData2 = c46335Lwv2.A00;
                            paymentsFlowStep2 = PaymentsFlowStep.A0Y;
                            nNb2.A04(paymentsFlowStep2, paymentsLoggingSessionData2);
                            obj2 = c46326Lwm2.A02;
                            break;
                        case 8:
                            C46331Lwr c46331Lwr2 = (C46331Lwr) c46326Lwm2.A00;
                            nNb2 = c46331Lwr2.A02;
                            paymentsLoggingSessionData2 = c46331Lwr2.A00;
                            paymentsFlowStep2 = PaymentsFlowStep.A0r;
                            nNb2.A04(paymentsFlowStep2, paymentsLoggingSessionData2);
                            obj2 = c46326Lwm2.A02;
                            break;
                        case 9:
                            C46333Lwt c46333Lwt2 = (C46333Lwt) c46326Lwm2.A00;
                            nNb2 = c46333Lwt2.A03;
                            paymentsLoggingSessionData2 = c46333Lwt2.A00;
                            paymentsFlowStep2 = PaymentsFlowStep.A2c;
                            nNb2.A04(paymentsFlowStep2, paymentsLoggingSessionData2);
                            obj2 = c46326Lwm2.A02;
                            break;
                    }
                    ((InterfaceC50567OZc) obj2).C6h();
                    i = 920128845;
                } else {
                    C46325Lwl c46325Lwl2 = (C46325Lwl) mwy2;
                    switch (c46325Lwl2.f2774$t) {
                        case 0:
                            C46334Lwu c46334Lwu4 = (C46334Lwu) c46325Lwl2.A00;
                            nNb = c46334Lwu4.A02;
                            paymentsLoggingSessionData = c46334Lwu4.A00;
                            paymentsFlowStep = PaymentsFlowStep.A0H;
                            break;
                        case 1:
                            C46338Lwy c46338Lwy3 = (C46338Lwy) c46325Lwl2.A00;
                            nNb = c46338Lwy3.A04;
                            paymentsLoggingSessionData = c46338Lwy3.A01;
                            paymentsFlowStep = PaymentsFlowStep.A0X;
                            break;
                        case 3:
                            C46335Lwv c46335Lwv3 = (C46335Lwv) c46325Lwl2.A00;
                            nNb = c46335Lwv3.A09;
                            paymentsLoggingSessionData = c46335Lwv3.A00;
                            paymentsFlowStep = PaymentsFlowStep.A0Y;
                            break;
                    }
                    nNb.A04(paymentsFlowStep, paymentsLoggingSessionData);
                    obj2 = c46325Lwl2.A01;
                    ((InterfaceC50567OZc) obj2).C6h();
                    i = 920128845;
                }
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(-1577406968);
                OU7 ou7 = ((LTB) this.A00).A00;
                if (ou7 != null) {
                    ou7.BxK();
                }
                i = 1169854378;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(398473193);
                InterfaceC50512OWe interfaceC50512OWe = ((LSy) this.A00).A01;
                if (interfaceC50512OWe != null) {
                    interfaceC50512OWe.Cbv();
                }
                i = 1555638448;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(-607394393);
                InterfaceC50512OWe interfaceC50512OWe2 = ((LSy) this.A00).A01;
                if (interfaceC50512OWe2 != null) {
                    interfaceC50512OWe2.Bt8();
                }
                i = -207175013;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(1577841526);
                LTV ltv = (LTV) this.A00;
                AbstractC1072652a.A00(ltv.A1Q());
                String strA0p2 = AbstractC22356AkH.A0p(ltv.A04);
                if (!strA0p2.isEmpty()) {
                    ltv.A01.CJI(strA0p2);
                }
                i = -565880603;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(2141689463);
                LTW ltw = (LTW) this.A00;
                AbstractC1072652a.A00(ltw.A1Q());
                ltw.A02.setVisibility(8);
                String strA0p3 = AbstractC22356AkH.A0p(ltw.A00);
                if (!strA0p3.isEmpty()) {
                    ltw.A06.CJI(strA0p3);
                }
                i = -984139881;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(-828547508);
                LTW ltw2 = (LTW) this.A00;
                ((NMB) ltw2.A0D.get()).A04(PaymentsFlowStep.A0u, ltw2.A07.A09, "payflows_click");
                Intent component = AbstractC76803hP.A03().setComponent(new ComponentName(ltw2.getContext(), ((C46966MYl) ltw2.A0B.get()).A00().intValue() != 0 ? "com.facebook.messaging.accountrecovery.MessengerAccountRecoveryActivity" : "com.facebook.account.simplerecovery.SimpleRecoveryActivity"));
                if (component != null) {
                    AbstractC10200Or.A03(ltw2.getContext(), component, null);
                }
                i = -789040530;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(1141153410);
                LTW ltw3 = (LTW) this.A00;
                ltw3.A00.requestFocus();
                AbstractC1072652a.A02(ltw3.A00);
                i = 996427999;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(-2025462391);
                LTW ltw4 = (LTW) this.A00;
                if (ltw4.A07.A06 == EnumC46577MGe.A07) {
                    LTW.A02(ltw4);
                } else {
                    Activity activityA1Q = ltw4.A1Q();
                    if (activityA1Q != null) {
                        AbstractC1072652a.A00(ltw4.A1Q());
                        activityA1Q.onBackPressed();
                    }
                }
                i = 1773490978;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(-1755576850);
                LT5 lt5 = (LT5) this.A00;
                view.setOnTouchListener(lt5.A0R);
                Handler handler = lt5.A0P;
                Message messageObtainMessage = handler.obtainMessage(9999);
                messageObtainMessage.obj = view;
                handler.sendMessageDelayed(messageObtainMessage, 100L);
                FbpayPin fbpayPin = lt5.A08;
                if (fbpayPin != null && fbpayPin.A00 != null) {
                    if (LT5.A0C(lt5)) {
                        LT5.A04(EnumC46577MGe.A07, lt5, 1007);
                    } else {
                        ((NMB) lt5.A0d.get()).A04(PaymentsFlowStep.A0H, lt5.A0A, "payflows_click");
                        lt5.A0b.get();
                        Context context2 = lt5.A00;
                        C48205Mvu c48205MvuA01 = LT5.A01(EnumC46577MGe.A01, lt5);
                        c48205MvuA01.A0B = "CHANGE_PIN_USING_OLD_PIN";
                        AbstractC10200Or.A04(AbstractC44812L6r.A08(context2, c48205MvuA01), lt5, 1008);
                    }
                    boolean zA0C = LT5.A0C(lt5);
                    PaymentsLoggingSessionData paymentsLoggingSessionData10 = lt5.A0A;
                    if (paymentsLoggingSessionData10 != null) {
                        LinkedHashMap linkedHashMapA04 = AbstractC104534v3.A04(AbstractC47315Mg3.A00(paymentsLoggingSessionData10));
                        linkedHashMapA04.put("auth_factor_type", MKW.PIN);
                        InterfaceC50570OZf.A01(zA0C ? EnumC46655MKh.RESET_PIN : EnumC46655MKh.CHANGE_PIN, linkedHashMapA04);
                    }
                }
                i = -1373167742;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                C0DX.A05(1651728198);
                ImmutableList.copyOf((Collection) ImmutableList.copyOf((Collection) ((LTF) this.A00).A0E.A00));
                throw AnonymousClass001.A0p();
            case 25:
                iA05 = C0DX.A05(366520897);
                C48045Msf c48045Msf = (C48045Msf) this.A00;
                C45145LSw c45145LSw = c48045Msf.A00;
                if (c45145LSw != null) {
                    PaymentsCountrySelectorView paymentsCountrySelectorView = c48045Msf.A01;
                    I00 i002 = c45145LSw.A01;
                    i002.A06 = new C49840O0s(c45145LSw, 1);
                    i002.A0C(paymentsCountrySelectorView);
                }
                i = -1433891455;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(-1039333425);
                LTD.A01((LTD) this.A00);
                i = 1826942156;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(-1078798793);
                C47805MoY c47805MoY = ((M2C) this.A00).A06;
                if (c47805MoY != null) {
                    C46350Lxg c46350Lxg = c47805MoY.A00;
                    AbstractC93744aC.A17(c46350Lxg.A00);
                    C6UO c6uo = c46350Lxg.A0S;
                    MZp mZpA04 = C45074LNr.A04("action_click");
                    mZpA04.A01(c46350Lxg.A04.A06 == MGg.A09 ? MLA.A0Q : MLA.A0a);
                    mZpA04.A02(ML3.LEARN_MORE);
                    mZpA04.A06(c46350Lxg.A05.A0B);
                    String strA007 = AbstractC36434HSp.A00(46);
                    mZpA04.A00.A0E("button_url", strA007);
                    mZpA04.A04(c46350Lxg.A05.A06);
                    mZpA04.A00(c46350Lxg.A05.A00());
                    mZpA04.A0B(AnonymousClass001.A1S(c46350Lxg.A05.A04));
                    c6uo.A06(mZpA04);
                    new C14550dm(new C16070gR("android.intent.action.VIEW")) { // from class: X.0dl
                        public C14540dl(AbstractC18500mL abstractC18500mL, String str13) {
                            C16070gR c16070gR = new C16070gR(str13);
                            C25070zm c25070zmA06 = C09a.A00().A06();
                            AbstractC18500mL[] abstractC18500mLArr = {AbstractC15710fm.A00(), abstractC18500mL};
                            C14390dW c14390dW = new C14390dW();
                            c14390dW.A00 = abstractC18500mLArr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            super(c25070zmA06, new C15470fK().A00(), c16070gR, c14390dW);
                        }
                    }.Bd4(c46350Lxg.A00, Uri.parse(strA007));
                }
                i = 714724129;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(-346242906);
                C47805MoY c47805MoY2 = ((M2C) this.A00).A06;
                if (c47805MoY2 != null) {
                    C46350Lxg c46350Lxg2 = c47805MoY2.A00;
                    AbstractC93744aC.A17(c46350Lxg2.A00);
                    C6UO c6uo2 = c46350Lxg2.A0S;
                    MZp mZpA042 = C45074LNr.A04("action_click");
                    mZpA042.A01(c46350Lxg2.A04.A06 == MGg.A09 ? MLA.A0Q : MLA.A0a);
                    mZpA042.A05("change_payment_method");
                    mZpA042.A02(ML3.CHANGE_PAYMENT_METHODS);
                    mZpA042.A00.A0E("sender_user_id", c46350Lxg2.A04.A0M);
                    mZpA042.A06(c46350Lxg2.A05.A0B);
                    mZpA042.A04(c46350Lxg2.A05.A06);
                    mZpA042.A00(c46350Lxg2.A05.A00());
                    mZpA042.A0B(AnonymousClass001.A1S(c46350Lxg2.A05.A04));
                    c6uo2.A06(mZpA042);
                    ND2 nd2 = c46350Lxg2.A0R;
                    Context context3 = c46350Lxg2.A00;
                    PaymentMethod paymentMethod = c46350Lxg2.A08;
                    AbstractC10200Or.A04(ND2.A00(context3, null, nd2, paymentMethod == null ? null : paymentMethod.getId(), null, false), c46350Lxg2.A01, 50);
                }
                i = -430318176;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(-1375406538);
                C45240LaU c45240LaU = (C45240LaU) this.A00;
                DeleteFbPaymentCardDialogFragment deleteFbPaymentCardDialogFragmentA06 = DeleteFbPaymentCardDialogFragment.A06(c45240LaU.A04, c45240LaU.A03, c45240LaU.A0A ? 2132021553 : 2132021554, 2132029944);
                AbstractC48678NGv abstractC48678NGv = c45240LaU.A05;
                deleteFbPaymentCardDialogFragmentA06.A01 = abstractC48678NGv;
                abstractC48678NGv.A06(deleteFbPaymentCardDialogFragmentA06);
                i = -1856862087;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(842643463);
                PaymentsPreferenceActivity paymentsPreferenceActivity = (PaymentsPreferenceActivity) this.A00;
                C45075LNs.A06(C45069LNm.A00(paymentsPreferenceActivity), "p2p_cancel_settings", "p2p_settings");
                paymentsPreferenceActivity.finish();
                i = -1375182178;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(-805509162);
                PaymentRiskVerificationActivity.A1B((PaymentRiskVerificationActivity) this.A00);
                i = -1237113182;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(1958571326);
                LSq lSq = (LSq) this.A00;
                C6UO c6uo3 = lSq.A06;
                AnonymousClass066.A00(lSq.A00);
                MZp mZpA043 = C45074LNr.A04("action_click");
                mZpA043.A01(MLA.A0Y);
                mZpA043.A00.A0E("button_url", "https://m.facebook.com/help/messenger-app/369959656515129");
                mZpA043.A02(ML3.LEARN_MORE);
                mZpA043.A08(lSq.A02);
                c6uo3.A06(mZpA043);
                AbstractC44811L6q.A0t(AbstractC93734aB.A0C().setData(Uri.parse("https://m.facebook.com/help/messenger-app/369959656515129")), lSq, lSq.A01.A03());
                i = 139018119;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(-736924710);
                LSq lSq2 = (LSq) this.A00;
                C6UO c6uo4 = lSq2.A06;
                AnonymousClass066.A00(lSq2.A00);
                MZp mZpA044 = C45074LNr.A04("confirm");
                mZpA044.A01(MLA.A0Y);
                mZpA044.A08(lSq2.A02);
                c6uo4.A06(mZpA044);
                Fragment fragment = lSq2.mParentFragment;
                AnonymousClass066.A00(fragment);
                ((LT3) fragment).A1X(null, null);
                i = 983860485;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(92273380);
                ((CardFormActivity) this.A00).onBackPressed();
                i = -632520645;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(-1241775500);
                LTH lth = (LTH) this.A00;
                ImmutableList immutableList = LTH.A0t;
                lth.A0e.A0C(lth.A0N);
                i = -1045722298;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(1019173310);
                ((LTH) this.A00).A1a();
                i = -2117849420;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(831693698);
                NwE nwE = (NwE) this.A00;
                if (nwE.A04 != null) {
                    CardFormParams cardFormParams = nwE.A02;
                    DeleteFbPaymentCardDialogFragment deleteFbPaymentCardDialogFragmentA062 = DeleteFbPaymentCardDialogFragment.A06(cardFormParams, cardFormParams.AeC().fbPaymentCard, NOo.A02() ? 2132026862 : 2132023648, 2132023649);
                    AbstractC48678NGv abstractC48678NGv2 = nwE.A04;
                    deleteFbPaymentCardDialogFragmentA062.A01 = abstractC48678NGv2;
                    abstractC48678NGv2.A06(deleteFbPaymentCardDialogFragmentA062);
                }
                i = -2073025428;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(287270230);
                ((C46375Lyt) this.A00).A03.A0C(view);
                i = 790106900;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(-1784171627);
                ((ShippingAddressActivity) this.A00).A02.A1X();
                i = -1633483439;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(-1881859094);
                ((ShippingAddressActivity) this.A00).onBackPressed();
                i = 907690519;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(364128617);
                Nxc nxc = (Nxc) this.A00;
                if (nxc.A05 != null) {
                    Preconditions.checkNotNull(nxc.A03.mailingAddress);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("extra_mutation", "delete_mutation");
                    bundleA0G.putString("shipping_address_id", ((SimpleMailingAddress) nxc.A03.mailingAddress).mId);
                    nxc.A05.A05(new C47959MrA(bundleA0G, C0RG.A0C));
                }
                i = 1124072786;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(-314404347);
                C48205Mvu c48205Mvu = new C48205Mvu(EnumC46577MGe.A08);
                C49755Nxi c49755Nxi = (C49755Nxi) this.A00;
                c48205Mvu.A09 = c49755Nxi.A0E;
                Bundle bundleA0G2 = C18N.A0G();
                String str13 = c49755Nxi.A0G.A01;
                C06D.A02(str13);
                C06D.A02(str13);
                bundleA0G2.putString("CREDENTIAL_ID", str13);
                bundleA0G2.putString("AUTH_PURPOSE", "SECURITY_ALL");
                String str14 = c49755Nxi.A0G.A02;
                C06D.A02(str14);
                C06D.A02(str14);
                bundleA0G2.putString("PAYPAL_LOGIN_URL", str14);
                bundleA0G2.putString("PAYMENT_TYPE", c49755Nxi.A0F.mValue);
                AbstractC47407Mhc.A00(bundleA0G2);
                c48205Mvu.A0C = "PAYPAL_ACCESS_TOKEN";
                c48205Mvu.A03 = bundleA0G2;
                PaymentPinParams paymentPinParams2 = new PaymentPinParams(c48205Mvu);
                c49755Nxi.A08.get();
                c49755Nxi.A0I.A04(PaymentPinV2Activity.A1A(c49755Nxi.A00, paymentPinParams2), 2000);
                i = 1575818317;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(-541776084);
                C46372Lyi c46372Lyi = (C46372Lyi) this.A00;
                c46372Lyi.A00 = Math.max(c46372Lyi.A00 - 1, c46372Lyi.A02);
                C46372Lyi.A00(c46372Lyi);
                i = 700922265;
                C0DX.A0B(i, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(1068009872);
                C46372Lyi c46372Lyi2 = (C46372Lyi) this.A00;
                c46372Lyi2.A00 = Math.min(c46372Lyi2.A00 + 1, c46372Lyi2.A01);
                C46372Lyi.A00(c46372Lyi2);
                i = -547439654;
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(-1033514950);
                ((PaymentsTitleBarViewStub) this.A00).A05.onBackPressed();
                i = 1534839678;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(1231650249);
                ((PaymentsTitleBarViewStub) this.A00).A05.onBackPressed();
                i = 1899548330;
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(284982445);
                LT0.A02((LT0) this.A00);
                i = 2011703705;
                C0DX.A0B(i, iA05);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(-1929512119);
                LT0 lt0 = (LT0) this.A00;
                NM5 nm5 = lt0.A04;
                if (nm5 != null) {
                    nm5.A06(null);
                    if (AbstractC33474FqD.A00(nm5.A0B.dismissAction)) {
                        lt0.A1X();
                    }
                }
                i = -380325834;
                C0DX.A0B(i, iA05);
                return;
            case 49:
                iA05 = C0DX.A05(1294151537);
                LT0.A02((LT0) this.A00);
                i = -1933773516;
                C0DX.A0B(i, iA05);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(-175181974);
                LT0.A03((LT0) this.A00);
                i = 869336430;
                C0DX.A0B(i, iA05);
                return;
            case 51:
                iA05 = C0DX.A05(16560916);
                LT0 lt02 = (LT0) this.A00;
                NM5 nm52 = lt02.A04;
                if (nm52 != null) {
                    nm52.A06(null);
                    if (AbstractC33474FqD.A00(nm52.A0B.dismissAction)) {
                        lt02.A1X();
                    }
                }
                i = 1270303233;
                C0DX.A0B(i, iA05);
                return;
            case 52:
                iA05 = C0DX.A05(-341735567);
                LT8 lt8 = (LT8) this.A00;
                NP2 np2 = lt8.A08;
                if (np2 != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("retry_button_on_loading_screen", "false");
                    np2.A0C(EnumC46668MKu.A0k, mapA0w);
                }
                lt8.A1Y();
                i = 1064282948;
                C0DX.A0B(i, iA05);
                return;
            case 53:
                iA05 = C0DX.A05(20866635);
                C48738NPt c48738NPt = (C48738NPt) this.A00;
                C48738NPt.A08(c48738NPt);
                C48287Mye c48287Mye = c48738NPt.A07;
                if (c48287Mye != null) {
                    c48287Mye.A00();
                }
                i = -378850871;
                C0DX.A0B(i, iA05);
                return;
            case 54:
                iA05 = C0DX.A05(1909665400);
                OX2 ox2 = ((C45007LJn) this.A00).A00;
                if (ox2 != null) {
                    ox2.onDismiss();
                }
                i = -1056320694;
                C0DX.A0B(i, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(1956501309);
                OX2 ox22 = ((C45007LJn) this.A00).A00;
                if (ox22 != null) {
                    ox22.BnF();
                }
                i = 1508886132;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                QuicksilverSandboxConsentBottomSheetActivity.A1F(EnumC46648MKa.PLAY_BUTTON, (QuicksilverSandboxConsentBottomSheetActivity) this.A00, "click");
                return;
            case 57:
                iA05 = C0DX.A05(-1245394175);
                NFY.A01(EnumC46648MKa.PLAY_BUTTON, (NFY) this.A00, "click");
                i = -378300543;
                C0DX.A0B(i, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(-1616571831);
                QuicksilverWebviewService quicksilverWebviewService = (QuicksilverWebviewService) this.A00;
                ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0J("webview_service_start_fail", "User clicked back in error view");
                quicksilverWebviewService.stopSelf();
                N6M.A01("Exception when trying to close overlay error activity", QuicksilverWebviewService.A00(quicksilverWebviewService).A03);
                i = -1443841979;
                C0DX.A0B(i, iA05);
                return;
            case 59:
                iA05 = C0DX.A05(-991474290);
                FIDOPreferenceActivity fIDOPreferenceActivity = (FIDOPreferenceActivity) this.A00;
                C47981MrW c47981MrW = fIDOPreferenceActivity.A04;
                FbUserSession fbUserSession2 = fIDOPreferenceActivity.A03;
                AnonymousClass066.A00(fbUserSession2);
                C1E6.A0E(new O54(8, fIDOPreferenceActivity.A00, fbUserSession2, fIDOPreferenceActivity.A05, c47981MrW), C1O9.A02(fbUserSession2).A03(C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45826Lko.class, null, "FIDOPAGetRegistrationOptions", null, "fbandroid", null, -1628302580, 0, 3054339495L, 3054339495L, false, true))), c47981MrW.A01);
                i = -1740394116;
                C0DX.A0B(i, iA05);
                return;
            case 60:
                iA05 = C0DX.A05(520004706);
                FIDOPreferenceActivity fIDOPreferenceActivity2 = (FIDOPreferenceActivity) this.A00;
                C47981MrW c47981MrW2 = fIDOPreferenceActivity2.A04;
                FbUserSession fbUserSession3 = fIDOPreferenceActivity2.A03;
                AnonymousClass066.A00(fbUserSession3);
                C1E6.A0E(new O54(9, fIDOPreferenceActivity2.A00, fbUserSession3, fIDOPreferenceActivity2.A05, c47981MrW2), C1O9.A02(fbUserSession3).A03(C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45820Lki.class, null, "FIDOPAGetAuthenticationOptions", null, "fbandroid", null, 2038569619, 0, 2241894900L, 2241894900L, false, true))), c47981MrW2.A01);
                i = -1729355815;
                C0DX.A0B(i, iA05);
                return;
            case 61:
                iA05 = C0DX.A05(-432552801);
                StickerStoreFragment.A09((StickerStoreFragment) this.A00, false);
                i = 1331826871;
                C0DX.A0B(i, iA05);
                return;
            case 62:
                iA05 = C0DX.A05(-1896940780);
                StickerStoreFragment.A08((StickerStoreFragment) this.A00, false);
                i = -1322636903;
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA05 = C0DX.A05(-545641957);
                StickerStoreFragment.A0A((StickerStoreFragment) this.A00, false);
                i = 636669587;
                C0DX.A0B(i, iA05);
                return;
            case 64:
                iA05 = C0DX.A05(-971201837);
                LTZ ltz = (LTZ) this.A00;
                CallerContext callerContext2 = LTZ.A0N;
                FbUserSession fbUserSession4 = ltz.A02;
                AnonymousClass066.A00(fbUserSession4);
                LTZ.A01(fbUserSession4, ltz);
                i = -1345612273;
                C0DX.A0B(i, iA05);
                return;
            case 65:
                iA05 = C0DX.A05(1304452408);
                ((EditTextPreference) this.A00).getEditText().setText("");
                i = -1084011187;
                C0DX.A0B(i, iA05);
                return;
            case 66:
                iA05 = C0DX.A05(31122102);
                ZeroUrlDebugActivity zeroUrlDebugActivity = (ZeroUrlDebugActivity) this.A00;
                C0M4 c0m4 = zeroUrlDebugActivity.A00;
                Preconditions.checkNotNull(c0m4);
                C18N.A1I(C18P.A0V(c0m4), C61382qP.A02, false);
                zeroUrlDebugActivity.finish();
                AbstractC22355AkG.A1V((C133746Pz) ECG.A0t(zeroUrlDebugActivity.A01), "Http Log is disabled");
                i = 424480728;
                C0DX.A0B(i, iA05);
                return;
            case 67:
                iA05 = C0DX.A05(2083108152);
                ZeroUrlDebugActivity zeroUrlDebugActivity2 = (ZeroUrlDebugActivity) this.A00;
                C0M4 c0m42 = zeroUrlDebugActivity2.A00;
                Preconditions.checkNotNull(c0m42);
                AbstractC22359AkK.A1Q(C18P.A0V(c0m42), C61382qP.A02);
                zeroUrlDebugActivity2.finish();
                AbstractC22355AkG.A1V((C133746Pz) ECG.A0t(zeroUrlDebugActivity2.A01), "Http Log is enabled, re-open log page to see it");
                i = 1673583711;
                C0DX.A0B(i, iA05);
                return;
            case 68:
                iA05 = C0DX.A05(-1781682662);
                C47858MpT c47858MpT = ((M2R) this.A00).A01;
                if (c47858MpT != null) {
                    c47858MpT.A00.finish();
                }
                i = -559144129;
                C0DX.A0B(i, iA05);
                return;
            case 69:
                iA05 = C0DX.A05(599433621);
                AbstractC22352AkD.A1R(this.A00);
                i = 1158666028;
                C0DX.A0B(i, iA05);
                return;
            case 70:
                iA05 = C0DX.A05(-1530201389);
                AbstractC22352AkD.A1R(this.A00);
                i = -1579024976;
                C0DX.A0B(i, iA05);
                return;
            case 71:
                iA05 = C0DX.A05(126845835);
                O1H o1h = C95914eP.A08().A02;
                LLJ llj = (LLJ) this.A00;
                LoggingContext loggingContext = llj.A05;
                if (loggingContext != null) {
                    PaypalConsentLaunchParams paypalConsentLaunchParams = llj.A06;
                    if (paypalConsentLaunchParams != null) {
                        o1h.A01(loggingContext, "cancel", Long.parseLong(paypalConsentLaunchParams.A05));
                        llj.A09.setValue(NPO.A03(null, new OKF()));
                        Fragment fragment2 = llj.mParentFragment;
                        C24750yX.A0K(fragment2, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
                        ((C09Z) fragment2).A0z();
                        i = -1493712618;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str6 = "launchParams";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                str6 = "loggingContext";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 72:
                iA05 = C0DX.A05(-1719371556);
                O1H o1h2 = C95914eP.A08().A02;
                LLJ llj2 = (LLJ) this.A00;
                LoggingContext loggingContext2 = llj2.A05;
                if (loggingContext2 != null) {
                    PaypalConsentLaunchParams paypalConsentLaunchParams2 = llj2.A06;
                    if (paypalConsentLaunchParams2 != null) {
                        o1h2.A01(loggingContext2, "confirm_conversion", Long.parseLong(paypalConsentLaunchParams2.A05));
                        LLJ.A02(llj2, true);
                        O1H o1h3 = C95914eP.A08().A02;
                        LoggingContext loggingContext3 = llj2.A05;
                        if (loggingContext3 == null) {
                            str = "loggingContext";
                        } else {
                            PaypalConsentLaunchParams paypalConsentLaunchParams3 = llj2.A06;
                            str = "launchParams";
                            if (paypalConsentLaunchParams3 != null) {
                                O1H.A00(ECF.A0I(C18O.A0A(o1h3.A00, "client_submit_ecppaypalconversion_init"), 39), loggingContext3, new C29714Dx7(8, Long.parseLong(paypalConsentLaunchParams3.A05), null, loggingContext3));
                                Object obj9 = C95914eP.A08().A08.get();
                                C24750yX.A0C(obj9);
                                MN0 mn0 = (MN0) obj9;
                                EZI ezi = new EZI(94);
                                ezi.A0A("client_mutation_id", String.valueOf(AbstractC47521Mjj.A00.getAndIncrement()));
                                PaypalConsentLaunchParams paypalConsentLaunchParams4 = llj2.A06;
                                if (paypalConsentLaunchParams4 != null) {
                                    ezi.A0A("logging_id", paypalConsentLaunchParams4.A09);
                                    PaypalConsentLaunchParams paypalConsentLaunchParams5 = llj2.A06;
                                    if (paypalConsentLaunchParams5 != null) {
                                        ezi.A0A("product_id", paypalConsentLaunchParams5.A07);
                                        AbstractC44813L6s.A11(ezi, "ECP");
                                        PaypalConsentLaunchParams paypalConsentLaunchParams6 = llj2.A06;
                                        if (paypalConsentLaunchParams6 != null) {
                                            ezi.A0A("paypal_ba_id", paypalConsentLaunchParams6.A05);
                                            M7H m7h = new M7H(C48863NcK.A00, new C48858NcF(ezi, mn0), C95914eP.A0D());
                                            NKp.A03(m7h);
                                            C45036LLe c45036LLe = m7h.A03;
                                            C24750yX.A0C(c45036LLe);
                                            c45036LLe.observe(llj2, new C48897Nct((LiveData) c45036LLe, (Observer) LBf.A00(llj2, 20), 19));
                                            i = -1736859487;
                                            C0DX.A0B(i, iA05);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str6 = "launchParams";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                str6 = "loggingContext";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 73:
                iA05 = C0DX.A05(1960056731);
                LLM llm = (LLM) this.A00;
                if (llm.A01.A03()) {
                    LLM.A03(llm, "fbpay_verify_paypal_confirm");
                    LLM.A02(llm);
                } else {
                    LLM.A03(llm, "fbpay_verify_cvv_confirm");
                    LLr lLr = llm.A01;
                    if (!TextUtils.isEmpty(lLr.A09) && lLr.A09.length() == lLr.A01()) {
                        LLr.A00(lLr);
                    }
                }
                i = -174897651;
                C0DX.A0B(i, iA05);
                return;
            case 74:
                iA05 = C0DX.A05(1891616165);
                LLM llm2 = (LLM) this.A00;
                LLM.A03(llm2, llm2.A01.A03() ? "fbpay_verify_paypal_cancel" : "fbpay_verify_cvv_cancel");
                N6Y.A00(llm2.A00.A03);
                OKH okh = new OKH();
                LifecycleOwner lifecycleOwner = llm2.mParentFragment;
                if (lifecycleOwner instanceof OV6) {
                    ((OV6) lifecycleOwner).AUg(null, null, okh);
                }
                i = -278674106;
                C0DX.A0B(i, iA05);
                return;
            case 75:
                iA05 = C0DX.A05(1638572518);
                LLI lli = (LLI) this.A00;
                if (lli.A01.A05()) {
                    LLI.A01(lli, "fbpay_verify_pin_cancel");
                }
                C46910MVx c46910MVx = lli.A00;
                C06D.A02(c46910MVx);
                N6Y.A00(c46910MVx.A02);
                OKH okh2 = new OKH();
                LifecycleOwner lifecycleOwner2 = lli.mParentFragment;
                if (lifecycleOwner2 instanceof OV6) {
                    ((OV6) lifecycleOwner2).AUg(null, null, okh2);
                }
                i = 168356543;
                C0DX.A0B(i, iA05);
                return;
            case 76:
                iA05 = C0DX.A05(280097465);
                LLI lli2 = (LLI) this.A00;
                LLI.A01(lli2, "forget_pin_click");
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putBoolean("AUTH_FLOW_UTIL_PIN_FORGOT", true);
                LifecycleOwner lifecycleOwner3 = lli2.mParentFragment;
                if (lifecycleOwner3 instanceof InterfaceC50543OXt) {
                    ((InterfaceC50543OXt) lifecycleOwner3).C6M(bundleA0G3, null);
                }
                i = 1431720491;
                C0DX.A0B(i, iA05);
                return;
            case 77:
                iA05 = C0DX.A05(1324301348);
                ((LLI) this.A00).A01.A01();
                i = 1578492537;
                C0DX.A0B(i, iA05);
                return;
            case 78:
                iA05 = C0DX.A05(1557114132);
                LLI lli3 = (LLI) this.A00;
                LLI.A01(lli3, "forget_fb_password_click");
                C7S5 c7s5 = lli3.A01.A07.A00;
                Intent component2 = AbstractC76803hP.A03().setComponent(new ComponentName(c7s5.A00, ((C46966MYl) c7s5.A03.get()).A00().intValue() != 0 ? "com.facebook.messaging.accountrecovery.MessengerAccountRecoveryActivity" : "com.facebook.account.simplerecovery.SimpleRecoveryActivity"));
                if (component2 != null) {
                    C18O.A0M().A0B(lli3.requireActivity(), component2);
                }
                i = 2049376127;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(742645343);
                LLE lle = (LLE) this.A00;
                C45047LLp c45047LLp = lle.A01;
                Bundle bundleRequireArguments = lle.requireArguments();
                LiveData liveData = c45047LLp.A01;
                if (liveData.getValue() != null && ((NPO) liveData.getValue()).A01 != null) {
                    LinkedHashMap linkedHashMapA042 = AbstractC104534v3.A04(NHS.A00(bundleRequireArguments));
                    linkedHashMapA042.put("auth_factor_type", MKW.PIN);
                    InterfaceC50570OZf.A01("LOCKED".equalsIgnoreCase(((MPZ) ((NPO) liveData.getValue()).A01).A00) ? EnumC46655MKh.RESET_PIN : EnumC46655MKh.CHANGE_PIN, linkedHashMapA042);
                }
                NPO npo = (NPO) c45047LLp.A01.getValue();
                if (NPO.A07(npo)) {
                    MPX mpxA00 = N6W.A00(NHS.A00(c45047LLp.A00), C45047LLp.A00(c45047LLp));
                    C06D.A02(npo);
                    Object obj10 = npo.A01;
                    C06D.A02(obj10);
                    String str15 = "LOCKED".equalsIgnoreCase(((MPZ) obj10).A00) ? "LOCKED_PIN_RECOVER_WITH_PASSWORD_HUB" : "CHANGE_PIN_USING_OLD_PIN";
                    Bundle bundle = mpxA00.A00;
                    AbstractC48731NOc.A03(str15, bundle);
                    AbstractC44812L6r.A1I(bundle, "RESET_FBPAY_PIN");
                    ND8.A00(c45047LLp.A04, mpxA00);
                }
                C95914eP.A09().A04.Beu("fbpay_change_pin_click", NHS.A02(lle.requireArguments()));
                i = 313135202;
                C0DX.A0B(i, iA05);
                return;
        }
    }
}
