package com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0G6;
import p000X.C0G7;
import p000X.C0NU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22684Apk;
import p000X.C23436B8f;
import p000X.C24750yX;
import p000X.C28965Djj;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$fetchActivityInfo$1", m489f = "AiBotImmersivePreviewFetchService.kt", i = {}, m490l = {234}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiBotImmersivePreviewFetchService$fetchActivityInfo$1 extends C0NU implements Function2 {
    public final /* synthetic */ String $activityId;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ boolean $useCache;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AiBotImmersivePreviewFetchService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiBotImmersivePreviewFetchService$fetchActivityInfo$1(Context context, FbUserSession fbUserSession, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService, ThreadKey threadKey, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.$activityId = str;
        this.this$0 = aiBotImmersivePreviewFetchService;
        this.$fbUserSession = fbUserSession;
        this.$useCache = z;
        this.$context = context;
        this.$threadKey = threadKey;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        String str = this.$activityId;
        AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = this.this$0;
        AiBotImmersivePreviewFetchService$fetchActivityInfo$1 aiBotImmersivePreviewFetchService$fetchActivityInfo$1 = new AiBotImmersivePreviewFetchService$fetchActivityInfo$1(this.$context, this.$fbUserSession, aiBotImmersivePreviewFetchService, this.$threadKey, str, interfaceC09350Kg, this.$useCache);
        aiBotImmersivePreviewFetchService$fetchActivityInfo$1.L$0 = obj;
        return aiBotImmersivePreviewFetchService$fetchActivityInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AiBotImmersivePreviewFetchService$fetchActivityInfo$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        long jA0B;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            Object obj2 = this.L$0;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            String str = this.$activityId;
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06("id", str);
            AiBotImmersivePreviewFetchService.A07(this.this$0);
            graphQlQueryParamSetA0U.A04("is_voice_enabled", C18P.A0b(AbstractC93734aB.A0o(this.$fbUserSession, 0), 72342406204433147L));
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23436B8f.class, null, "ImmersiveThreadAiGroupActivityInfo", null, "fbandroid", null, 591158609, 0, 3806752545L, 3806752545L, false, true));
            if (this.$useCache) {
                AiBotImmersivePreviewFetchService.A07(this.this$0);
                c84793wtA0F.A0C(C18N.A0B(AbstractC93734aB.A0o(this.$fbUserSession, 0), 72621686457500467L));
                AiBotImmersivePreviewFetchService.A07(this.this$0);
                jA0B = C18N.A0B(AbstractC93734aB.A0o(this.$fbUserSession, 0), 72621686457566004L);
            } else {
                jA0B = 0;
            }
            c84793wtA0F.A0B(jA0B);
            C0G7 c0g7A00 = C0G6.A00(new C22684Apk(c84793wtA0F, this.this$0, AbstractC22354AkF.A08(this.$context), this.$fbUserSession, (InterfaceC09350Kg) null, 12, 42));
            C28965Djj c28965Djj = new C28965Djj(1, this.$fbUserSession, this.$threadKey, obj2);
            this.label = 1;
            if (c0g7A00.collect(c28965Djj, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
