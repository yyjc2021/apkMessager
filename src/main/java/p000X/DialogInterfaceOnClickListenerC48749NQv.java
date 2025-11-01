package p000X;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.JsResult;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.login.p006ui.AuthFragmentBase;
import com.facebook.auth.login.p006ui.PasswordCredentialsFragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bugreporter.activity.chooser.ChooserFragment;
import com.facebook.bugreporter.activity.chooser.ChooserOption;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.FbAvatarEditorBaseActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSplash;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;
import com.facebook.messaging.business.informationidentify.p031ui.PIICancelFormConfirmationDialogFragment;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.messaging.professionalservices.booking.calendar.CalendarExportUpsellActivity;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.zombification.PhoneReconfirmationLoginFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationReactivatingAccountFragment;
import com.facebook.p116ui.search.SearchEditText;
import com.facebook.payments.auth.fingerprint.FingerprintNuxDialogFragment;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.p2p.general.input.DeclinePayDialogFragment;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import com.google.common.base.Preconditions;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.NQv */
/* loaded from: classes9.dex */
public final class DialogInterfaceOnClickListenerC48749NQv implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2805$t;
    public final Object A00;

    public DialogInterfaceOnClickListenerC48749NQv(Object obj, int i) {
        this.f2805$t = i;
        this.A00 = obj;
    }

    public static DialogC37024HhJ A00(C41804Jnv c41804Jnv, Object obj, int i, int i2) {
        c41804Jnv.A04(new DialogInterfaceOnClickListenerC48749NQv(obj, i), i2);
        return c41804Jnv.A00();
    }

    public static DialogInterfaceOnClickListenerC48749NQv A01(Object obj, int i) {
        return new DialogInterfaceOnClickListenerC48749NQv(obj, i);
    }

    public static void A02(HT8 ht8, Object obj, int i, int i2) {
        ht8.A0D(new DialogInterfaceOnClickListenerC48749NQv(obj, i), i2);
    }

    public static void A03(C41804Jnv c41804Jnv, Object obj, int i, int i2) {
        c41804Jnv.A05(new DialogInterfaceOnClickListenerC48749NQv(obj, i), i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:316:0x01f1  */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        EnumC46585MGs enumC46585MGs;
        AbstractC44967LEr abstractC44967LEr;
        Object obj;
        CalendarExportUpsellActivity calendarExportUpsellActivity;
        int i2;
        Intent intentA09;
        FragmentActivity fragmentActivityA01;
        LTY lty;
        String str;
        NMB nmb;
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        PaymentsFlowStep paymentsFlowStep;
        ComponentActivity componentActivity;
        switch (this.f2805$t) {
            case 0:
                AuthFragmentBase authFragmentBase = (AuthFragmentBase) this.A00;
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                authFragmentBase.A1b();
                throw C0RU.createAndThrow();
            case 1:
                PasswordCredentialsFragment passwordCredentialsFragment = (PasswordCredentialsFragment) this.A00;
                PasswordCredentials passwordCredentials = passwordCredentialsFragment.A01;
                if (passwordCredentials != null) {
                    String str2 = passwordCredentials.A02;
                    Intent intent = (Intent) AbstractC272018e.A05(101242);
                    if (intent == null) {
                        AbstractC44811L6q.A0t((Intent) AbstractC272018e.A05(101243), passwordCredentialsFragment, AbstractC36435HSq.A10(((AuthFragmentBase) passwordCredentialsFragment).A01).A02());
                    } else {
                        if (!AbstractC29281Ij.A0A(str2)) {
                            intent.putExtra("account_user_id", str2);
                        }
                        AbstractC44812L6r.A0o(passwordCredentialsFragment.A0B).A0D(intent, passwordCredentialsFragment, 1);
                    }
                }
                dialogInterface.cancel();
                return;
            case 2:
                dialogInterface.cancel();
                return;
            case 3:
                LLK llk = (LLK) this.A00;
                if (dialogInterface instanceof AlertDialog) {
                    ((Dialog) dialogInterface).setOnDismissListener(null);
                }
                if (llk.A0S != null) {
                    llk.A0T(MJR.A1P, C0RG.A00);
                    return;
                }
                return;
            case 4:
                ((AbstractC48413N3w) this.A00).A05();
                return;
            case 5:
                LLB llb = (LLB) this.A00;
                LLK llk2 = llb.A00;
                if (llk2 != null && llb.isResumed()) {
                    LVK lvkBKL = llk2.BKL();
                    if (lvkBKL != null) {
                        Intent intent2 = llk2.getIntent();
                        boolean booleanExtra = intent2 != null ? intent2.getBooleanExtra("BrowserLiteIntent.InstagramExtras.EXTRA_SSL_ERROR_DIALOG_GO_BACK_FIX_ENABLED", false) : false;
                        if (llk2.A1Q.size() == 1) {
                            if (lvkBKL.A06().historyEntryList.size() != 0) {
                                if (!booleanExtra) {
                                    return;
                                }
                                String str3 = llk2.A0l;
                                C24750yX.A0C(str3);
                                if (!C24750yX.A0W("https://l.instagram.com", 1, str3) || lvkBKL.A06().historyEntryList.size() != 1) {
                                    return;
                                }
                            }
                            llk2.AGK(2, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                dialogInterface.cancel();
                return;
            case 6:
                ChooserFragment chooserFragment = (ChooserFragment) this.A00;
                Activity activityA1J = chooserFragment.A1J();
                if (activityA1J != null) {
                    ChooserOption chooserOption = (ChooserOption) chooserFragment.A02.A00.get(i);
                    NNL nnl = chooserFragment.A03;
                    EnumC46610MHs enumC46610MHs = chooserOption.A03;
                    if (enumC46610MHs == null) {
                        enumC46610MHs = EnumC46610MHs.A0N;
                    }
                    nnl.A03(enumC46610MHs);
                    Boolean boolA0g = C18N.A0g();
                    chooserFragment.A04 = boolA0g;
                    String str4 = chooserOption.A04;
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (ChooserOption.A06.equals(str4)) {
                        chooserFragment.A06 = boolA0g;
                        chooserFragment.A05 = AnonymousClass001.A0K();
                    } else {
                        if (ChooserOption.A07.equals(str4)) {
                            intentA09 = chooserFragment.A00;
                        } else {
                            intentA09 = AbstractC44812L6r.A09(str4);
                            if (chooserOption.A05) {
                                AbstractC10200Or.A01(activityA1J, intentA09);
                            }
                        }
                        AbstractC10200Or.A08(activityA1J, intentA09);
                    }
                    chooserFragment.A10();
                    return;
                }
                return;
            case 7:
                Context context = C48674NGj.A00((C48674NGj) C273418w.A0D(((C47913MqO) this.A00).A01.A08)).A00;
                C24750yX.A0K(context, "null cannot be cast to non-null type com.facebook.fbavatar.FbAvatarEditorBaseActivity");
                ((FbAvatarEditorBaseActivity) context).A3G();
                return;
            case 8:
                C47913MqO c47913MqO = (C47913MqO) this.A00;
                C49311Nlq.A00(c47913MqO.A00, c47913MqO.A01);
                return;
            case 9:
            case 10:
            case 13:
            case 27:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 55:
            case 57:
            case 58:
            case 61:
            default:
                dialogInterface.dismiss();
                return;
            case 11:
                AbstractC44967LEr abstractC44967LEr2 = (AbstractC44967LEr) this.A00;
                enumC46585MGs = EnumC46585MGs.A0F;
                abstractC44967LEr = abstractC44967LEr2;
                abstractC44967LEr.A1b(enumC46585MGs);
                return;
            case 12:
                C46178Lso c46178Lso = (C46178Lso) this.A00;
                if (!(!((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02).A0A.isEmpty())) {
                    C46178Lso.A06(c46178Lso);
                    if (c46178Lso.A0N.get()) {
                        enumC46585MGs = EnumC46585MGs.A02;
                        abstractC44967LEr = c46178Lso;
                    } else {
                        enumC46585MGs = EnumC46585MGs.A07;
                        abstractC44967LEr = c46178Lso;
                    }
                } else if (((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02).A0A.size() == 1) {
                    enumC46585MGs = EnumC46585MGs.A0A;
                    abstractC44967LEr = c46178Lso;
                } else {
                    enumC46585MGs = EnumC46585MGs.A08;
                    abstractC44967LEr = c46178Lso;
                }
                abstractC44967LEr.A1b(enumC46585MGs);
                return;
            case 14:
                dialogInterface.dismiss();
                obj = this.A00;
                ((DialogInterface.OnClickListener) obj).onClick(dialogInterface, i);
                return;
            case 15:
                LTO lto = (LTO) ((C45220La4) this.A00).A00;
                SplitFieldCodeInputView splitFieldCodeInputView = lto.A06;
                Preconditions.checkNotNull(splitFieldCodeInputView);
                splitFieldCodeInputView.A02();
                lto.A06.requestFocus();
                return;
            case 16:
                LTR ltr = (LTR) this.A00;
                if (ltr.A1V()) {
                    ltr.A07.A04();
                    SearchEditText.A01(ltr.A07, false);
                    AbstractC44813L6s.A13(ltr, 8, 0);
                    return;
                }
                return;
            case 17:
                LTP ltp = (LTP) this.A00;
                ltp.A02.setText("");
                LTP.A03(ltp, false);
                return;
            case 18:
                C47752Mnb c47752Mnb = ((PIICancelFormConfirmationDialogFragment) this.A00).A00;
                if (c47752Mnb != null) {
                    PIIActivity pIIActivity = c47752Mnb.A00;
                    PIIActivity.A1D(pIIActivity, C0RG.A0C);
                    componentActivity = pIIActivity;
                    componentActivity.finish();
                    return;
                }
                return;
            case 19:
            case 54:
                ((C09Z) this.A00).A0z();
                return;
            case 20:
            case 21:
                dialogInterface.dismiss();
                ((OTt) this.A00).CWA();
                return;
            case 22:
            case 65:
                ((JsResult) this.A00).confirm();
                return;
            case 23:
            case 66:
                ((JsResult) this.A00).cancel();
                return;
            case 24:
                Intent intentA08 = AnonymousClass001.A08(ECE.A00(430));
                ComponentActivity componentActivity2 = (FbFragmentActivity) this.A00;
                AbstractC10200Or.A0B(componentActivity2, intentA08);
                componentActivity = componentActivity2;
                componentActivity.finish();
                return;
            case 25:
                dialogInterface.dismiss();
                componentActivity = (FbFragmentActivity) this.A00;
                componentActivity.finish();
                return;
            case 26:
                NeueNuxContactImportFragment neueNuxContactImportFragment = (NeueNuxContactImportFragment) this.A00;
                RequestPermissionsConfig requestPermissionsConfig = NeueNuxContactImportFragment.A0N;
                N3U n3u = neueNuxContactImportFragment.A05;
                AbstractC44811L6q.A11(neueNuxContactImportFragment, n3u);
                N3U.A00(n3u, "contact_import_not_now", RegularImmutableMap.A03);
                ((NuxFragment) neueNuxContactImportFragment).A02.A04("contact_import", "contact_importer_not_now_clicked");
                NeueNuxContactImportFragment.A01(neueNuxContactImportFragment);
                return;
            case 28:
                calendarExportUpsellActivity = (CalendarExportUpsellActivity) this.A00;
                i2 = 7;
                if (AbstractC44810L6p.A1U(calendarExportUpsellActivity.A07)) {
                    i2 = 5;
                }
                CalendarExportUpsellActivity.A1D(calendarExportUpsellActivity, i2);
                return;
            case 29:
                CalendarExportUpsellActivity.A1B((CalendarExportUpsellActivity) this.A00);
                return;
            case 30:
                calendarExportUpsellActivity = (CalendarExportUpsellActivity) this.A00;
                i2 = 7;
                CalendarExportUpsellActivity.A1D(calendarExportUpsellActivity, i2);
                return;
            case 31:
                CalendarExportUpsellActivity.A1A((CalendarExportUpsellActivity) this.A00);
                return;
            case 32:
                dialogInterface.dismiss();
                AbstractC22352AkD.A1R(this.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 34:
                PhoneReconfirmationLoginFragment.A01((PhoneReconfirmationLoginFragment) this.A00);
                dialogInterface.cancel();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                PhoneReconfirmationReactivatingAccountFragment.A02((PhoneReconfirmationReactivatingAccountFragment) this.A00);
                dialogInterface.cancel();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C46318Lwe.A00((C46318Lwe) this.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C46318Lwe c46318Lwe = (C46318Lwe) this.A00;
                LSh lSh = ((NFz) c46318Lwe).A01;
                if (lSh == null || lSh.getActivity() == null) {
                    return;
                }
                ((C49808Nzl) C273418w.A0D(c46318Lwe.A01)).A00(NFz.A01(c46318Lwe), ((NFz) c46318Lwe).A00.A0B);
                fragmentActivityA01 = NFz.A01(c46318Lwe);
                fragmentActivityA01.finish();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 69:
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                FingerprintNuxDialogFragment fingerprintNuxDialogFragment = (FingerprintNuxDialogFragment) this.A00;
                Intent intentA082 = AbstractC44812L6r.A08(fingerprintNuxDialogFragment.getContext(), new C48205Mvu(fingerprintNuxDialogFragment.A06 ? EnumC46577MGe.A08 : EnumC46577MGe.A02));
                Dialog dialog = fingerprintNuxDialogFragment.mDialog;
                if (dialog != null) {
                    dialog.hide();
                    fingerprintNuxDialogFragment.A05 = true;
                }
                AbstractC44812L6r.A0o(fingerprintNuxDialogFragment.A09).A0D(intentA082, fingerprintNuxDialogFragment, 1);
                return;
            case 44:
                C46866MTq c46866MTq = (C46866MTq) this.A00;
                Context context2 = c46866MTq.A00;
                AbstractC44812L6r.A0o(c46866MTq.A01).A0B(context2, AbstractC44812L6r.A08(context2, new C48205Mvu(EnumC46577MGe.A02)));
                return;
            case 45:
                LTW ltw = (LTW) this.A00;
                AbstractC1072652a.A00(ltw.A1Q());
                ((NMB) ltw.A0D.get()).A04(PaymentsFlowStep.A1H, ltw.A07.A09, "payflows_click");
                Fragment fragment = ltw.mParentFragment;
                if (!(fragment instanceof LTY) || (lty = (LTY) fragment) == null) {
                    return;
                }
                LTY.A04(lty);
                return;
            case 46:
                LT5.A0A((LT5) this.A00, 1004);
                return;
            case 47:
                LT5.A08((LT5) this.A00);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                LT5 lt5 = (LT5) this.A00;
                if (LT5.A0C(lt5)) {
                    LT5.A04(EnumC46577MGe.A04, lt5, 1003);
                    return;
                }
                lt5.A0b.get();
                Context context3 = lt5.A00;
                C48205Mvu c48205MvuA01 = LT5.A01(EnumC46577MGe.A03, lt5);
                c48205MvuA01.A0D = null;
                c48205MvuA01.A0B = "VERIFY_PIN_TO_DISABLE_PIN_HUB";
                AbstractC10200Or.A04(AbstractC44812L6r.A08(context3, c48205MvuA01), lt5, 1003);
                return;
            case 49:
                ((LT5) this.A00).A1Y();
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                dialogInterface.dismiss();
                obj = ((C48886Nci) this.A00).A03;
                ((DialogInterface.OnClickListener) obj).onClick(dialogInterface, i);
                return;
            case 51:
                dialogInterface.dismiss();
                obj = ((C48886Nci) this.A00).A02;
                ((DialogInterface.OnClickListener) obj).onClick(dialogInterface, i);
                return;
            case 52:
                ((NvO) this.A00).A00(dialogInterface);
                return;
            case 53:
                DeclinePayDialogFragment declinePayDialogFragment = (DeclinePayDialogFragment) this.A00;
                C45075LNs.A06(C45062LNf.A00(AbstractC44810L6p.A09(declinePayDialogFragment.A03)), "p2p_decline_payment_confirm", "p2p_receive");
                NjN njN = declinePayDialogFragment.A04;
                FbUserSession fbUserSession = declinePayDialogFragment.A00;
                C1E6.A0E(new C45218La2(declinePayDialogFragment, 4), njN.A05(AbstractC44810L6p.A04(declinePayDialogFragment, fbUserSession), fbUserSession, ((User) AbstractC165617oR.A0l(declinePayDialogFragment, 69404)).A17, declinePayDialogFragment.mArguments.getString("transaction_id"), declinePayDialogFragment.getString(2132029442)), declinePayDialogFragment.A02);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                dialogInterface.dismiss();
                fragmentActivityA01 = ((Fragment) this.A00).getActivity();
                AnonymousClass066.A00(fragmentActivityA01);
                fragmentActivityA01.finish();
                return;
            case 59:
                Nxd nxd = (Nxd) this.A00;
                ((NMB) nxd.A03.get()).A04(PaymentsFlowStep.A0h, nxd.A05.paymentsLoggingSessionData, "payflows_click");
                Preconditions.checkNotNull(nxd.A05.mailingAddress);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("extra_mutation", "delete_mutation");
                bundleA0G.putString("shipping_address_id", ((SimpleMailingAddress) nxd.A05.mailingAddress).mId);
                nxd.A07.A05(new C47959MrA(bundleA0G, C0RG.A0C));
                return;
            case 60:
                Nxd nxd2 = (Nxd) this.A00;
                str = "payflows_cancel";
                nmb = (NMB) nxd2.A03.get();
                paymentsLoggingSessionData = nxd2.A05.paymentsLoggingSessionData;
                paymentsFlowStep = PaymentsFlowStep.A0h;
                nmb.A04(paymentsFlowStep, paymentsLoggingSessionData, str);
                dialogInterface.dismiss();
                return;
            case 62:
                ViewOnClickListenerC48817NbU viewOnClickListenerC48817NbU = (ViewOnClickListenerC48817NbU) this.A00;
                C49754Nxh c49754Nxh = (C49754Nxh) viewOnClickListenerC48817NbU.A00;
                FbUserSession fbUserSession2 = (FbUserSession) viewOnClickListenerC48817NbU.A01;
                PayPalBillingAgreement payPalBillingAgreement = (PayPalBillingAgreement) viewOnClickListenerC48817NbU.A02;
                c49754Nxh.A02.setVisibility(0);
                c49754Nxh.A01.setAlpha(0.2f);
                c49754Nxh.A06.setOnClickListener(null);
                C45190LWk c45190LWk = new C45190LWk(8, fbUserSession2, payPalBillingAgreement, c49754Nxh);
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, payPalBillingAgreement.f3805id, "billing_agreement_id");
                C5LB c5lbA0b = AbstractC36439HSu.A0b(c49754Nxh.A04);
                C46843MSl c46843MSl = c49754Nxh.A05;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45680LiM.class, "CancelPaypalBaPaymentPaypalBillingAgreementMutation", null, "input", "fbandroid", 476121046, 288, 533052941L, 533052941L, false, true));
                c46843MSl.A00.get();
                c5lbA0b.A03(c45190LWk, ECI.A0o(c46843MSl.A01, new L7T(c46843MSl, 51), AbstractC44813L6s.A0T(fbUserSession2, c99824lLA02)), "remove_paypal_mutation_key");
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C49755Nxi c49755Nxi = (C49755Nxi) this.A00;
                str = "payflows_cancel";
                nmb = (NMB) c49755Nxi.A0A.get();
                paymentsLoggingSessionData = c49755Nxi.A0E;
                paymentsFlowStep = PaymentsFlowStep.A1r;
                nmb.A04(paymentsFlowStep, paymentsLoggingSessionData, str);
                dialogInterface.dismiss();
                return;
            case 64:
                N3N n3n = (N3N) this.A00;
                if (n3n.A04.isShowing()) {
                    Context context4 = n3n.A01;
                    if (context4 instanceof Activity) {
                        Activity activity = (Activity) context4;
                        if (!activity.isFinishing() && !activity.isDestroyed()) {
                            n3n.A04.dismiss();
                        }
                    }
                }
                n3n.A0E = false;
                n3n.A01();
                return;
            case 67:
                componentActivity = (FbFragmentActivity) this.A00;
                componentActivity.finish();
                return;
            case 68:
                Activity activity2 = (Activity) this.A00;
                if (activity2 != null) {
                    activity2.finish();
                }
                if (dialogInterface == null) {
                    return;
                }
                dialogInterface.dismiss();
                return;
        }
    }
}
