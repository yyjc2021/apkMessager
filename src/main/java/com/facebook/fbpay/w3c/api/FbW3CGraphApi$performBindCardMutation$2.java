package com.facebook.fbpay.w3c.api;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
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
import p000X.C48434N4z;
import p000X.C49402NnV;
import p000X.C5L7;
import p000X.C99824lL;
import p000X.EnumC84823wx;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.fbpay.w3c.api.FbW3CGraphApi$performBindCardMutation$2", m489f = "FbW3CGraphApi.kt", i = {}, m490l = {580}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class FbW3CGraphApi$performBindCardMutation$2 extends C0NU implements Function2 {
    public final /* synthetic */ String $cardId;
    public final /* synthetic */ String $deviceKey;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $paymentType;
    public final /* synthetic */ String $pttString;
    public int label;
    public final /* synthetic */ FbW3CGraphApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbW3CGraphApi$performBindCardMutation$2(FbUserSession fbUserSession, FbW3CGraphApi fbW3CGraphApi, String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$cardId = str;
        this.$deviceKey = str2;
        this.$pttString = str3;
        this.this$0 = fbW3CGraphApi;
        this.$paymentType = str4;
        this.$fbUserSession = fbUserSession;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        String str = this.$cardId;
        String str2 = this.$deviceKey;
        String str3 = this.$pttString;
        return new FbW3CGraphApi$performBindCardMutation$2(this.$fbUserSession, this.this$0, str, str2, str3, this.$paymentType, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((FbW3CGraphApi$performBindCardMutation$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Exception {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, this.$cardId, "credit_card_id");
        C06T.A00(c06tA0Q, this.$deviceKey, "device_key_pub");
        c06tA0Q.A0I(AbstractC93734aB.A0Q(anonymousClass067, "$e2ee", "sensitive_string_value"), "partner_api_secret");
        c06tA0Q.A0I(AbstractC93734aB.A0Q(anonymousClass067, this.$pttString, "sensitive_string_value"), "platform_trust_token");
        String strA04 = ((C30841Pv) C273418w.A0D(this.this$0.A05)).A04(C1QL.A17);
        if (strA04 != null) {
            C06T.A00(c06tA0Q, strA04, "family_device_id");
        }
        String str = this.$paymentType;
        if (str != null) {
            C06T.A00(c06tA0Q, str, "payment_type");
        }
        try {
            Object objA0n = AbstractC93754aD.A0n(C48434N4z.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillBindCreditCardMutation.BuilderForInput");
            C49402NnV c49402NnV = (C49402NnV) objA0n;
            GraphQlQueryParamSet.A00(c06tA0Q, c49402NnV.A01, "input");
            C99824lL c99824lLA00 = C49402NnV.A00(c49402NnV);
            if (!((C1E2) AbstractC272018e.A05(67710)).A02()) {
                if (C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(this.this$0.A01.A00), 36311728009056064L)) {
                    c99824lLA00.setOverrideRequestURL(EnumC84823wx.A08);
                }
            }
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.$fbUserSession, c99824lLA00);
            this.label = 1;
            Object objA00 = C5L7.A00(settableFutureA0T, this);
            return objA00 == c0ay ? c0ay : objA00;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }
}
