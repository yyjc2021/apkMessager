package com.facebook.fbpay.w3c.api;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC1519679d;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC44812L6r;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C1DO;
import p000X.C1E2;
import p000X.C1QL;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C30841Pv;
import p000X.C45445Le3;
import p000X.C49387NnD;
import p000X.C5L7;
import p000X.EnumC84823wx;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50637Obr;
import p000X.InterfaceC50638Obs;
import p000X.InterfaceC89604Fx;
import p000X.M7X;
import p000X.N50;

@DebugMetadata(m488c = "com.facebook.fbpay.w3c.api.FbW3CGraphApi$performDemaskCardQuery$2", m489f = "FbW3CGraphApi.kt", i = {}, m490l = {394}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class FbW3CGraphApi$performDemaskCardQuery$2 extends C0NU implements Function2 {
    public final /* synthetic */ String $adsPaymentAccountId;
    public final /* synthetic */ String $boundDeviceKey;
    public final /* synthetic */ String $cardId;
    public final /* synthetic */ String $encryptedCvv;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ SecurityProviderEphemeral $keyProvider;
    public final /* synthetic */ String $pttString;
    public final /* synthetic */ boolean $shouldSaveAdsBillingCardToMetaPay;
    public int label;
    public final /* synthetic */ FbW3CGraphApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbW3CGraphApi$performDemaskCardQuery$2(FbUserSession fbUserSession, FbW3CGraphApi fbW3CGraphApi, SecurityProviderEphemeral securityProviderEphemeral, String str, String str2, String str3, String str4, String str5, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = fbW3CGraphApi;
        this.$boundDeviceKey = str;
        this.$cardId = str2;
        this.$encryptedCvv = str3;
        this.$keyProvider = securityProviderEphemeral;
        this.$adsPaymentAccountId = str4;
        this.$shouldSaveAdsBillingCardToMetaPay = z;
        this.$pttString = str5;
        this.$fbUserSession = fbUserSession;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        FbW3CGraphApi fbW3CGraphApi = this.this$0;
        String str = this.$boundDeviceKey;
        String str2 = this.$cardId;
        String str3 = this.$encryptedCvv;
        SecurityProviderEphemeral securityProviderEphemeral = this.$keyProvider;
        String str4 = this.$adsPaymentAccountId;
        boolean z = this.$shouldSaveAdsBillingCardToMetaPay;
        return new FbW3CGraphApi$performDemaskCardQuery$2(this.$fbUserSession, fbW3CGraphApi, securityProviderEphemeral, str, str2, str3, str4, this.$pttString, interfaceC09350Kg, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((FbW3CGraphApi$performDemaskCardQuery$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Exception {
        Object obj2;
        String strA0t;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            M7X m7xA09 = this.this$0.A09(this.$boundDeviceKey);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, this.$cardId, "credit_card_id");
            c06tA0Q.A0I(AbstractC93734aB.A0Q(anonymousClass067, this.$encryptedCvv, "sensitive_string_value"), "csc");
            C06T.A00(c06tA0Q, AbstractC44812L6r.A16(m7xA09.A02()), "device_key_pub");
            C06T.A00(c06tA0Q, AbstractC44812L6r.A16(this.$keyProvider.A02()), "encryption_key_pub");
            C06T.A00(c06tA0Q, m7xA09.A01(this.$keyProvider.A02()), "encryption_key_signature");
            C06T.A00(c06tA0Q, this.$adsPaymentAccountId, "ads_payment_account_id");
            C06T.A00(c06tA0Q, Boolean.valueOf(this.$shouldSaveAdsBillingCardToMetaPay), "should_copy_card");
            String str = this.$pttString;
            if (str != null) {
                c06tA0Q.A0I(AbstractC93734aB.A0Q(anonymousClass067, str, "sensitive_string_value"), "platform_trust_token");
            }
            String strA04 = ((C30841Pv) C273418w.A0D(this.this$0.A05)).A04(C1QL.A17);
            if (strA04 != null) {
                C06T.A00(c06tA0Q, strA04, "family_device_id");
            }
            try {
                Object objA0n = AbstractC93754aD.A0n(N50.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillEncryptedCreditCardQuery.BuilderForInput");
                C49387NnD c49387NnD = (C49387NnD) objA0n;
                GraphQlQueryParamSet.A00(c06tA0Q, c49387NnD.A01, "input");
                InterfaceC89604Fx interfaceC89604FxACR = c49387NnD.ACR();
                if (!((C1E2) AbstractC272018e.A05(67710)).A02()) {
                    if (C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(this.this$0.A01.A00), 36311728009056064L)) {
                        interfaceC89604FxACR.setOverrideRequestURL(EnumC84823wx.A08);
                    }
                }
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.$fbUserSession, interfaceC89604FxACR);
                this.label = 1;
                obj = C5L7.A00(settableFutureA0T, this);
                if (obj == c0ay) {
                    return c0ay;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        C24750yX.A0E(obj);
        Object obj3 = (InterfaceC50638Obs) ((AbstractC1519679d) obj).A03;
        return (obj3 == null || (obj2 = (InterfaceC50637Obr) ((HT4) obj3).A0L(-1020362290, C45445Le3.class, -2062815754)) == null || (strA0t = ((HT4) obj2).A0t(1583144285)) == null) ? "" : this.$keyProvider.A00(strA0t);
    }
}
