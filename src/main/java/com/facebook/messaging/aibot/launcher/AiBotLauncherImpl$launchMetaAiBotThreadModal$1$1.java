package com.facebook.messaging.aibot.launcher;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0X0;
import p000X.C22367AkT;
import p000X.C28048DJt;
import p000X.EnumC25905CJd;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC30131E9r;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.launcher.AiBotLauncherImpl$launchMetaAiBotThreadModal$1$1", m489f = "AiBotLauncherImpl.kt", i = {}, m490l = {1087}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiBotLauncherImpl$launchMetaAiBotThreadModal$1$1 extends C0NU implements Function2 {
    public final /* synthetic */ C28048DJt $aiBotBottomSheetDialogDelegate;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $contextualThreadId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C0X0 $fragmentManager;
    public final /* synthetic */ EnumC25905CJd $launchMode;
    public final /* synthetic */ Long $minPrimarySortKey;
    public final /* synthetic */ OnThreadOpenSendMessageParamsMetadata $onThreadOpenSendMessageParamsMetadata;
    public final /* synthetic */ InterfaceC30131E9r $realTimeSessionController;
    public final /* synthetic */ boolean $shouldNavToTvDirectly;
    public final /* synthetic */ String $threadViewSource;
    public int label;
    public final /* synthetic */ C22367AkT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiBotLauncherImpl$launchMetaAiBotThreadModal$1$1(Context context, C0X0 c0x0, FbUserSession fbUserSession, C28048DJt c28048DJt, C22367AkT c22367AkT, InterfaceC30131E9r interfaceC30131E9r, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, EnumC25905CJd enumC25905CJd, Long l, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.$realTimeSessionController = interfaceC30131E9r;
        this.this$0 = c22367AkT;
        this.$fbUserSession = fbUserSession;
        this.$context = context;
        this.$fragmentManager = c0x0;
        this.$threadViewSource = str;
        this.$shouldNavToTvDirectly = z;
        this.$launchMode = enumC25905CJd;
        this.$onThreadOpenSendMessageParamsMetadata = onThreadOpenSendMessageParamsMetadata;
        this.$minPrimarySortKey = l;
        this.$aiBotBottomSheetDialogDelegate = c28048DJt;
        this.$contextualThreadId = str2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC30131E9r interfaceC30131E9r = this.$realTimeSessionController;
        C22367AkT c22367AkT = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        Context context = this.$context;
        C0X0 c0x0 = this.$fragmentManager;
        String str = this.$threadViewSource;
        boolean z = this.$shouldNavToTvDirectly;
        EnumC25905CJd enumC25905CJd = this.$launchMode;
        return new AiBotLauncherImpl$launchMetaAiBotThreadModal$1$1(context, c0x0, fbUserSession, this.$aiBotBottomSheetDialogDelegate, c22367AkT, interfaceC30131E9r, this.$onThreadOpenSendMessageParamsMetadata, enumC25905CJd, this.$minPrimarySortKey, str, this.$contextualThreadId, interfaceC09350Kg, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AiBotLauncherImpl$launchMetaAiBotThreadModal$1$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = this.$realTimeSessionController.Ahw();
            if (metaAiRsysSdkRealTimeSessionAhw != null) {
                this.label = 1;
                if (metaAiRsysSdkRealTimeSessionAhw.A00(null, this) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        C22367AkT c22367AkT = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        Context context = this.$context;
        C0X0 c0x0 = this.$fragmentManager;
        String str = this.$threadViewSource;
        boolean z = this.$shouldNavToTvDirectly;
        EnumC25905CJd enumC25905CJd = this.$launchMode;
        C22367AkT.A03(context, c0x0, fbUserSession, this.$aiBotBottomSheetDialogDelegate, c22367AkT, null, this.$onThreadOpenSendMessageParamsMetadata, enumC25905CJd, this.$minPrimarySortKey, str, this.$contextualThreadId, z);
        return C0Es.A00;
    }
}
