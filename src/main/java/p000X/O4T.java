package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.models.interfaces.ModelLoaderBase;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.service.model.transactions.PostTransactionScreenData;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageParams;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageResult;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.payments.webview.PaymentsWebViewActivity;
import com.facebook.payments.webview.model.PaymentsWebViewOnlinePaymentParams;
import com.facebook.payments.webview.model.PaymentsWebViewParams;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O4T implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f2993$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public O4T(FbUserSession fbUserSession, N3y n3y, MY2 my2, int i) {
        this.f2993$t = i;
        this.A00 = my2;
        if (5 - i != 0) {
            this.A01 = n3y;
            this.A02 = fbUserSession;
        } else {
            this.A02 = n3y;
            this.A01 = fbUserSession;
        }
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) throws Resources.NotFoundException {
        int iA0A;
        String str;
        int iA0A2;
        int iA0A3;
        NvW nvW;
        String str2;
        String str3;
        String str4;
        Intent intentA0E;
        int i;
        DynamicDescriptorParams dynamicDescriptorParamsA00;
        switch (this.f2993$t) {
            case 0:
                if (!AnonymousClass001.A1U(obj)) {
                    str = "CloakingDetectionFbnetQatBulkPredictor";
                    C18960nH.A0F(str, "voltron model is not available");
                    AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A02;
                    abstractC62992t9.set(null);
                    return abstractC62992t9;
                }
                ModelLoaderBase modelLoaderBase = (ModelLoaderBase) ((C0M4) this.A01).get();
                NE1 ne1 = (NE1) this.A00;
                NGl nGlA0C = AbstractC44810L6p.A0C(ne1.A03);
                if (nGlA0C.A09) {
                    iA0A = nGlA0C.A06;
                } else {
                    iA0A = (int) C18N.A0A(C1DO.A09, nGlA0C.A0S, 36591789925335180L);
                    nGlA0C.A06 = iA0A;
                    nGlA0C.A09 = true;
                }
                C2AA.A00(new LGA(this, 0), modelLoaderBase.load("bi_fbnet", iA0A), C18N.A14(ne1.A06));
                return (AbstractC62992t9) this.A02;
            case 1:
                if (AnonymousClass001.A1U(obj)) {
                    C2AA.A00(new LGA(this, 1), ((ModelLoaderBase) this.A01).load("bi_pdcnn", 7L), C18N.A14(((C48628NDc) this.A00).A02));
                    return (AbstractC62992t9) this.A02;
                }
                ((AbstractC62992t9) this.A02).set(null);
                return null;
            case 2:
                if (AnonymousClass001.A1U(obj)) {
                    ModelLoaderBase modelLoaderBase2 = (ModelLoaderBase) this.A01;
                    NDm nDm = (NDm) this.A00;
                    C48635NDn c48635NDn = (C48635NDn) nDm.A00.get();
                    if (c48635NDn.A01) {
                        iA0A2 = c48635NDn.A00;
                    } else {
                        iA0A2 = (int) C18N.A0A(C1DO.A09, c48635NDn.A06, 36591789926187151L);
                        c48635NDn.A00 = iA0A2;
                        c48635NDn.A01 = true;
                    }
                    C2AA.A00(new LGA(this, 2), modelLoaderBase2.load("deceptive_links_phishing_bytedoc", iA0A2), C18N.A14(nDm.A02));
                    return (AbstractC62992t9) this.A02;
                }
                ((AbstractC62992t9) this.A02).set(null);
                return null;
            case 3:
                if (!AnonymousClass001.A1U(obj)) {
                    str = "PhishingDetectionFbnetBulkPredictor";
                    C18960nH.A0F(str, "voltron model is not available");
                    AbstractC62992t9 abstractC62992t92 = (AbstractC62992t9) this.A02;
                    abstractC62992t92.set(null);
                    return abstractC62992t92;
                }
                ModelLoaderBase modelLoaderBase3 = (ModelLoaderBase) ((C0M4) this.A01).get();
                C48194Mvi c48194Mvi = (C48194Mvi) this.A00;
                NGl nGlA0C2 = AbstractC44810L6p.A0C(c48194Mvi.A02);
                if (nGlA0C2.A0A) {
                    iA0A3 = nGlA0C2.A07;
                } else {
                    iA0A3 = (int) C18N.A0A(C1DO.A09, nGlA0C2.A0S, 36591789926056078L);
                    nGlA0C2.A07 = iA0A3;
                    nGlA0C2.A0A = true;
                }
                C2AA.A00(new LGA(this, 3), modelLoaderBase3.load("deceptive_links_phishing_fbnet", iA0A3), C18N.A14(c48194Mvi.A05));
                return (AbstractC62992t9) this.A02;
            case 4:
                L7H l7h = (L7H) obj;
                Preconditions.checkNotNull(l7h);
                J4E j4e = (J4E) this.A00;
                if (!l7h.A0D()) {
                    throw AnonymousClass001.A0P("Google Api Client unexpectedly disconnected");
                }
                LocationRequest locationRequest = new LocationRequest();
                locationRequest.A01 = 100;
                ArrayList arrayListA15 = ECG.A15(locationRequest);
                LocationSettingsRequest locationSettingsRequest = new LocationSettingsRequest();
                locationSettingsRequest.A00 = arrayListA15;
                locationSettingsRequest.A01 = true;
                locationSettingsRequest.A02 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                M8N m8n = new M8N(l7h, locationSettingsRequest);
                l7h.A0B(m8n);
                SettableFuture settableFutureA0f = C18N.A0f();
                m8n.A05(new O2N(j4e, l7h, settableFutureA0f));
                return settableFutureA0f;
            case 5:
                Boolean bool = (Boolean) obj;
                return (bool == null || !bool.booleanValue()) ? C1E6.A09(bool) : ((N3y) this.A02).A0E((FbUserSession) this.A01);
            case 6:
                return (obj == null || obj != MG4.SUCCESS) ? C1E6.A09(obj) : ((N3y) this.A01).A09((FbUserSession) this.A02, "SEND");
            default:
                SendPaymentMessageResult sendPaymentMessageResult = (SendPaymentMessageResult) obj;
                String str5 = sendPaymentMessageResult.riskResult;
                if (str5 == null || !(str5.equals("REQUIRE_VERIFICATION") || str5.equals("UNDER_MANUAL_REVIEW"))) {
                    SendPaymentMessageResult.DynamicAuthentication dynamicAuthentication = sendPaymentMessageResult.mDynamicAuthentication;
                    if (dynamicAuthentication != null) {
                        String str6 = dynamicAuthentication.authType;
                        if (!str6.equals("DYNAMIC_AUTH_CVV") && str6.equals("DYNAMIC_AUTH_SOFT_DESCRIPTOR")) {
                            String str7 = dynamicAuthentication.dynamicDescriptorResolutionStatus;
                            NvW nvW2 = (NvW) this.A00;
                            if (str7 == null) {
                                SettableFuture settableFutureA0f2 = C18N.A0f();
                                settableFutureA0f2.set(NDT.A01(false));
                                C0M4 c0m4 = nvW2.A00;
                                settableFutureA0f2.setException(new OKQ(ECK.A0C(c0m4), null, ECK.A0C(c0m4).getString(2132021347)));
                                return settableFutureA0f2;
                            }
                            C0M4 c0m42 = nvW2.A00;
                            FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(AbstractC44810L6p.A05(c0m42));
                            SettableFuture settableFutureA0f3 = C18N.A0f();
                            if (fbFragmentActivityA0K == null) {
                                settableFutureA0f3.set(NDT.A01(false));
                                C0M4 c0m43 = nvW2.A00;
                                settableFutureA0f3.setException(new OKQ(ECK.A0C(c0m43), null, ECK.A0C(c0m43).getString(2132021347)));
                                return settableFutureA0f3;
                            }
                            fbFragmentActivityA0K.A5G(new LWL(settableFutureA0f3, nvW2, 3));
                            String str8 = sendPaymentMessageResult.mDynamicAuthentication.dynamicDescriptorResolutionStatus;
                            if (str8 == null) {
                                str8 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                            }
                            C48145Mue c48145Mue = (C48145Mue) C28231Dh.A01(AbstractC44810L6p.A05(c0m42), 132305);
                            SendPaymentMessageResult.DynamicAuthentication dynamicAuthentication2 = sendPaymentMessageResult.mDynamicAuthentication;
                            String strA0e = C18O.A0e();
                            String packageName = AbstractC44810L6p.A05(c0m42).getPackageName();
                            String strA12 = AbstractC44812L6r.A12(nvW2.A06);
                            if (dynamicAuthentication2 == null || TextUtils.isEmpty(dynamicAuthentication2.cardLastFour) || TextUtils.isEmpty(dynamicAuthentication2.cardAssociation) || TextUtils.isEmpty(dynamicAuthentication2.cardAssociationImageUrl) || TextUtils.isEmpty(dynamicAuthentication2.authAmount) || TextUtils.isEmpty(dynamicAuthentication2.f3804id) || TextUtils.isEmpty(dynamicAuthentication2.expirationMonth) || TextUtils.isEmpty(dynamicAuthentication2.expirationYear) || TextUtils.isEmpty("p2p_send") || TextUtils.isEmpty("actorId") || TextUtils.isEmpty(strA0e) || TextUtils.isEmpty(dynamicAuthentication2.credentialId) || TextUtils.isEmpty("MOR_P2P_TRANSFER") || TextUtils.isEmpty(packageName) || TextUtils.isEmpty(strA12) || TextUtils.isEmpty(dynamicAuthentication2.descriptorPrefix)) {
                                dynamicDescriptorParamsA00 = null;
                            } else {
                                dynamicDescriptorParamsA00 = AbstractC47301Mfo.A00("adAccountId", packageName, dynamicAuthentication2.authAmount, dynamicAuthentication2.cardAssociation, AbstractC10760Rg.A0k(dynamicAuthentication2.expirationMonth, "/", dynamicAuthentication2.expirationYear), dynamicAuthentication2.cardAssociationImageUrl, strA0e, dynamicAuthentication2.credentialId, dynamicAuthentication2.descriptorPrefix, strA12, "p2p_send", dynamicAuthentication2.cardLastFour, "MOR_P2P_TRANSFER", dynamicAuthentication2.f3804id);
                            }
                            c48145Mue.A02 = dynamicDescriptorParamsA00;
                            Intent intentA00 = C47940Mqr.A00(fbFragmentActivityA0K, (C47940Mqr) nvW2.A01.get(), GraphQLStringDefUtil.A00().AVe("GraphQLPRiskRestrictionDynamicDescriptorResolutionStatus", str8), "p2p_send");
                            if (intentA00 == null) {
                                return settableFutureA0f3;
                            }
                            AbstractC10200Or.A06(fbFragmentActivityA0K, intentA00, 2022);
                            return settableFutureA0f3;
                        }
                    }
                    SendPaymentMessageResult.OpenWebviewData openWebviewData = sendPaymentMessageResult.mOpenWebviewData;
                    nvW = (NvW) this.A00;
                    C0M4 c0m44 = nvW.A00;
                    if (openWebviewData == null) {
                        c0m44.get();
                        PostTransactionScreenData postTransactionScreenData = sendPaymentMessageResult.mPostTransactionScreenData;
                        if (postTransactionScreenData != null) {
                            str2 = postTransactionScreenData.title;
                            str4 = postTransactionScreenData.body;
                            str3 = postTransactionScreenData.confirmButtonText;
                        } else {
                            str2 = null;
                            str3 = null;
                            str4 = null;
                        }
                        NDT ndt = new NDT();
                        ndt.A03 = true;
                        ndt.A02 = str2;
                        ndt.A01 = str4;
                        ndt.A00 = str3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C1FJ(ndt);
                    }
                    String string = ECK.A0C(c0m44).getString(2132035116);
                    Preconditions.checkArgument(AnonymousClass001.A1S(openWebviewData.webviewUrl));
                    Preconditions.checkArgument(AnonymousClass001.A1S(openWebviewData.successUrl));
                    Preconditions.checkArgument(AnonymousClass001.A1S(openWebviewData.failUrl));
                    Preconditions.checkArgument(AnonymousClass001.A1S(openWebviewData.httpMethod));
                    Preconditions.checkArgument(openWebviewData.params != null);
                    String str9 = openWebviewData.webviewUrl;
                    C2N6.A07(str9, "redirectUrl");
                    String str10 = openWebviewData.successUrl;
                    C2N6.A07(str10, "successDismissUrl");
                    String str11 = openWebviewData.failUrl;
                    C2N6.A07(str11, "failureDismissUrl");
                    String str12 = openWebviewData.httpMethod;
                    C2N6.A07(str12, "httpMethod");
                    PaymentsWebViewOnlinePaymentParams paymentsWebViewOnlinePaymentParams = new PaymentsWebViewOnlinePaymentParams(openWebviewData.params, str11, str12, str9, str10, false);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    Boolean boolA0K = AnonymousClass001.A0K();
                    Boolean bool2 = Boolean.FALSE;
                    HashSet hashSetA0e = AbstractC93764aE.A0e("paymentsWebViewOnlinePaymentParams", hashSetA0x, hashSetA0x);
                    PaymentsLoggingSessionData paymentsLoggingSessionDataA00 = AbstractC47321Mg9.A00(AbstractC44814L6t.A0a(nvW.A03), ImmutableMap.m424of((Object) "is_3ds", (Object) Boolean.TRUE.toString()));
                    HashSet hashSetA0p = AbstractC44815L6u.A0p(paymentsLoggingSessionDataA00, "paymentsLoggingSessionData", hashSetA0e);
                    PaymentItemType paymentItemType = PaymentItemType.A0C;
                    HashSet hashSetA13 = AbstractC22362AkN.A13("paymentItemType", hashSetA0p);
                    C2N6.A07(string, "titleBarTitle");
                    PaymentsWebViewParams paymentsWebViewParams = new PaymentsWebViewParams(paymentsLoggingSessionDataA00, paymentItemType, paymentsWebViewOnlinePaymentParams, boolA0K, bool2, string, hashSetA13);
                    intentA0E = C18N.A0E(AbstractC44810L6p.A05(c0m44), PaymentsWebViewActivity.class);
                    intentA0E.putExtra("payments_webview_params", paymentsWebViewParams);
                    i = 2021;
                } else {
                    boolean zIsPresent = Optional.fromNullable(sendPaymentMessageResult.verificationUrl).isPresent();
                    nvW = (NvW) this.A00;
                    C0M4 c0m45 = nvW.A00;
                    Context context = (Context) c0m45.get();
                    if (!zIsPresent) {
                        throw new OKQ(ECK.A0C(c0m45), null, context.getResources().getString(2132031880));
                    }
                    intentA0E = PaymentRiskVerificationActivity.A1A(context, sendPaymentMessageResult.f3803id, ((SendPaymentMessageParams) this.A02).A0H);
                    i = 2020;
                }
                FbFragmentActivity fbFragmentActivityA0K2 = AbstractC44812L6r.A0K(AbstractC44810L6p.A05(nvW.A00));
                if (fbFragmentActivityA0K2 == null) {
                    return C1E6.A09(NDT.A01(false));
                }
                SettableFuture settableFutureA0f4 = C18N.A0f();
                fbFragmentActivityA0K2.A5G(new LWI(nvW, settableFutureA0f4, i));
                C18O.A0M().A0A(fbFragmentActivityA0K2, intentA0E, i);
                return settableFutureA0f4;
        }
    }

    public O4T(int i, Object obj, Object obj2, Object obj3) {
        this.f2993$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }
}
