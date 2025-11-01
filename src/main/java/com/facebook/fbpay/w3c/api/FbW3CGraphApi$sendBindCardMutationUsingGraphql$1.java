package com.facebook.fbpay.w3c.api;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C5L7;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.fbpay.w3c.api.FbW3CGraphApi$sendBindCardMutationUsingGraphql$1", m489f = "FbW3CGraphApi.kt", i = {}, m490l = {540, 541}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class FbW3CGraphApi$sendBindCardMutationUsingGraphql$1 extends C0NU implements Function2 {
    public final /* synthetic */ String $cardId;
    public final /* synthetic */ String $deviceKey;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $pan;
    public final /* synthetic */ String $paymentType;
    public final /* synthetic */ SettableFuture $settableFuture;
    public int label;
    public final /* synthetic */ FbW3CGraphApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbW3CGraphApi$sendBindCardMutationUsingGraphql$1(FbUserSession fbUserSession, FbW3CGraphApi fbW3CGraphApi, SettableFuture settableFuture, String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = fbW3CGraphApi;
        this.$cardId = str;
        this.$pan = str2;
        this.$deviceKey = str3;
        this.$paymentType = str4;
        this.$fbUserSession = fbUserSession;
        this.$settableFuture = settableFuture;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new FbW3CGraphApi$sendBindCardMutationUsingGraphql$1(this.$fbUserSession, this.this$0, this.$settableFuture, this.$cardId, this.$pan, this.$deviceKey, this.$paymentType, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((FbW3CGraphApi$sendBindCardMutationUsingGraphql$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$settableFuture.setException(e);
        }
        if (i == 0) {
            C0AX.A01(obj);
            SettableFuture settableFutureA01 = FbW3CGraphApi.A01(this.this$0, this.$cardId, this.$pan, this.$deviceKey, this.$paymentType);
            this.label = 1;
            objA00 = C5L7.A00(settableFutureA01, this);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                this.$settableFuture.set("OK");
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        FbW3CGraphApi fbW3CGraphApi = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        String str = this.$cardId;
        String str2 = this.$paymentType;
        String str3 = this.$deviceKey;
        this.label = 2;
        if (FbW3CGraphApi.A03(fbUserSession, fbW3CGraphApi, str, str2, str3, (String) objA00, this) == c0ay) {
            return c0ay;
        }
        this.$settableFuture.set("OK");
        return C0Es.A00;
    }
}
