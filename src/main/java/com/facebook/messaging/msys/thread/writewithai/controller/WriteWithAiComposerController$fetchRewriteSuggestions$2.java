package com.facebook.messaging.msys.thread.writewithai.controller;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.BRD;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C167597sn;
import p000X.C167637sr;
import p000X.C22378Ake;
import p000X.C273418w;
import p000X.C70z;
import p000X.EAW;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.msys.thread.writewithai.controller.WriteWithAiComposerController$fetchRewriteSuggestions$2", m489f = "WriteWithAiComposerController.kt", i = {}, m490l = {68, 81, 95}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WriteWithAiComposerController$fetchRewriteSuggestions$2 extends C0NU implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C70z $entryPoint;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ Integer $numOfOptions;
    public final /* synthetic */ Function3 $onFailure;
    public final /* synthetic */ Function2 $onSuccess;
    public final /* synthetic */ EAW $prompt;
    public final /* synthetic */ String $text;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ boolean $useQueryV2;
    public int label;
    public final /* synthetic */ C167637sr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteWithAiComposerController$fetchRewriteSuggestions$2(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C167637sr c167637sr, C70z c70z, EAW eaw, Integer num, String str, InterfaceC09350Kg interfaceC09350Kg, Function2 function2, Function3 function3, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = c167637sr;
        this.$text = str;
        this.$threadKey = threadKey;
        this.$fbUserSession = fbUserSession;
        this.$entryPoint = c70z;
        this.$context = context;
        this.$prompt = eaw;
        this.$useQueryV2 = z;
        this.$numOfOptions = num;
        this.$onSuccess = function2;
        this.$onFailure = function3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C167637sr c167637sr = this.this$0;
        String str = this.$text;
        ThreadKey threadKey = this.$threadKey;
        FbUserSession fbUserSession = this.$fbUserSession;
        C70z c70z = this.$entryPoint;
        return new WriteWithAiComposerController$fetchRewriteSuggestions$2(this.$context, fbUserSession, threadKey, c167637sr, c70z, this.$prompt, this.$numOfOptions, str, interfaceC09350Kg, this.$onSuccess, this.$onFailure, this.$useQueryV2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((WriteWithAiComposerController$fetchRewriteSuggestions$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object objA0B = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objA0B);
            C167597sn c167597sn = (C167597sn) C273418w.A0D(this.this$0.A02);
            String str = this.$text;
            boolean zA03 = c167597sn.A03(this.$fbUserSession, this.$threadKey, this.$entryPoint, str);
            WriteWithAiService writeWithAiService = (WriteWithAiService) C273418w.A0D(this.this$0.A01);
            Context context = this.$context;
            if (zA03) {
                FbUserSession fbUserSession = this.$fbUserSession;
                ThreadKey threadKey = this.$threadKey;
                EAW eaw = this.$prompt;
                BRD brd = new BRD(null, eaw.BLV(), eaw.B7x(context), this.$text, this.$prompt.B7y(), false);
                C70z c70z = this.$entryPoint;
                this.label = 1;
                objA0B = writeWithAiService.A0C(context, fbUserSession, threadKey, c70z, brd, this);
            } else {
                EAW eaw2 = this.$prompt;
                BRD brd2 = new BRD(this.$numOfOptions, eaw2.BLV(), eaw2.B7x(context), this.$text, this.$prompt.B7y(), this.$useQueryV2);
                FbUserSession fbUserSession2 = this.$fbUserSession;
                ThreadKey threadKey2 = this.$threadKey;
                C70z c70z2 = this.$entryPoint;
                this.label = 2;
                objA0B = writeWithAiService.A0B(context, fbUserSession2, threadKey2, c70z2, brd2, this);
            }
            if (objA0B == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                return C0Es.A00;
            }
            C0AX.A01(objA0B);
        }
        AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
        C22378Ake c22378Ake = new C22378Ake(this.$onFailure, this.$onSuccess, objA0B, (InterfaceC09350Kg) null, 40);
        this.label = 3;
        if (AbstractC42681u7.A00(this, abstractC63382trA00, c22378Ake) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
